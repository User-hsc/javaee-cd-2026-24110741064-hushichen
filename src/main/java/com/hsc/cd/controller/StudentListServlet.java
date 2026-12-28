package com.hsc.cd.controller;

import com.hsc.cd.pojo.Student;
import com.hsc.cd.service.StudentService;
import com.hsc.cd.service.impl.StudentServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/teacher/students")
public class StudentListServlet extends HttpServlet {

    private final StudentService studentService = new StudentServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String studentNo = req.getParameter("studentNo");
        String name = req.getParameter("name");
        String className = req.getParameter("className");
        List<Student> students = studentService.list(studentNo, name, className);
        req.setAttribute("students", students);
        req.setAttribute("studentNo", studentNo);
        req.setAttribute("name", name);
        req.setAttribute("className", className);
        req.getRequestDispatcher("/jsp/teacher/student-list.jsp").forward(req, resp);
    }
}
