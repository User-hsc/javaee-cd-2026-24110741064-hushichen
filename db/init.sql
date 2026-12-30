-- =====================================================================
-- Java EE 课程设计 · 班级学生成绩管理系统 数据库初始化脚本
-- 库名：javaee_cd
-- 说明：本脚本可重复执行；执行前会重建库，样例数据用于本地演示与验收。
-- 字符集：utf8mb4；引擎：InnoDB
-- =====================================================================

DROP DATABASE IF EXISTS javaee_cd;
CREATE DATABASE javaee_cd DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE javaee_cd;

-- ---------------------------------------------------------------------
-- 1. 用户账号表（教师 / 学生共用）
-- ---------------------------------------------------------------------
CREATE TABLE sys_user (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
    username      VARCHAR(50)  NOT NULL COMMENT '登录名',
    password_hash VARCHAR(128) NOT NULL COMMENT '密码哈希（SHA-256 + 盐，不可逆）',
    salt          VARCHAR(32)  NOT NULL COMMENT '独立随机盐',
    role          VARCHAR(16)  NOT NULL COMMENT '角色：teacher / student',
    real_name     VARCHAR(50)  NOT NULL COMMENT '真实姓名',
    student_id    BIGINT       NULL COMMENT '学生关联 student.id；教师为空',
    create_time   DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    UNIQUE KEY uk_username (username),
    KEY idx_role (role)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT ='用户账号表';

-- ---------------------------------------------------------------------
-- 2. 学生档案表
-- ---------------------------------------------------------------------
CREATE TABLE student (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
    student_no  VARCHAR(20) NOT NULL COMMENT '学号',
    name        VARCHAR(50) NOT NULL COMMENT '姓名',
    class_name  VARCHAR(50) NOT NULL COMMENT '班级',
    gender      VARCHAR(8)  NULL COMMENT '性别',
    create_time DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    UNIQUE KEY uk_student_no (student_no)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT ='学生档案表';

-- ---------------------------------------------------------------------
-- 3. 成绩表
--    唯一约束：同一学生同一科目仅一条成绩，防止重复录入
-- ---------------------------------------------------------------------
CREATE TABLE score (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
    student_id  BIGINT      NOT NULL COMMENT '学生 ID',
    subject     VARCHAR(50) NOT NULL COMMENT '科目',
    score       DECIMAL(5,2) NOT NULL COMMENT '分数（0~100）',
    teacher_id  BIGINT      NULL COMMENT '录入教师 ID',
    create_time DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '录入时间',
    update_time DATETIME    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
    UNIQUE KEY uk_student_subject (student_id, subject),  -- R2 同一学生同一科目唯一
    KEY idx_subject (subject),   -- 按科目统计与筛选
    KEY idx_student (student_id), -- 按学生查成绩、个人统计、删除前引用计数
    CONSTRAINT fk_score_student FOREIGN KEY (student_id) REFERENCES student (id) ON DELETE RESTRICT,
    CONSTRAINT fk_score_teacher FOREIGN KEY (teacher_id) REFERENCES sys_user (id) ON DELETE SET NULL,
    CONSTRAINT chk_score_range CHECK (score >= 0 AND score <= 100)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT ='成绩表';

-- 学生账号与档案一对一关联（student 表已建立后补外键；教师账号 student_id 为空）
ALTER TABLE sys_user
    ADD CONSTRAINT fk_user_student FOREIGN KEY (student_id) REFERENCES student (id) ON DELETE SET NULL;

-- =====================================================================
-- 初始化样例数据
-- =====================================================================

-- 教师账号：teacher / 123456
INSERT INTO sys_user (username, password_hash, salt, role, real_name, student_id)
VALUES ('teacher', '4ec1fa6e041b5b7680fc45faa3aa6dea80a62db013c011183265701d896f5f91',
        'tSalt2026abcd1234', 'teacher', '王老师', NULL);

-- 学生档案
INSERT INTO student (student_no, name, class_name, gender) VALUES
('2024001', '李思', '软工2班', '女'),
('2024002', '王磊', '软工2班', '男'),
('2024003', '张悦', '软工2班', '女'),
('2024004', '赵强', '软工2班', '男'),
('2024005', '陈静', '软工2班', '女'),
('2024006', '刘洋', '软工2班', '男');

-- 学生账号：student / 123456，关联学生李思(id=1)
INSERT INTO sys_user (username, password_hash, salt, role, real_name, student_id)
VALUES ('student', '0eba41430528a43682727989832ab857bea0e9840740417cd841839cfc015488',
        'sSalt2026wxyz5678', 'student', '李思', 1);

-- 成绩数据（teacher_id = 1）
INSERT INTO score (student_id, subject, score, teacher_id) VALUES
(1, '数学', 85, 1), (1, '英语', 78, 1), (1, 'Java', 92, 1),
(2, '数学', 55, 1), (2, '英语', 62, 1), (2, 'Java', 48, 1),
(3, '数学', 90, 1), (3, '英语', 88, 1), (3, 'Java', 95, 1),
(4, '数学', 40, 1), (4, '英语', 57, 1), (4, 'Java', 66, 1),
(5, '数学', 73, 1), (5, '英语', 81, 1), (5, 'Java', 79, 1),
(6, '数学', 68, 1), (6, '英语', 59, 1), (6, 'Java', 71, 1);
