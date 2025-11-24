package com.question.controller;

import com.question.entity.Question;
import com.question.service.QuestionService;
import jakarta.persistence.GeneratedValue;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping
    public Question createQuestion(@RequestBody Question question){
        return questionService.createQuestion(question);
    }

    @GetMapping
    public List<Question> getAllQuestion(){
        return questionService.getAllQuestion();
    }

    @GetMapping("/{id}")
    public Question getQuestionById(@PathVariable Long id){
        return questionService.getQuestionById(id);
    }

    @GetMapping("/category/{category}")
    public List<Question> getAllQuestionOfQuiz(@PathVariable String category){
        return questionService.getAllQuestionByCategory(category);
    }

    @DeleteMapping("/{id}")
    public String deleteQuestion(@PathVariable Long id){
        return questionService.deleteQuestion(id);
    }

    @PutMapping("/{id}")
    public Question updateQuestion(@PathVariable Long id, Question question){
        return questionService.updateQuestion(id, question);
    }
    
    @GetMapping("/test")
    public String test()
    {
        return questionService.testQuestionService();
    }
}
