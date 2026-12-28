package com.example.scoresystem.controller;

import com.example.scoresystem.common.LoginUser;
import com.example.scoresystem.common.Result;
import com.example.scoresystem.dto.PageResult;
import com.example.scoresystem.entity.Score;
import com.example.scoresystem.service.ScoreService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 成绩管理
 */
@RestController
@RequestMapping("/scores")
public class ScoreController {

    private final ScoreService scoreService;

    public ScoreController(ScoreService scoreService) {
        this.scoreService = scoreService;
    }

    /** 教师/管理员：成绩分页查询 */
    @GetMapping
    public Result<PageResult<Score>> page(@RequestParam(required = false) Long courseId,
                                          @RequestParam(required = false) Long classId,
                                          @RequestParam(required = false) String keyword,
                                          @RequestParam(defaultValue = "1") int page,
                                          @RequestParam(defaultValue = "10") int size) {
        return Result.success(scoreService.page(courseId, classId, keyword, page, size));
    }

    /** 学生：本人成绩 */
    @GetMapping("/my")
    public Result<List<Score>> my() {
        LoginUser user = LoginUser.get();
        return Result.success(scoreService.myScores(user.getId()));
    }

    /** 课程成绩统计 */
    @GetMapping("/stat/{courseId}")
    public Result<Map<String, Object>> stat(@PathVariable Long courseId) {
        return Result.success(scoreService.statCourse(courseId));
    }

    /** 学生本人排名与加权平均分 */
    @GetMapping("/my-rank")
    public Result<Map<String, Object>> myRank() {
        LoginUser user = LoginUser.get();
        return Result.success(scoreService.myRank(user.getId()));
    }

    @PostMapping
    public Result<Void> add(@RequestBody Score score) {
        scoreService.save(score);
        return Result.success();
    }

    @PutMapping
    public Result<Void> update(@RequestBody Score score) {
        scoreService.update(score);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        scoreService.delete(id);
        return Result.success();
    }
}
