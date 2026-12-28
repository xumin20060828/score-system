package com.example.scoresystem.mapper;

import com.example.scoresystem.entity.Score;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 成绩 Mapper
 */
public interface ScoreMapper {

    /** 教师/管理员：按条件查询成绩（课程、班级、关键字） */
    List<Score> selectList(@Param("courseId") Long courseId,
                           @Param("classId") Long classId,
                           @Param("keyword") String keyword,
                           @Param("offset") int offset,
                           @Param("limit") int limit);

    long countList(@Param("courseId") Long courseId,
                   @Param("classId") Long classId,
                   @Param("keyword") String keyword);

    /** 学生：查询本人全部成绩 */
    List<Score> selectByStudent(@Param("studentId") Long studentId);

    Score selectById(@Param("id") Long id);

    Score selectByStudentAndCourse(@Param("studentId") Long studentId, @Param("courseId") Long courseId);

    int insert(Score score);

    int update(Score score);

    int deleteById(@Param("id") Long id);

    /** 课程成绩统计：平均分、最高分、最低分、人数、及格率 */
    Map<String, Object> statByCourse(@Param("courseId") Long courseId);

    /** 学生个人排名（按学分加权平均分在同年级内的名次用 SQL 窗口函数计算由 Service 处理） */
    List<Map<String, Object>> rankByStudent(@Param("studentId") Long studentId);
}
