package com.example.scoresystem.controller;

import com.example.scoresystem.common.Result;
import com.example.scoresystem.entity.Major;
import com.example.scoresystem.service.MajorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 专业管理（管理员）
 */
@RestController
@RequestMapping("/majors")
public class MajorController {

    private final MajorService majorService;

    public MajorController(MajorService majorService) {
        this.majorService = majorService;
    }

    @GetMapping
    public Result<List<Major>> list() {
        return Result.success(majorService.list());
    }

    @PostMapping
    public Result<Void> add(@RequestBody Major major) {
        majorService.save(major);
        return Result.success();
    }

    @PutMapping
    public Result<Void> update(@RequestBody Major major) {
        majorService.update(major);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        majorService.delete(id);
        return Result.success();
    }
}
