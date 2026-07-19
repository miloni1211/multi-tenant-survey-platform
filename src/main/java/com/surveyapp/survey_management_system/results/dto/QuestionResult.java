package com.surveyapp.survey_management_system.results.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
public class QuestionResult {
    private Long questionId;
    private String text;
    private String type;
    private long responseCount;

    // Only populated for RATING questions
    private Double averageRating;

    // Only populated for MCQ questions
    private Map<String, Long> optionCounts;
}