package com.quiz.QuizService.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
//we don't want to save in db
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Question {

    private Long id;


    private String questionText;

    private Long quizId;
}
