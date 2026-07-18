package com.surveyapp.survey_management_system.response;

import com.surveyapp.survey_management_system.response.dto.AnswerRequest;
import com.surveyapp.survey_management_system.response.dto.ResponseSummary;
import com.surveyapp.survey_management_system.response.dto.SubmitResponseRequest;
import com.surveyapp.survey_management_system.survey.Question;
import com.surveyapp.survey_management_system.survey.QuestionRepository;
import com.surveyapp.survey_management_system.survey.Survey;
import com.surveyapp.survey_management_system.survey.SurveyRepository;
import com.surveyapp.survey_management_system.survey.SurveyNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ResponseService {

    private final ResponseRepository responseRepository;
    private final SurveyRepository surveyRepository;
    private final QuestionRepository questionRepository;

    public ResponseService(ResponseRepository responseRepository,
                           SurveyRepository surveyRepository,
                           QuestionRepository questionRepository) {
        this.responseRepository = responseRepository;
        this.surveyRepository = surveyRepository;
        this.questionRepository = questionRepository;
    }

    public ResponseSummary submitResponse(Long surveyId, SubmitResponseRequest request) {
        Survey survey = surveyRepository.findById(surveyId)
                .orElseThrow(() -> new SurveyNotFoundException(surveyId));

        Response response = new Response();
        response.setSurvey(survey);
        response.setRespondentToken(request.getRespondentToken());

        Response savedResponse = responseRepository.save(response);

        for (AnswerRequest answerRequest : request.getAnswers()) {
            Question question = questionRepository.findById(answerRequest.getQuestionId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Question not found with id: " + answerRequest.getQuestionId()));

            // Defense against cross-survey question IDs - a question must
            // actually belong to the survey being responded to
            if (!question.getSurvey().getId().equals(surveyId)) {
                throw new IllegalArgumentException(
                        "Question " + answerRequest.getQuestionId() +
                                " does not belong to survey " + surveyId);
            }

            Answer answer = new Answer();
            answer.setQuestion(question);
            answer.setValue(answerRequest.getValue());
            savedResponse.addAnswer(answer);
        }

        Response finalResponse = responseRepository.save(savedResponse);
        return toSummary(finalResponse);
    }

    private ResponseSummary toSummary(Response response) {
        ResponseSummary summary = new ResponseSummary();
        summary.setId(response.getId());
        summary.setRespondentToken(response.getRespondentToken());
        summary.setSubmittedAt(response.getSubmittedAt());
        return summary;
    }

}
