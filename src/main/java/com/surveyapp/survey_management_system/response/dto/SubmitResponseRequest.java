package com.surveyapp.survey_management_system.response.dto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class SubmitResponseRequest {
    private String respondentToken;

    @NotEmpty
    private List<@Valid AnswerRequest> answers;
}
