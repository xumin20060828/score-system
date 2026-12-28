package com.example.scoresystem.mapper;

import com.example.scoresystem.entity.Major;

import java.util.List;

/**
 * 专业 Mapper
 */
public interface MajorMapper {

    List<Major> selectAll();

    Major selectById(Long id);

    int insert(Major major);

    int update(Major major);

    int deleteById(Long id);
}
