package com.example.scoresystem.mapper;

import com.example.scoresystem.entity.Course;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 课程 Mapper
 */
public interface CourseMapper {

    List<Course> selectList(@Param("keyword") String keyword,
                             @Param("teacherId") Long teacherId,
                             @Param("offset") int offset,
                             @Param("limit") int limit);

    long countList(@Param("keyword") String keyword, @Param("teacherId") Long teacherId);

    Course selectById(Long id);

    int insert(Course course);

    int update(Course course);

    int deleteById(Long id);
}
