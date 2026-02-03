package com.question.QuestionService.services;

import com.question.QuestionService.QuestionServiceApplication;
import com.question.QuestionService.entity.Question;

import java.util.List;

public interface QuestionService {

    Question save(Question question);

    List<Question> getAll();

    Question get(Long id);

    List<Question> getByQuizId(Long quizId);
}
