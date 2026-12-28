package com.example.scoresystem.service.impl;

import com.example.scoresystem.entity.ClassInfo;
import com.example.scoresystem.mapper.ClassMapper;
import com.example.scoresystem.service.ClassService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClassServiceImpl implements ClassService {

    private final ClassMapper classMapper;

    public ClassServiceImpl(ClassMapper classMapper) {
        this.classMapper = classMapper;
    }

    @Override
    public List<ClassInfo> list(String keyword) {
        return classMapper.selectAll(keyword);
    }

    @Override
    public void save(ClassInfo classInfo) {
        classMapper.insert(classInfo);
    }

    @Override
    public void update(ClassInfo classInfo) {
        classMapper.update(classInfo);
    }

    @Override
    public void delete(Long id) {
        classMapper.deleteById(id);
    }
}
