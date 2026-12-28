package com.example.scoresystem.service;

import com.example.scoresystem.dto.PageResult;
import com.example.scoresystem.entity.Score;

import java.util.List;
import java.util.Map;

public interface ScoreService {

    PageResult<Score> page(Long courseId, Long classId, String keyword, int page, int size);

    List<Score> myScores(Long studentId);

    Map<String, Object> statCourse(Long courseId);

    Map<String, Object> myRank(Long studentId);

    void save(Score score);

    void update(Score score);

    void delete(Long id);
}
