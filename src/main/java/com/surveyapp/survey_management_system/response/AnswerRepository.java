package com.surveyapp.survey_management_system.response;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnswerRepository extends JpaRepository<Answer, Long> {
    long countByQuestionId(Long questionId);

    @Query(value = "SELECT AVG(CAST(value AS DECIMAL(10,2))) FROM answers WHERE question_id = :questionId",
            nativeQuery = true)
    Double findAverageRatingByQuestionId(@Param("questionId") Long questionId);

    @Query(value = "SELECT value, COUNT(*) FROM answers WHERE question_id = :questionId GROUP BY value",
            nativeQuery = true)
    List<Object[]> countGroupedByValueForQuestion(@Param("questionId") Long questionId);

}
