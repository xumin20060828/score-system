package com.example.scoresystem.service.impl;

import com.example.scoresystem.entity.Major;
import com.example.scoresystem.mapper.MajorMapper;
import com.example.scoresystem.service.MajorService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MajorServiceImpl implements MajorService {

    private final MajorMapper majorMapper;

    public MajorServiceImpl(MajorMapper majorMapper) {
        this.majorMapper = majorMapper;
    }

    @Override
    public List<Major> list() {
        return majorMapper.selectAll();
    }

    @Override
    public void save(Major major) {
        majorMapper.insert(major);
    }

    @Override
    public void update(Major major) {
        majorMapper.update(major);
    }

    @Override
    public void delete(Long id) {
        majorMapper.deleteById(id);
    }
}
