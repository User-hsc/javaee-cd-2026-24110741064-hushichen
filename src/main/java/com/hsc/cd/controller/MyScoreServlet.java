package com.hsc.cd.controller;

import com.hsc.cd.pojo.PersonalStat;
import com.hsc.cd.service.StatService;
import com.hsc.cd.service.impl.StatServiceImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/student/myScore")
public class MyScoreServlet extends HttpServlet {

    private final StatService statService = new StatServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        // 学生 ID 只取会话中登录关联的档案，不读取页面传入的他人 ID，防止越权
        Long studentId = (Long) req.getSession().getAttribute("studentId");
        if (studentId == null) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "无学生档案关联");
            return;
        }
        PersonalStat stat = statService.personalStat(studentId);
        req.setAttribute("stat", stat);
        req.getRequestDispatcher("/jsp/student/my-score.jsp").forward(req, resp);
    }
}
