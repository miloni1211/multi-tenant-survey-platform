package com.surveyapp.survey_management_system.results;

import com.surveyapp.survey_management_system.results.dto.SurveyResultsResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/surveys/{surveyId}/results")
public class ResultsController {

    private final ResultsService resultsService;

    public ResultsController(ResultsService resultsService) {
        this.resultsService = resultsService;
    }

    @GetMapping
    public ResponseEntity<SurveyResultsResponse> getResults(@PathVariable Long surveyId) {
        SurveyResultsResponse results = resultsService.getResults(surveyId);
        return ResponseEntity.ok(results);
    }
}