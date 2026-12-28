package com.example.scoresystem.controller;

import com.example.scoresystem.common.LoginUser;
import com.example.scoresystem.common.Result;
import com.example.scoresystem.dto.PageResult;
import com.example.scoresystem.entity.Course;
import com.example.scoresystem.service.CourseService;
import org.springframework.web.bind.annotation.*;

/**
 * 课程管理
 */
@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public Result<PageResult<Course>> page(@RequestParam(required = false) String keyword,
                                           @RequestParam(required = false) Long teacherId,
                                           @RequestParam(defaultValue = "1") int page,
                                           @RequestParam(defaultValue = "10") int size) {
        LoginUser user = LoginUser.get();
        // 教师只能查看自己授课的课程
        if ("TEACHER".equals(user.getRole())) {
            teacherId = user.getId();
        }
        return Result.success(courseService.page(keyword, teacherId, page, size));
    }

    @GetMapping("/{id}")
    public Result<Course> get(@PathVariable Long id) {
        return Result.success(courseService.getById(id));
    }

    @PostMapping
    public Result<Void> add(@RequestBody Course course) {
        courseService.save(course);
        return Result.success();
    }

    @PutMapping
    public Result<Void> update(@RequestBody Course course) {
        courseService.update(course);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        courseService.delete(id);
        return Result.success();
    }
}
