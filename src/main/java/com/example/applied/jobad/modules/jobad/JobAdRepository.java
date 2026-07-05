package com.example.applied.jobad.modules.jobad;

import com.example.applied.jobad.modules.jobad.DTOS.JobAdSummaryDTO;
import com.example.applied.jobad.LLM.JobAdExtractionResult;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class JobAdRepository {

    private final JdbcTemplate jdbcTemplate;

    public JobAdRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }


    //Overordnet metode for å kjøre alle delspørringene

    public void saveFull(JobAdExtractionResult result){

        //Kjører inserts for hoved tabellen, ID blir returnert tilbake
        //og tilegnet jobAdId her, slik at det kan brukes til inserts
        //i sidetabeller
        Long jobAdId = saveJobAd(result);

        saveContact(jobAdId,result.contactPersons);
        savePhone(jobAdId,result.phoneNumbers);
        saveEmailAddress(jobAdId,result.emails);
        saveQualificationRequirements(jobAdId,result.qualificationRequirements);
        saveSkills(jobAdId, result.skills);
        saveKeyThemes(jobAdId,result.keyThemes);



    }

    //Hoved tabellen
    @Transactional
    public Long saveJobAd(JobAdExtractionResult result){
        String sql = """
                INSERT INTO job_ad(
                url,
                title,
                company_name,
                description,
                positions,
                due_date
                )
                VALUES(?,?,?,?,?,?)
                RETURNING id
                """;

        //queryForObject brukes når man forventer en return fra spørringen.
        //ellers brukt update for vanlig inserts.
        return jdbcTemplate.queryForObject(
                sql,
                Long.class,
                result.url,
                result.title,
                result.companyName,
                result.description,
                result.positions,
                result.dueDate
        );
    }

    private void saveContact(Long jobAdId, List<String> contactPerson){
        if (contactPerson == null || contactPerson.isEmpty()) return;

        String sql = """
                INSERT INTO contact_person(job_ad_id, name)
                VALUES(
                ?,?)
                """;

        List<Object[]> rows = contactPerson.stream().map(contact -> new Object[]{jobAdId, contact})
                        .toList();
        jdbcTemplate.batchUpdate(sql, rows);


    }

    private void savePhone(Long jobAdId, List<String> phoneNumber){
        if (phoneNumber == null || phoneNumber.isEmpty()) return;

        String sql = """
                INSERT INTO phone_number(job_ad_id, phone_number)
                VALUES(?,?)
                """;

        List <Object[]> rows = phoneNumber.stream().map(phone -> new Object[]{jobAdId, phone}).toList();
        jdbcTemplate.batchUpdate(sql, rows);
    }

    private void saveEmailAddress(Long jobAdId, List<String> emailAddress){

        String sql = """
                INSERT INTO email(job_ad_id, email)
                VALUES(?,?)
                """;

        List<Object[]> rows = emailAddress.stream().map(email -> new Object[]{jobAdId, email}).toList();
        jdbcTemplate.batchUpdate(sql, rows);
    }

    private void saveQualificationRequirements(Long jobAdId, List<String> qualificationRequirements){
        String sql = """
                INSERT INTO qualification_requirement(job_ad_id, requirement)
                VALUES(?,?)
                """;
        List<Object[]> rows = qualificationRequirements.stream().map(qualification -> new Object[]{jobAdId, qualification}).toList();
        jdbcTemplate.batchUpdate(sql, rows);
    }

    private void saveSkills(Long jobAdId, List<String> skills){
        String sql = """
                INSERT INTO skill(job_ad_id, skill)
                VALUES(?,?)
                """;
        List<Object[]> rows = skills.stream().map(skill -> new Object[]{jobAdId, skill}).toList();

        jdbcTemplate.batchUpdate(sql, rows);
    }

    private void saveKeyThemes(Long jobAdId, List<String> keyThemes){
        String sql = """
                INSERT INTO key_theme(job_ad_id, key_theme)
                VALUES(?,?)
                """;
        List<Object[]> rows = keyThemes.stream().map(key -> new Object[]{jobAdId, key}).toList();

        jdbcTemplate.batchUpdate(sql, rows);
    }

    public boolean existsByUrl(String url){
        String sql = """
                SELECT EXISTS (
                SELECT 1
                FROM job_ad
                WHERE url = ?
                )
                """;
        boolean exists = jdbcTemplate.queryForObject(sql, boolean.class, url);

        return Boolean.TRUE.equals(exists);
    }


    public List<JobAdSummaryDTO> getActiveSummaries(){


        String sql = """
                SELECT 
                    id,
                    due_date,
                    title,
                    company_name,
                    url
                FROM
                    job_ad
                WHERE
                    is_active = true
                ORDER BY id DESC
                    
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> new JobAdSummaryDTO(
                rs.getLong("id"),
                rs.getString("due_date"),
                rs.getString("title"),
                rs.getString("company_name"),
                rs.getString("url"),
                rs.getBoolean("is_active")
        ));
    }
    public List<JobAdSummaryDTO> getAllSummaries(){


        String sql = """
                SELECT 
                    id,
                    due_date,
                    title,
                    company_name,
                    url,
                    is_active
                FROM
                    job_ad
                ORDER BY id DESC
                    
                """;

        return jdbcTemplate.query(sql, (rs, rowNum) -> new JobAdSummaryDTO(
                rs.getLong("id"),
                rs.getString("due_date"),
                rs.getString("title"),
                rs.getString("company_name"),
                rs.getString("url"),
                rs.getBoolean("is_active")
        ));
    }

    public int deactivateActiveStatus(Long id){
        String sql = """
                UPDATE job_ad
                SET is_active = false
                WHERE id = ?
                """;

        return jdbcTemplate.update(sql, id);
    }
}
