package com.surveyapp.survey_management_system.survey;

import com.surveyapp.survey_management_system.survey.dto.CreateSurveyRequest;
import com.surveyapp.survey_management_system.survey.dto.QuestionRequest;
import com.surveyapp.survey_management_system.survey.dto.QuestionResponse;
import com.surveyapp.survey_management_system.survey.dto.SurveyResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SurveyService {

    private final SurveyRepository surveyRepository;

    public SurveyService(SurveyRepository surveyRepository) {
        this.surveyRepository = surveyRepository;
    }

    public SurveyResponse createSurvey(CreateSurveyRequest request) {
        Survey survey = new Survey();
        survey.setTitle(request.getTitle());
        survey.setDescription(request.getDescription());
        survey.setCreatedBy(request.getCreatedBy());

        // Save the survey first, alone, so its ID is generated and guaranteed available
        Survey savedSurvey = surveyRepository.save(survey);

        for (QuestionRequest questionRequest : request.getQuestions()) {
            Question question = new Question();
            question.setText(questionRequest.getText());
            question.setType(questionRequest.getType());

            if (questionRequest.getOptions() != null) {
                for (String label : questionRequest.getOptions()) {
                    Option option = new Option();
                    option.setLabel(label);
                    question.addOption(option);
                }
            }

            savedSurvey.addQuestion(question);
        }

        // Save again - now cascades questions/options with a guaranteed non-null survey_id
        Survey finalSurvey = surveyRepository.save(savedSurvey);
        return toResponse(finalSurvey);
    }

    public SurveyResponse getSurvey(Long id) {
        Survey survey = surveyRepository.findById(id)
                .orElseThrow(() -> new SurveyNotFoundException(id));
        return toResponse(survey);
    }

    public List<SurveyResponse> getAllSurveys() {
        return surveyRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private SurveyResponse toResponse(Survey survey) {
        SurveyResponse response = new SurveyResponse();
        response.setId(survey.getId());
        response.setTitle(survey.getTitle());
        response.setDescription(survey.getDescription());
        response.setCreatedBy(survey.getCreatedBy());
        response.setCreatedAt(survey.getCreatedAt());
        response.setQuestions(
                survey.getQuestions().stream()
                        .map(this::toQuestionResponse)
                        .collect(Collectors.toList())
        );
        return response;
    }

    private QuestionResponse toQuestionResponse(Question question) {
        QuestionResponse response = new QuestionResponse();
        response.setId(question.getId());
        response.setText(question.getText());
        response.setType(question.getType());
        response.setOptions(
                question.getOptions().stream()
                        .map(Option::getLabel)
                        .collect(Collectors.toList())
        );
        return response;
    }
}