package com.example.scoresystem.service.impl;

import com.example.scoresystem.dto.PageResult;
import com.example.scoresystem.entity.Score;
import com.example.scoresystem.mapper.ScoreMapper;
import com.example.scoresystem.service.ScoreService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ScoreServiceImpl implements ScoreService {

    private final ScoreMapper scoreMapper;

    public ScoreServiceImpl(ScoreMapper scoreMapper) {
        this.scoreMapper = scoreMapper;
    }

    @Override
    public PageResult<Score> page(Long courseId, Long classId, String keyword, int page, int size) {
        int offset = (page - 1) * size;
        List<Score> records = scoreMapper.selectList(courseId, classId, keyword, offset, size);
        long total = scoreMapper.countList(courseId, classId, keyword);
        return new PageResult<>(total, records);
    }

    @Override
    public List<Score> myScores(Long studentId) {
        return scoreMapper.selectByStudent(studentId);
    }

    @Override
    public Map<String, Object> statCourse(Long courseId) {
        Map<String, Object> stat = scoreMapper.statByCourse(courseId);
        return stat == null ? new HashMap<>() : stat;
    }

    @Override
    public Map<String, Object> myRank(Long studentId) {
        List<Map<String, Object>> list = scoreMapper.rankByStudent(studentId);
        if (list == null || list.isEmpty()) {
            Map<String, Object> empty = new HashMap<>();
            empty.put("weightedAvg", null);
            empty.put("rankNo", null);
            return empty;
        }
        return list.get(0);
    }

    @Override
    public void save(Score score) {
        checkScore(score.getScore());
        Score exist = scoreMapper.selectByStudentAndCourse(score.getStudentId(), score.getCourseId());
        if (exist != null) {
            throw new RuntimeException("该学生在此课程下已有成绩，请勿重复录入");
        }
        scoreMapper.insert(score);
    }

    @Override
    public void update(Score score) {
        checkScore(score.getScore());
        scoreMapper.update(score);
    }

    @Override
    public void delete(Long id) {
        scoreMapper.deleteById(id);
    }

    /** 成绩合法性校验：0~100 分 */
    private void checkScore(Double score) {
        if (score == null) {
            throw new RuntimeException("成绩不能为空");
        }
        if (score < 0 || score > 100) {
            throw new RuntimeException("成绩须在 0~100 之间");
        }
    }
}
