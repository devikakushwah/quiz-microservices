package com.quiz.QuizService.services.impl;

import com.quiz.QuizService.entities.Question;
import com.quiz.QuizService.entities.Quiz;
import com.quiz.QuizService.repositories.QuizRespository;
import com.quiz.QuizService.services.QuestionClient;
import com.quiz.QuizService.services.QuizService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizServiceImpl implements QuizService {

    private QuizRespository quizRespository;

    private QuestionClient questionClient;

    public QuizServiceImpl(QuizRespository quizRespository, QuestionClient questionClient) {
        this.quizRespository = quizRespository;
        this.questionClient = questionClient;
    }

    @Override
    public Quiz add(Quiz quiz) {
        return quizRespository.save(quiz);
    }

    @Override
    public List<Quiz> getQuiz() {
        List<Quiz> quizList = quizRespository.findAll();
        List<Quiz> newList = quizList.stream().map(quiz->{
          quiz.setQuestionList(questionClient.getQuestionByQuiz(quiz.getId()));
          return quiz;
        }).toList();
        return newList;
    }

    @Override
    public Quiz get(Long id) {

        Quiz quiz = quizRespository.findById(id).orElseThrow(() -> new RuntimeException("Quiz not found"));
        List<Question> question = questionClient.getQuestionByQuiz(quiz.getId());
        quiz.setQuestionList(question);
        return quiz;
    }
}
