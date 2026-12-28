package com.hsc.cd.controller;

import com.hsc.cd.pojo.Score;
import com.hsc.cd.pojo.Student;
import com.hsc.cd.service.ServiceException;
import com.hsc.cd.service.ScoreService;
import com.hsc.cd.service.StudentService;
import com.hsc.cd.service.impl.ScoreServiceImpl;
import com.hsc.cd.service.impl.StudentServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/teacher/scoreAdd")
public class ScoreAddServlet extends HttpServlet {

    private final ScoreService scoreService = new ScoreServiceImpl();
    private final StudentService studentService = new StudentServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Student> students = studentService.list(null, null, null);
        req.setAttribute("students", students);
        req.setAttribute("mode", "add");
        req.getRequestDispatcher("/jsp/teacher/score-form.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        Score score = new Score();
        score.setStudentId(parseLong(req.getParameter("studentId")));
        score.setSubject(req.getParameter("subject"));
        score.setScore(parseScore(req.getParameter("score")));
        Long teacherId = (Long) req.getSession().getAttribute("userId");
        score.setTeacherId(teacherId);
        try {
            scoreService.add(score);
            resp.sendRedirect(req.getContextPath() + "/teacher/scores");
        } catch (ServiceException e) {
            req.setAttribute("mode", "add");
            req.setAttribute("error", e.getMessage());
            req.setAttribute("score", score);
            req.setAttribute("students", studentService.list(null, null, null));
            req.getRequestDispatcher("/jsp/teacher/score-form.jsp").forward(req, resp);
        }
    }

    private Long parseLong(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return Long.parseLong(value.trim());
    }

    private BigDecimal parseScore(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        try {
            return new BigDecimal(value.trim());
        } catch (NumberFormatException e) {
            throw new ServiceException("分数必须是数字");
        }
    }
}
