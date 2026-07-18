package com.surveyapp.survey_management_system.response.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AnswerRequest {
    @NotNull
    private Long questionId;

    @NotBlank
    private String value;
}
