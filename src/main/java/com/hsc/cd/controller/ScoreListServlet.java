package com.hsc.cd.controller;

import com.hsc.cd.pojo.Score;
import com.hsc.cd.service.ScoreService;
import com.hsc.cd.service.impl.ScoreServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/teacher/scores")
public class ScoreListServlet extends HttpServlet {

    private final ScoreService scoreService = new ScoreServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String studentNo = req.getParameter("studentNo");
        String subject = req.getParameter("subject");
        String className = req.getParameter("className");
        List<Score> scores = scoreService.list(studentNo, subject, className);
        req.setAttribute("scores", scores);
        req.setAttribute("studentNo", studentNo);
        req.setAttribute("subject", subject);
        req.setAttribute("className", className);
        req.getRequestDispatcher("/jsp/teacher/score-list.jsp").forward(req, resp);
    }
}
