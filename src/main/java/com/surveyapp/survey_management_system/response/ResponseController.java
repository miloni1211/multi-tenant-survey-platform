package com.surveyapp.survey_management_system.response;

import com.surveyapp.survey_management_system.response.dto.ResponseSummary;
import com.surveyapp.survey_management_system.response.dto.SubmitResponseRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/surveys/{surveyId}/responses")
public class ResponseController {

    private final ResponseService responseService;

    public ResponseController(ResponseService responseService) {
        this.responseService = responseService;
    }

    @PostMapping
    public ResponseEntity<ResponseSummary> submitResponse(
            @PathVariable Long surveyId,
            @Valid @RequestBody SubmitResponseRequest request) {
        ResponseSummary summary = responseService.submitResponse(surveyId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(summary);
    }
}