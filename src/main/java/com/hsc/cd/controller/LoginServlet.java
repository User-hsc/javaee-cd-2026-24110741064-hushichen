package com.hsc.cd.controller;

import com.hsc.cd.pojo.User;
import com.hsc.cd.service.AuthService;
import com.hsc.cd.service.ServiceException;
import com.hsc.cd.service.impl.AuthServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final AuthService authService = new AuthServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/jsp/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        try {
            User user = authService.login(username, password);
            HttpSession session = req.getSession();
            session.setAttribute("userId", user.getId());
            session.setAttribute("role", user.getRole());
            session.setAttribute("realName", user.getRealName());
            session.setAttribute("studentId", user.getStudentId());
            if ("teacher".equals(user.getRole())) {
                resp.sendRedirect(req.getContextPath() + "/teacher/students");
            } else {
                resp.sendRedirect(req.getContextPath() + "/student/myScore");
            }
        } catch (ServiceException e) {
            req.setAttribute("error", e.getMessage());
            req.getRequestDispatcher("/jsp/login.jsp").forward(req, resp);
        }
    }
}
