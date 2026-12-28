package com.example.scoresystem.controller;

import com.example.scoresystem.common.Result;
import com.example.scoresystem.entity.ClassInfo;
import com.example.scoresystem.service.ClassService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 班级管理（管理员）
 */
@RestController
@RequestMapping("/classes")
public class ClassController {

    private final ClassService classService;

    public ClassController(ClassService classService) {
        this.classService = classService;
    }

    @GetMapping
    public Result<List<ClassInfo>> list(@RequestParam(required = false) String keyword) {
        return Result.success(classService.list(keyword));
    }

    @PostMapping
    public Result<Void> add(@RequestBody ClassInfo classInfo) {
        classService.save(classInfo);
        return Result.success();
    }

    @PutMapping
    public Result<Void> update(@RequestBody ClassInfo classInfo) {
        classService.update(classInfo);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        classService.delete(id);
        return Result.success();
    }
}
