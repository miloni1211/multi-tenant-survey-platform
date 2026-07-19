package com.surveyapp.survey_management_system.results.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SurveyResultsResponse {
    private Long surveyId;
    private String surveyTitle;
    private long totalResponses;
    private List<QuestionResult> questionResults;
}