package com.example.wrongbook.service;

import com.example.wrongbook.entity.Question;
import com.example.wrongbook.mapper.QuestionMapper;
// @Service：交给Spring管理，标记这是业务层类
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class QuestionService {
    private final QuestionMapper mapper;
    public QuestionService(QuestionMapper mapper) {
        this.mapper = mapper;
    }

    public List<Question> getList(String subject) {
        return mapper.list(subject);
    }

    public Question getById(Long id) {
        return mapper.findById(id);
    }

    public int add(Question q) {
        return mapper.insert(q);
    }

    public int setMaster(Long id, Boolean flag) {
        return mapper.updateMastered(id, flag);
    }

    public int remove(Long id) {
        return mapper.delete(id);
    }
}