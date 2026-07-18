package com.surveyapp.survey_management_system.response.dto;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ResponseSummary {
    private Long id;
    private String respondentToken;
    private LocalDateTime submittedAt;
}

