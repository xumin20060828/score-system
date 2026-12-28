package com.example.scoresystem.dto;

import java.util.List;

/**
 * 分页结果
 */
public class PageResult<T> {

    private long total;
    private List<T> records;

    public PageResult(long total, List<T> records) {
        this.total = total;
        this.records = records;
    }

    public long getTotal() {
        return total;
    }

    public List<T> getRecords() {
        return records;
    }
}
