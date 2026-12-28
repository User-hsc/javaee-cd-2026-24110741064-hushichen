<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.hsc.cd.pojo.Student" %>
<%
    String mode = (String) request.getAttribute("mode");
    Student student = (Student) request.getAttribute("student");
    boolean isEdit = "edit".equals(mode);
    String no = student == null ? "" : student.getStudentNo();
    String nm = student == null ? "" : student.getName();
    String cls = student == null ? "" : student.getClassName();
    String gd = student == null ? "" : student.getGender();
    String action = isEdit
            ? request.getContextPath() + "/teacher/studentEdit"
            : request.getContextPath() + "/teacher/studentAdd";
%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title><%= isEdit ? "编辑学生" : "新增学生" %></title>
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
        <h3 style="margin-bottom:18px;"><%= isEdit ? "编辑学生" : "新增学生" %></h3>
        <% if (request.getAttribute("error") != null) { %>
        <div class="msg msg-error"><%= request.getAttribute("error") %></div>
        <% } %>
        <form method="post" action="<%= action %>">
            <% if (isEdit) { %>
            <input type="hidden" name="id" value="<%= student.getId() %>">
            <% } %>
            <div class="form-row">
                <label>学号</label>
                <input type="text" name="studentNo" value="<%= no %>" required>
            </div>
            <div class="form-row">
                <label>姓名</label>
                <input type="text" name="name" value="<%= nm %>" required>
            </div>
            <div class="form-row">
                <label>班级</label>
                <input type="text" name="className" value="<%= cls %>" required>
            </div>
            <div class="form-row">
                <label>性别</label>
                <select name="gender">
                    <option value="男" <%="男".equals(gd)?"selected":""%>>男</option>
                    <option value="女" <%="女".equals(gd)?"selected":""%>>女</option>
                </select>
            </div>
            <button type="submit" class="btn">保存</button>
            <a class="btn btn-secondary" href="${pageContext.request.contextPath}/teacher/students">返回</a>
        </form>
    </div>
</div>
</body>
</html>
