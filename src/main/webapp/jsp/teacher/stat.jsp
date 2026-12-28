<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.hsc.cd.pojo.SubjectStat" %>
<%@ page import="com.hsc.cd.pojo.Score" %>
<%@ page import="java.util.List" %>
<%@ page import="java.util.Map" %>
<%
    List<SubjectStat> subjectStats = (List<SubjectStat>) request.getAttribute("subjectStats");
    List<Score> failList = (List<Score>) request.getAttribute("failList");
    Map<String, Object> overall = (Map<String, Object>) request.getAttribute("overall");
%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>统计看板</title>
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
        <h3 style="margin-bottom:16px;">班级整体</h3>
        <div class="stat-grid">
            <div class="stat-box">
                <div class="num"><%= overall.get("avg") %></div>
                <div class="label">整体平均分</div>
            </div>
            <div class="stat-box">
                <div class="num"><%= overall.get("passRate") %></div>
                <div class="label">整体及格率</div>
            </div>
            <div class="stat-box">
                <div class="num"><%= overall.get("count") %></div>
                <div class="label">参考人次</div>
            </div>
        </div>
    </div>

    <div class="card">
        <h3 style="margin-bottom:16px;">分科目统计</h3>
        <table>
            <thead>
            <tr><th>科目</th><th>人数</th><th>平均分</th><th>及格人数</th><th>不及格人数</th><th>及格率</th><th>最高分</th><th>最低分</th></tr>
            </thead>
            <tbody>
            <% if (subjectStats == null || subjectStats.isEmpty()) { %>
            <tr><td colspan="8" style="text-align:center;color:#6b7280;">暂无统计数据</td></tr>
            <% } else {
                for (SubjectStat st : subjectStats) {
            %>
            <tr>
                <td><%= st.getSubject() %></td>
                <td><%= st.getCount() %></td>
                <td><%= st.getAvg() %></td>
                <td><%= st.getPassCount() %></td>
                <td><%= st.getFailCount() %></td>
                <td><%= st.getPassRate() %></td>
                <td><%= st.getMax() %></td>
                <td><%= st.getMin() %></td>
            </tr>
            <% } } %>
            </tbody>
        </table>
    </div>

    <div class="card">
        <h3 style="margin-bottom:16px;">不及格预警（分数 &lt; 60）</h3>
        <table>
            <thead>
            <tr><th>学号</th><th>姓名</th><th>科目</th><th>分数</th></tr>
            </thead>
            <tbody>
            <% if (failList == null || failList.isEmpty()) { %>
            <tr><td colspan="4" style="text-align:center;color:#6b7280;">暂无不及格记录</td></tr>
            <% } else {
                for (Score s : failList) {
            %>
            <tr>
                <td><%= s.getStudentNo() %></td>
                <td><%= s.getStudentName() %></td>
                <td><%= s.getSubject() %></td>
                <td><%= s.getScore() %></td>
            </tr>
            <% } } %>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>
