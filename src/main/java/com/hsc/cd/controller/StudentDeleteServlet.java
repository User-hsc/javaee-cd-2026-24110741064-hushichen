package com.hsc.cd.controller;

import com.hsc.cd.service.ServiceException;
import com.hsc.cd.service.StudentService;
import com.hsc.cd.service.impl.StudentServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/teacher/studentDelete")
public class StudentDeleteServlet extends HttpServlet {

    private final StudentService studentService = new StudentServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        Long id = parseLong(req.getParameter("id"));
        try {
            studentService.delete(id);
            resp.sendRedirect(req.getContextPath() + "/teacher/students");
        } catch (ServiceException e) {
            req.setAttribute("error", e.getMessage());
            req.setAttribute("students", studentService.list(null, null, null));
            req.getRequestDispatcher("/jsp/teacher/student-list.jsp").forward(req, resp);
        }
    }

    private Long parseLong(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return Long.parseLong(value.trim());
    }
}
