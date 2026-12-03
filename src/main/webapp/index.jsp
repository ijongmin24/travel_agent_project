<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <link rel="stylesheet" href="/css/index.css">
</head>
<body>

<div class="header">
    <div class="main-logo" onclick='location.href="/main"'>
        <img src="/img/main/main.png">
    </div>

    <div class="login-box">
        <jsp:include page="jsp/user/login_box.jsp"></jsp:include>
    </div>
</div>

<div class="main-button-warp">
    <button onclick="location.href='/schedule'">일정</button>
    <button onclick="location.href='/info'">관광지 소개</button>
    <button onclick="location.href='/board'">게시판</button>
    <button onclick="location.href='/mypage'">마이페이지</button>
</div>

<div class="search">
    <jsp:include page="/jsp/search.jsp"></jsp:include>
</div>

<div class="content">
    <jsp:include page="${content}"></jsp:include>
</div>




</body>
</html>