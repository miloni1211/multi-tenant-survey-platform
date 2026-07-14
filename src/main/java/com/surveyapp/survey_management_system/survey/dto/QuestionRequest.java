package com.surveyapp.survey_management_system.survey.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class QuestionRequest {

    @NotBlank
    private String text;

    @NotBlank
    private String type; // MCQ, TEXT, RATING

    private List<String> options; // only used when type = MCQ
}