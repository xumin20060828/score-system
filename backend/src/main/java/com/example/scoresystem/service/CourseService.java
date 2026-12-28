package com.example.scoresystem.service;

import com.example.scoresystem.dto.PageResult;
import com.example.scoresystem.entity.Course;

public interface CourseService {

    PageResult<Course> page(String keyword, Long teacherId, int page, int size);

    Course getById(Long id);

    void save(Course course);

    void update(Course course);

    void delete(Long id);
}
