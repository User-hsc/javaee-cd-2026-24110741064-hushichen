package com.hsc.cd.dao;

import com.hsc.cd.pojo.Student;

import java.util.List;

/** 学生档案数据访问接口。 */
public interface StudentDao {

    /** 按条件模糊查询，条件为空则忽略该条件。 */
    List<Student> list(String studentNo, String name, String className);

    Student findById(Long id);

    boolean existsByNo(String studentNo);

    /** 学号是否被除指定学生外的其他记录占用。 */
    boolean existsByNoExceptId(String studentNo, Long id);

    void insert(Student student);

    void update(Student student);

    void delete(Long id);
}
