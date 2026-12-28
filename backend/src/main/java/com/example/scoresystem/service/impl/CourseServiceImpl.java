package com.example.scoresystem.service.impl;

import com.example.scoresystem.dto.PageResult;
import com.example.scoresystem.entity.Course;
import com.example.scoresystem.mapper.CourseMapper;
import com.example.scoresystem.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseMapper courseMapper;

    public CourseServiceImpl(CourseMapper courseMapper) {
        this.courseMapper = courseMapper;
    }

    @Override
    public PageResult<Course> page(String keyword, Long teacherId, int page, int size) {
        int offset = (page - 1) * size;
        List<Course> records = courseMapper.selectList(keyword, teacherId, offset, size);
        long total = courseMapper.countList(keyword, teacherId);
        return new PageResult<>(total, records);
    }

    @Override
    public Course getById(Long id) {
        return courseMapper.selectById(id);
    }

    @Override
    public void save(Course course) {
        courseMapper.insert(course);
    }

    @Override
    public void update(Course course) {
        courseMapper.update(course);
    }

    @Override
    public void delete(Long id) {
        courseMapper.deleteById(id);
    }
}
