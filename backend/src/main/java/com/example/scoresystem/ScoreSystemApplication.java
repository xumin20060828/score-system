package com.example.scoresystem;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 大学成绩管理系统启动类
 */
@SpringBootApplication
@MapperScan("com.example.scoresystem.mapper")
public class ScoreSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(ScoreSystemApplication.class, args);
    }
}
