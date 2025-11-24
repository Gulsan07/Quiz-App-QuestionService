package com.question.service;

import com.question.entity.Question;

import java.util.List;

public interface QuestionService {
   Question createQuestion(Question question);
   List<Question> getAllQuestion();
   Question getQuestionById(Long id);
   String deleteQuestion(Long id);
   Question updateQuestion(Long id, Question question);

   List<Question> getAllQuestionByCategory(String category);
   String testQuestionService();
}
