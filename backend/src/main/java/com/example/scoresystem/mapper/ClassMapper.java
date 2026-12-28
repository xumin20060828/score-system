package com.example.scoresystem.mapper;

import com.example.scoresystem.entity.ClassInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 班级 Mapper
 */
public interface ClassMapper {

    List<ClassInfo> selectAll(@Param("keyword") String keyword);

    ClassInfo selectById(Long id);

    int insert(ClassInfo classInfo);

    int update(ClassInfo classInfo);

    int deleteById(Long id);
}
