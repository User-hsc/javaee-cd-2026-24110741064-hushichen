package com.hsc.cd.filter;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/** 角色权限：教师路径仅教师可访问，学生路径仅学生可访问。 */
@WebFilter(urlPatterns = {"/teacher/*", "/student/*"})
public class RoleFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        String path = req.getRequestURI().substring(req.getContextPath().length());
        HttpSession session = req.getSession(false);
        String role = session == null ? null : (String) session.getAttribute("role");

        if (path.startsWith("/teacher/") && !"teacher".equals(role)) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "无教师权限");
            return;
        }
        if (path.startsWith("/student/") && !"student".equals(role)) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "无学生权限");
            return;
        }
        chain.doFilter(request, response);
    }
}
