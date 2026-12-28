package com.hsc.cd.controller;

import com.hsc.cd.service.StatService;
import com.hsc.cd.service.impl.StatServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;

@WebServlet("/teacher/stat")
public class StatServlet extends HttpServlet {

    private final StatService statService = new StatServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("subjectStats", statService.subjectStats());
        req.setAttribute("failList", statService.failList());
        req.setAttribute("overall", statService.overallStat());
        req.getRequestDispatcher("/jsp/teacher/stat.jsp").forward(req, resp);
    }
}
