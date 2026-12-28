package com.hsc.cd.service;

import com.hsc.cd.pojo.Student;

import java.util.List;

/** 学生档案业务接口。 */
public interface StudentService {

    List<Student> list(String studentNo, String name, String className);

    Student get(Long id);

    void add(Student student);

    void update(Student student);

    void delete(Long id);
}
