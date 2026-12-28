<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>提示</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="login-wrap">
    <div class="card">
        <h2 style="margin-bottom:14px;">页面提示</h2>
        <div class="msg msg-error">
            <%
                String code = request.getParameter("code");
                if ("404".equals(code)) { out.print("页面不存在或已被移动。"); }
                else if ("403".equals(code)) { out.print("您没有访问该页面的权限。"); }
                else if ("500".equals(code)) { out.print("服务器处理出错，请稍后重试或联系教师。"); }
                else { out.print("操作出现异常，请返回重试。"); }
            %>
        </div>
        <a class="btn btn-secondary" href="${pageContext.request.contextPath}/login">返回登录页</a>
    </div>
</div>
</body>
</html>
