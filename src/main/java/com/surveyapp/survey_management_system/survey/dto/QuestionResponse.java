package com.surveyapp.survey_management_system.survey.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class QuestionResponse {
    private Long id;
    private String text;
    private String type;
    private List<String> options;
}