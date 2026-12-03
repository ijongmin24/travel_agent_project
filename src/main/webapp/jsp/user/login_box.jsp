<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<div class="user-area">
<c:choose>
    <c:when test="${not empty sessionScope.loginUser}">
        <div>환영합니다 ${sessionScope.loginUser.u_name}님!</div>
        <div><button class="logout-button" onclick="location.href='/logout'">로그아웃</button></div>
    </c:when>

    <c:otherwise>
        <div>dokoe를 더 안전하고 편리하게 이용하세요</div>
        <div><button class="login-button" onclick="location.href='/login'">dokoe 로그인</button>
        <button class="register-button" onclick="location.href='/register'">dokoe 회원가입</button></div>
    </c:otherwise>
</c:choose>
</div>
</body>
</html>
