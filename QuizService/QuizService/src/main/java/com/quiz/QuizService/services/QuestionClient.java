package com.quiz.QuizService.services;

import com.quiz.QuizService.entities.Question;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "QUESTIONSERVICE")
//@FeignClient(name = "question-service", url = "http://localhost:8082")
//@FeignClient(url="http://localhost:8082", value = "question-client")
public interface QuestionClient {

    @GetMapping("/question/quiz")
    List<Question> getQuestionByQuiz(@RequestParam Long quizId);
}
