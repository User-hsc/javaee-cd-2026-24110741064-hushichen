package com.hsc.cd.service.impl;

import com.hsc.cd.dao.ScoreDao;
import com.hsc.cd.dao.StudentDao;
import com.hsc.cd.dao.impl.ScoreDaoImpl;
import com.hsc.cd.dao.impl.StudentDaoImpl;
import com.hsc.cd.pojo.Student;
import com.hsc.cd.service.ServiceException;
import com.hsc.cd.service.StudentService;

import java.util.List;

public class StudentServiceImpl implements StudentService {

    private final StudentDao studentDao = new StudentDaoImpl();
    private final ScoreDao scoreDao = new ScoreDaoImpl();

    @Override
    public List<Student> list(String studentNo, String name, String className) {
        return studentDao.list(studentNo, name, className);
    }

    @Override
    public Student get(Long id) {
        Student student = studentDao.findById(id);
        if (student == null) {
            throw new ServiceException("学生不存在");
        }
        return student;
    }

    @Override
    public void add(Student student) {
        validateRequired(student);
        if (studentDao.existsByNo(student.getStudentNo().trim())) {
            throw new ServiceException("学号已存在，不能重复添加");
        }
        student.setStudentNo(student.getStudentNo().trim());
        studentDao.insert(student);
    }

    @Override
    public void update(Student student) {
        validateRequired(student);
        if (student.getId() == null) {
            throw new ServiceException("缺少学生 ID");
        }
        if (studentDao.existsByNoExceptId(student.getStudentNo().trim(), student.getId())) {
            throw new ServiceException("学号已被其他学生占用");
        }
        student.setStudentNo(student.getStudentNo().trim());
        studentDao.update(student);
    }

    @Override
    public void delete(Long id) {
        if (id == null) {
            throw new ServiceException("缺少学生 ID");
        }
        if (scoreDao.countByStudent(id) > 0) {
            throw new ServiceException("该生已有成绩，不能删除；请先删除其成绩");
        }
        studentDao.delete(id);
    }

    private void validateRequired(Student student) {
        if (student.getStudentNo() == null || student.getStudentNo().trim().isEmpty()) {
            throw new ServiceException("学号不能为空");
        }
        if (student.getName() == null || student.getName().trim().isEmpty()) {
            throw new ServiceException("姓名不能为空");
        }
        if (student.getClassName() == null || student.getClassName().trim().isEmpty()) {
            throw new ServiceException("班级不能为空");
        }
    }
}
