package com.example.applied.jobad.modules.jobad;

import com.example.applied.jobad.modules.jobad.DTOS.ImportUrlRequestDTO;
import com.example.applied.jobad.modules.jobad.DTOS.JobAdSummaryDTO;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/job-ads")
@CrossOrigin(origins = "https://applied-frontend.be-ostby.workers.dev/")
public class JobAdImportController {

    private final JobAdImportService jobAdImportService;

    public JobAdImportController(JobAdImportService jobAdImportService) {
        this.jobAdImportService = jobAdImportService;
    }

    @PostMapping("/import")
    public ResponseEntity<String> importJobAds(@RequestBody ImportUrlRequestDTO request) {
        String title = jobAdImportService.importAd(request.url());
        return ResponseEntity.ok("OK. Saved job ad with id: " + title);
    }

    @GetMapping("/getActiveSummaries")
    public ResponseEntity<List<JobAdSummaryDTO>> getActiveJobAds() {
        List<JobAdSummaryDTO> jobAds = jobAdImportService.getActiveSummaries();
        return ResponseEntity.ok(jobAds);
    }

    @GetMapping("/getAllSummaries")
    public ResponseEntity<List<JobAdSummaryDTO>> getAllJobAds() {
        List<JobAdSummaryDTO> jobAds = jobAdImportService.getAllSummaries();
        return ResponseEntity.ok(jobAds);
    }


    @PatchMapping("/deactivateActiveStatus/{id}")
    public ResponseEntity<Void> deactivateActiveStatus(@PathVariable Long id){
        jobAdImportService.deactivateActiveStatus(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/rateLimitTest")
    public String rateLimitTest(){
        return "ok";
    }
}