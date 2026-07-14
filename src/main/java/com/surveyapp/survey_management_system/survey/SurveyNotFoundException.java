package com.surveyapp.survey_management_system.survey;

public class SurveyNotFoundException extends RuntimeException {
    public SurveyNotFoundException(Long id) {
        super("Survey not found with id: " + id);
    }
}