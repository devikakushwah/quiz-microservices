package com.question.QuestionService.controllers;

import com.question.QuestionService.entity.Question;
import com.question.QuestionService.services.QuestionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    private QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    //Create
    @PostMapping
    public Question create(@RequestBody Question question){
       return questionService.save(question);
    }

    @GetMapping()
    public List<Question> getAllQuestion(){
        return questionService.getAll();
    }

    @GetMapping("{id}")
    public Question getById(@PathVariable Long id){
        return questionService.get(id);
    }

    @GetMapping("/quiz")
    public List<Question> getByQuizId(@RequestParam Long quizId) {
        return questionService.getByQuizId(quizId);
    }
}
