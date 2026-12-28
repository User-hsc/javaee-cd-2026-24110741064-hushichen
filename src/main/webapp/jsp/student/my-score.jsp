<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.hsc.cd.pojo.PersonalStat" %>
<%@ page import="com.hsc.cd.pojo.Score" %>
<%@ page import="java.util.List" %>
<%
    PersonalStat stat = (PersonalStat) request.getAttribute("stat");
    List<Score> scores = stat == null ? null : stat.getScores();
%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>我的成绩</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="topbar">
    <span class="title">班级学生成绩管理系统</span>
    <span class="user">学生：<%= session.getAttribute("realName") %>
        <a href="${pageContext.request.contextPath}/logout">退出</a>
    </span>
</div>
<div class="container">
    <div class="card">
        <h3 style="margin-bottom:16px;">我的统计</h3>
        <div class="stat-grid">
            <div class="stat-box">
                <div class="num"><%= stat.getAvg() %></div>
                <div class="label">个人平均分</div>
            </div>
            <div class="stat-box">
                <div class="num"><%= stat.getPassCount() %></div>
                <div class="label">及格门数</div>
            </div>
            <div class="stat-box">
                <div class="num"><%= stat.getFailCount() %></div>
                <div class="label">不及格门数</div>
            </div>
            <div class="stat-box">
                <div class="num"><%= stat.getRank() %><span style="font-size:14px;color:#6b7280;"> / <%= stat.getStudentCount() %></span></div>
                <div class="label">班级排名（按平均分）</div>
            </div>
        </div>
    </div>

    <div class="card">
        <h3 style="margin-bottom:16px;">我的成绩</h3>
        <table>
            <thead>
            <tr><th>科目</th><th>分数</th><th>录入时间</th></tr>
            </thead>
            <tbody>
            <% if (scores == null || scores.isEmpty()) { %>
            <tr><td colspan="3" style="text-align:center;color:#6b7280;">暂无成绩</td></tr>
            <% } else {
                for (Score s : scores) {
            %>
            <tr>
                <td><%= s.getSubject() %></td>
                <td><%= s.getScore() %></td>
                <td><%= s.getCreateTime() == null ? "" : s.getCreateTime() %></td>
            </tr>
            <% } } %>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>
