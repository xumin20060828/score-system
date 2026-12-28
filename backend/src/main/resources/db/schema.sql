-- ============================================================
-- 大学成绩管理系统 数据库建表脚本
-- 数据库：score_system    字符集：utf8mb4
-- ============================================================

DROP DATABASE IF EXISTS score_system;
CREATE DATABASE score_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE score_system;

-- 用户表（管理员 / 教师 / 学生）
CREATE TABLE sys_user (
    id          BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键',
    username    VARCHAR(50)  NOT NULL COMMENT '登录账号',
    password    VARCHAR(100) NOT NULL COMMENT '登录密码',
    real_name   VARCHAR(50)  NOT NULL COMMENT '姓名',
    role        VARCHAR(20)  NOT NULL COMMENT '角色：ADMIN/TEACHER/STUDENT',
    student_no  VARCHAR(30)  DEFAULT NULL COMMENT '学号（学生）',
    class_id    BIGINT       DEFAULT NULL COMMENT '所属班级（学生）',
    email       VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    phone       VARCHAR(20)  DEFAULT NULL COMMENT '手机号',
    PRIMARY KEY (id),
    UNIQUE KEY uk_username (username)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '系统用户表';

-- 专业表
CREATE TABLE major (
    id          BIGINT      NOT NULL AUTO_INCREMENT COMMENT '主键',
    major_name  VARCHAR(50) NOT NULL COMMENT '专业名称',
    department  VARCHAR(50) NOT NULL COMMENT '所属院系',
    PRIMARY KEY (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '专业表';

-- 班级表
CREATE TABLE class_info (
    id        BIGINT      NOT NULL AUTO_INCREMENT COMMENT '主键',
    class_name VARCHAR(50) NOT NULL COMMENT '班级名称',
    major_id   BIGINT      NOT NULL COMMENT '所属专业',
    grade      INT         NOT NULL COMMENT '年级',
    PRIMARY KEY (id),
    KEY idx_major (major_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '班级表';

-- 课程表
CREATE TABLE course (
    id          BIGINT      NOT NULL AUTO_INCREMENT COMMENT '主键',
    course_code VARCHAR(30) NOT NULL COMMENT '课程编号',
    course_name VARCHAR(50) NOT NULL COMMENT '课程名称',
    credit      INT         NOT NULL COMMENT '学分',
    hours       INT         NOT NULL COMMENT '学时',
    teacher_id  BIGINT      DEFAULT NULL COMMENT '授课教师',
    term        VARCHAR(20) NOT NULL COMMENT '开课学期',
    PRIMARY KEY (id),
    KEY idx_teacher (teacher_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '课程表';

-- 成绩表
CREATE TABLE score (
    id         BIGINT  NOT NULL AUTO_INCREMENT COMMENT '主键',
    student_id BIGINT  NOT NULL COMMENT '学生',
    course_id  BIGINT  NOT NULL COMMENT '课程',
    score      DOUBLE  NOT NULL COMMENT '成绩（0~100）',
    exam_type  VARCHAR(20) DEFAULT '期末考试' COMMENT '考核类型',
    remark     VARCHAR(200) DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (id),
    UNIQUE KEY uk_stu_course (student_id, course_id),
    KEY idx_course (course_id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '成绩表';
