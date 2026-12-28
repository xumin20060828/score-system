package com.example.scoresystem.service;

import com.example.scoresystem.entity.ClassInfo;

import java.util.List;

public interface ClassService {
    List<ClassInfo> list(String keyword);
    void save(ClassInfo classInfo);
    void update(ClassInfo classInfo);
    void delete(Long id);
}
