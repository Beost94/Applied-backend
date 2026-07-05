package com.example.applied.jobad.modules.jobad;
import com.example.applied.jobad.exceptions.JobAdTextTooLargeException;
import com.example.applied.jobad.modules.jobad.DTOS.JobAdSummaryDTO;
import com.example.applied.jobad.LLM.JobAdExtractionResult;
import com.example.applied.jobad.LLM.LLM;
import com.example.applied.jobad.exceptions.JobAdFetchException;
import com.example.applied.jobad.exceptions.JobAdNotFoundException;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.stereotype.Service;
import com.example.applied.jobad.exceptions.JobAdAlreadyExistsException;

import java.util.List;


@Service
public class JobAdImportService {

    private final LLM llm;
    private final JobAdRepository jobAdRepository;
    private static final int MAX_EXTRACTED_TEXT_LENGTH = 10_000;

    public JobAdImportService(LLM llm, JobAdRepository jobAdRepository) {
        this.llm = llm;
        this.jobAdRepository = jobAdRepository;
    }

    public String importAd(String url) {

        if (jobAdRepository.existsByUrl(url)) {
            throw new JobAdAlreadyExistsException(url);

        }
        Document document;
        try {
            document = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0")
                    .timeout(10_000)
                    .get();
        } catch (Exception e) {
            throw new JobAdFetchException(url);
        }
        document.select("script, style, noscript, svg").remove();

        String text = document.body()
                .text()
                .replaceAll("\\s+", " ")
                .trim();


        //En liten ekstra sikkerhet i tilfelle misbruk. jobb annonser har sjeldent mer en 10.000 tegn.
        if (text.length() > MAX_EXTRACTED_TEXT_LENGTH) {
            throw new JobAdTextTooLargeException(
                    text.length(),
                    MAX_EXTRACTED_TEXT_LENGTH
            );
        }

        JobAdExtractionResult result = llm.response(text, url);
        System.out.println(result);
        jobAdRepository.saveFull(result);

        return result.title;

    }


    public List<JobAdSummaryDTO> getActiveSummaries() {
        return jobAdRepository.getActiveSummaries();
    }

    public List<JobAdSummaryDTO> getAllSummaries() {
        return jobAdRepository.getAllSummaries();

    }

    public void deactivateActiveStatus(Long id) {
        int updatedRows = jobAdRepository.deactivateActiveStatus(id);

        if (updatedRows == 0) {
            throw new JobAdNotFoundException(id);
        }
    }
}








