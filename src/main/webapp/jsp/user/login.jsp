<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="/css/login.css">
</head>
<body>
<div class="login-container">
    <h1>로그인</h1>
    <form action="/login" method="post">
        <label for="id">아이디</label>
        <input id="id" name="id" required>
        <label for="pw">패스워드</label>
        <input id="pw" name="pw" type="password" required>
        <c:if test="${not empty error}">
            <div class="error-msg">${error}</div>
        </c:if>
        <button>확인</button>
    </form>
</div>
</body>
</html>
