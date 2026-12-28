<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>登录 · 成绩管理系统</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="login-wrap">
    <div class="card">
        <h2 style="margin-bottom:18px;">班级学生成绩管理系统</h2>
        <% if (request.getAttribute("error") != null) { %>
        <div class="msg msg-error"><%= request.getAttribute("error") %></div>
        <% } %>
        <form method="post" action="${pageContext.request.contextPath}/login">
            <div class="form-row">
                <label>用户名</label>
                <input type="text" name="username" placeholder="教师 teacher / 学生 student" required>
            </div>
            <div class="form-row">
                <label>密码</label>
                <input type="password" name="password" placeholder="初始密码 123456" required>
            </div>
            <button type="submit" class="btn" style="width:100%;">登录</button>
        </form>
    </div>
</div>
</body>
</html>
