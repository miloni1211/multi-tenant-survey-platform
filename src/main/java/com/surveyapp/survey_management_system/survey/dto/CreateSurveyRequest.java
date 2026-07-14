package com.surveyapp.survey_management_system.survey.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CreateSurveyRequest {

    @NotBlank
    private String title;

    private String description;

    private String createdBy;

    @NotEmpty
    private List<@Valid QuestionRequest> questions;
}