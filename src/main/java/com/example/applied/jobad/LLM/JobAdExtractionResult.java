package com.example.applied.jobad.LLM;

import com.fasterxml.jackson.annotation.JsonClassDescription;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import lombok.ToString;

import java.util.List;

@ToString
@JsonClassDescription("Structured information extracted from a Norwegian job advertisement.")
public class JobAdExtractionResult {

    @JsonPropertyDescription("The original URL of the job advertisement.")
    public String url;

    @JsonPropertyDescription("The advertised job title. Do not use the website page title unless it clearly matches the position.")
    public String title;

    @JsonPropertyDescription("The hiring company or organization.")
    public String companyName;

    @JsonPropertyDescription("Names of specific people listed as contacts for the job. Do not include company names, departments, or generic contact labels.")
    public List<String> contactPersons;

    @JsonPropertyDescription("Phone numbers listed for the job advertisement or contact persons. Preserve original formatting if possible.")
    public List<String> phoneNumbers;

    @JsonPropertyDescription("Email addresses listed for the job advertisement or contact persons.")
    public List<String> emails;

    @JsonPropertyDescription("A concise Norwegian summary of the role, maximum 2-3 sentences. May be lightly rewritten for clarity, but must not add information not present in the ad.")
    public String description;

    @JsonPropertyDescription("Only items directly under a 'Kvalifikasjoner', 'Ønskede kvalifikasjoner', 'Qualifications', or similar section. Stop at the next heading. Return an empty list if no such section exists.")
    public List<String> qualificationRequirements;

    @JsonPropertyDescription("The number of available positions if explicitly stated, for example from 'Antall stillinger'. Use 'unknown' if not stated.")
    public String positions;

    @JsonPropertyDescription("The due date for the application. Located after the word Frist. The due date can be a date or text. ")
    public String dueDate;

    @JsonPropertyDescription("Only items directly under the section called 'Ferdigheter:' Do not include generic verbs, job titles, education fields, or labels like 'AI-generert'.")
    public List<String> skills;

    @JsonPropertyDescription("Only items directly under the section called 'Nøkkelord'. Do not include FINN-kode, sist endret")
    public List<String> keyThemes;
}