package com.hsc.cd.controller;

import com.hsc.cd.pojo.Student;
import com.hsc.cd.service.ServiceException;
import com.hsc.cd.service.StudentService;
import com.hsc.cd.service.impl.StudentServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/teacher/studentEdit")
public class StudentEditServlet extends HttpServlet {

    private final StudentService studentService = new StudentServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Long id = parseLong(req.getParameter("id"));
        try {
            Student student = studentService.get(id);
            req.setAttribute("mode", "edit");
            req.setAttribute("student", student);
            req.getRequestDispatcher("/jsp/teacher/student-form.jsp").forward(req, resp);
        } catch (ServiceException e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/jsp/teacher/student-list.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        Student student = new Student();
        student.setId(parseLong(req.getParameter("id")));
        student.setStudentNo(req.getParameter("studentNo"));
        student.setName(req.getParameter("name"));
        student.setClassName(req.getParameter("className"));
        student.setGender(req.getParameter("gender"));
        try {
            studentService.update(student);
            resp.sendRedirect(req.getContextPath() + "/teacher/students");
        } catch (ServiceException e) {
            req.setAttribute("mode", "edit");
            req.setAttribute("error", e.getMessage());
            req.setAttribute("student", student);
            req.getRequestDispatcher("/jsp/teacher/student-form.jsp").forward(req, resp);
        }
    }

    private Long parseLong(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return Long.parseLong(value.trim());
    }
}
