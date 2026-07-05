package com.example.applied.jobad.LLM;

public class JobAdExtractionSchema {

    public static final String SCHEMA = """
            {
              "type": "object",
              "additionalProperties": false,
              "properties": {
                "url": {
                  "type": "string",
                  "description": "The original URL provided by the user."
                },
                "title": {
                  "type": ["string", "null"],
                  "description": "The job title. Do not use the website page title unless it clearly matches the advertised position."
                },
                "companyName": {
                  "type": ["string", "null"],
                  "description": "The hiring company or organization mentioned in the job advertisement."
                },
                "contactPerson": {
                  "type": ["string", "null"],
                  "description": "The name of a specific person listed as contact for the job. Do not use department names, company names, or generic phrases."
                },
                "phoneNumber": {
                  "type": ["string", "null"],
                  "description": "A phone number listed for the contact person or job advertisement. Preserve original formatting if possible."
                },
                "email": {
                  "type": ["string", "null"],
                  "description": "An email address listed for the contact person or job advertisement."
                },
                "description": {
                  "type": ["string", "null"],
                  "description": "A concise summary of the position in Norwegian, maximum 3 sentences. Focus on what the role is about."
                },
                "qualificationRequirements": {
                  "type": "array",
                  "description": "Concrete qualifications, skills, education, experience, certifications, or personal requirements explicitly mentioned in the job ad. Do not include benefits, responsibilities, or company marketing text.",
                  "items": {
                    "type": "string"
                  }
                }
              },
              "required": [
                "url",
                "title",
                "companyName",
                "contactPerson",
                "phoneNumber",
                "email",
                "description",
                "qualificationRequirements"
              ]
            }
            """;

}