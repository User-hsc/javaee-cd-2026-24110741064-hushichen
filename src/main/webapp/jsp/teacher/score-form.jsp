<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.hsc.cd.pojo.Score" %>
<%@ page import="com.hsc.cd.pojo.Student" %>
<%@ page import="java.util.List" %>
<%
    String mode = (String) request.getAttribute("mode");
    Score score = (Score) request.getAttribute("score");
    List<Student> students = (List<Student>) request.getAttribute("students");
    boolean isEdit = "edit".equals(mode);
    Long selStudentId = score == null ? null : score.getStudentId();
    String subject = score == null ? "" : score.getSubject();
    String scoreVal = score == null || score.getScore() == null ? "" : score.getScore().toString();
    String action = isEdit
            ? request.getContextPath() + "/teacher/scoreEdit"
            : request.getContextPath() + "/teacher/scoreAdd";
%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title><%= isEdit ? "编辑成绩" : "录入成绩" %></title>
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

    <div class="card">
        <h3 style="margin-bottom:18px;"><%= isEdit ? "编辑成绩" : "录入成绩" %></h3>
        <% if (request.getAttribute("error") != null) { %>
        <div class="msg msg-error"><%= request.getAttribute("error") %></div>
        <% } %>
        <form method="post" action="<%= action %>">
            <% if (isEdit) { %>
            <input type="hidden" name="id" value="<%= score.getId() %>">
            <% } %>
            <div class="form-row">
                <label>学生</label>
                <select name="studentId" required>
                    <option value="">请选择学生</option>
                    <% if (students != null) {
                        for (Student s : students) {
                            String selected = selStudentId != null && selStudentId.equals(s.getId()) ? "selected" : "";
                    %>
                    <option value="<%= s.getId() %>" <%= selected %>>
                        <%= s.getStudentNo() %> · <%= s.getName() %>
                    </option>
                    <% } } %>
                </select>
            </div>
            <div class="form-row">
                <label>科目</label>
                <input type="text" name="subject" value="<%= subject %>" placeholder="如 数学 / 英语 / Java" required>
            </div>
            <div class="form-row">
                <label>分数（0~100）</label>
                <input type="text" name="score" value="<%= scoreVal %>" placeholder="0~100" required>
            </div>
            <button type="submit" class="btn">保存</button>
            <a class="btn btn-secondary" href="${pageContext.request.contextPath}/teacher/scores">返回</a>
        </form>
    </div>
</div>
</body>
</html>
