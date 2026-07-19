package com.surveyapp.survey_management_system.results;

import com.surveyapp.survey_management_system.response.AnswerRepository;
import com.surveyapp.survey_management_system.response.ResponseRepository;
import com.surveyapp.survey_management_system.results.dto.QuestionResult;
import com.surveyapp.survey_management_system.results.dto.SurveyResultsResponse;
import com.surveyapp.survey_management_system.survey.Option;
import com.surveyapp.survey_management_system.survey.Question;
import com.surveyapp.survey_management_system.survey.Survey;
import com.surveyapp.survey_management_system.survey.SurveyNotFoundException;
import com.surveyapp.survey_management_system.survey.SurveyRepository;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ResultsService {

    private final SurveyRepository surveyRepository;
    private final ResponseRepository responseRepository;
    private final AnswerRepository answerRepository;

    public ResultsService(SurveyRepository surveyRepository,
                          ResponseRepository responseRepository,
                          AnswerRepository answerRepository) {
        this.surveyRepository = surveyRepository;
        this.responseRepository = responseRepository;
        this.answerRepository = answerRepository;
    }

    public SurveyResultsResponse getResults(Long surveyId) {
        Survey survey = surveyRepository.findById(surveyId)
                .orElseThrow(() -> new SurveyNotFoundException(surveyId));

        SurveyResultsResponse response = new SurveyResultsResponse();
        response.setSurveyId(survey.getId());
        response.setSurveyTitle(survey.getTitle());
        response.setTotalResponses(responseRepository.countBySurveyId(surveyId));

        List<QuestionResult> questionResults = survey.getQuestions().stream()
                .map(this::buildQuestionResult)
                .collect(Collectors.toList());

        response.setQuestionResults(questionResults);
        return response;
    }

    private QuestionResult buildQuestionResult(Question question) {
        QuestionResult result = new QuestionResult();
        result.setQuestionId(question.getId());
        result.setText(question.getText());
        result.setType(question.getType());
        result.setResponseCount(answerRepository.countByQuestionId(question.getId()));

        if ("RATING".equals(question.getType())) {
            Double average = answerRepository.findAverageRatingByQuestionId(question.getId());
            result.setAverageRating(average);
        } else if ("MCQ".equals(question.getType())) {
            result.setOptionCounts(buildOptionCounts(question));
        }
        // TEXT type questions get no aggregation - free text isn't meaningfully summarizable this way

        return result;
    }

    private Map<String, Long> buildOptionCounts(Question question) {
        // Start with every defined option at 0, so options with no responses still show up
        Map<String, Long> counts = new LinkedHashMap<>();
        for (Option option : question.getOptions()) {
            counts.put(option.getLabel(), 0L);
        }

        // Overlay actual counts from the database
        List<Object[]> rows = answerRepository.countGroupedByValueForQuestion(question.getId());
        for (Object[] row : rows) {
            String value = (String) row[0];
            Long count = ((Number) row[1]).longValue();
            counts.put(value, count);
        }

        return counts;
    }
}