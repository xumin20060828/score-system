package com.example.scoresystem.service;

import com.example.scoresystem.entity.Major;

import java.util.List;

public interface MajorService {
    List<Major> list();
    void save(Major major);
    void update(Major major);
    void delete(Long id);
}
