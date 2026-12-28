package com.hsc.cd.controller;

import com.hsc.cd.service.ServiceException;
import com.hsc.cd.service.ScoreService;
import com.hsc.cd.service.impl.ScoreServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/teacher/scoreDelete")
public class ScoreDeleteServlet extends HttpServlet {

    private final ScoreService scoreService = new ScoreServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        Long id = parseLong(req.getParameter("id"));
        try {
            scoreService.delete(id);
            resp.sendRedirect(req.getContextPath() + "/teacher/scores");
        } catch (ServiceException e) {
            req.setAttribute("error", e.getMessage());
            req.setAttribute("scores", scoreService.list(null, null, null));
            req.getRequestDispatcher("/jsp/teacher/score-list.jsp").forward(req, resp);
        }
    }

    private Long parseLong(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        return Long.parseLong(value.trim());
    }
}
