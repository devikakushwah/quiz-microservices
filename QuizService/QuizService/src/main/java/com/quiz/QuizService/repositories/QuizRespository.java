package com.quiz.QuizService.repositories;

import com.quiz.QuizService.entities.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizRespository extends JpaRepository<Quiz, Long> {

    //we are using JPARepository internally it crated its implementation class. we just only need to use
}
