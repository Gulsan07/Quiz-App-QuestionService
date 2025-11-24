package com.question.service.impl;

import com.question.entity.Question;
import com.question.repository.QuestionRepository;
import com.question.service.QuestionService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuestionServiceImpl implements QuestionService {

    QuestionRepository questionRepository;

    public QuestionServiceImpl(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    @Override
    public Question createQuestion(Question question) {
        return questionRepository.save(question);
    }

    @Override
    public List<Question> getAllQuestion() {
        return questionRepository.findAll();
    }

    @Override
    public Question getQuestionById(Long id) {
        return questionRepository.findById(id).orElseThrow(() -> new RuntimeException("Question not found related id -> "+id));
    }

    @Override
    public String deleteQuestion(Long id) {
        questionRepository.deleteById(id);
        return "Question deleted Successfully ...";
    }

    @Override
    public Question updateQuestion(Long id, Question question) {

        Question existing = getQuestionById(id);
        copyQuestionFields(question, existing);

        return questionRepository.save(existing);
    }

    @Override
    public List<Question> getAllQuestionByCategory(String category) {
        return questionRepository.findByCategory(category);
    }

    @Override
    public String testQuestionService() {
        return "your question service is running ...";
    }

    private void copyQuestionFields(Question source, Question target) {
        target.setQuestion(source.getQuestion());
        target.setOption1(source.getOption1());
        target.setOption2(source.getOption2());
        target.setOption3(source.getOption3());
        target.setOption4(source.getOption4());
        target.setAnswer(source.getAnswer());
    }
}
