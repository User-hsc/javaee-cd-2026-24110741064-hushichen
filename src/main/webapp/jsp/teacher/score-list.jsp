<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.hsc.cd.pojo.Score" %>
<%@ page import="java.util.List" %>
<%
    List<Score> scores = (List<Score>) request.getAttribute("scores");
    String studentNo = (String) request.getAttribute("studentNo");
    String subject = (String) request.getAttribute("subject");
    String className = (String) request.getAttribute("className");
%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>成绩管理</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="topbar">
    <span class="title">班级学生成绩管理系统</span>
    <span class="user">教师：<%= session.getAttribute("realName") %>
        <a href="${pageContext.request.contextPath}/logout">退出</a>
    </span>
</div>
<div class="container">
    <div class="nav">
        <a href="${pageContext.request.contextPath}/teacher/students">学生档案</a>
        <a href="${pageContext.request.contextPath}/teacher/scores">成绩管理</a>
        <a href="${pageContext.request.contextPath}/teacher/stat">统计看板</a>
    </div>

    <% if (request.getAttribute("error") != null) { %>
    <div class="msg msg-error"><%= request.getAttribute("error") %></div>
    <% } %>

    <div class="card">
        <form class="filter-bar" method="get" action="${pageContext.request.contextPath}/teacher/scores">
            <input type="text" name="studentNo" placeholder="学号" value="<%= studentNo == null ? "" : studentNo %>">
            <input type="text" name="subject" placeholder="科目" value="<%= subject == null ? "" : subject %>">
            <input type="text" name="className" placeholder="班级" value="<%= className == null ? "" : className %>">
            <button type="submit" class="btn btn-sm">查询</button>
            <a class="btn btn-sm" href="${pageContext.request.contextPath}/teacher/scoreAdd">录入成绩</a>
        </form>

        <table>
            <thead>
            <tr><th>学号</th><th>姓名</th><th>科目</th><th>分数</th><th>录入时间</th><th>操作</th></tr>
            </thead>
            <tbody>
            <% if (scores == null || scores.isEmpty()) { %>
            <tr><td colspan="6" style="text-align:center;color:#6b7280;">暂无成绩数据</td></tr>
            <% } else {
                for (Score s : scores) {
            %>
            <tr>
                <td><%= s.getStudentNo() %></td>
                <td><%= s.getStudentName() %></td>
                <td><%= s.getSubject() %></td>
                <td><%= s.getScore() %></td>
                <td><%= s.getCreateTime() == null ? "" : s.getCreateTime() %></td>
                <td>
                    <a class="btn btn-sm btn-secondary"
                       href="${pageContext.request.contextPath}/teacher/scoreEdit?id=<%= s.getId() %>">编辑</a>
                    <form method="post" style="display:inline;"
                          action="${pageContext.request.contextPath}/teacher/scoreDelete"
                          onsubmit="return confirm('确认删除该成绩？');">
                        <input type="hidden" name="id" value="<%= s.getId() %>">
                        <button type="submit" class="btn btn-sm btn-danger">删除</button>
                    </form>
                </td>
            </tr>
            <% } } %>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>
