<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ko">
<head>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>dokoe</title>
    <link rel="icon" href="/img/main/main.png">
    <link rel="stylesheet" href="/css/index.css">
    <link rel="stylesheet" href="/css/footer.css">

</head>
<body class="travel-app">

<header class="masthead">
<div class="header">
    <a href="/main" class="main-logo" onclick='location.href="/main"'>
        <img src="/img/main/main.png" alt="dokoe 홈">
    </a>

    <div class="login-box">
        <jsp:include page="jsp/user/login_box.jsp"></jsp:include>
    </div>
</div>

<nav class="main-button-warp" aria-label="주 메뉴">
    <button onclick="location.href='/schedule'">일정</button>
    <button onclick="location.href='/info'">관광지 소개</button>
    <button onclick="location.href='/board'">게시판</button>
    <button onclick="location.href='/mypage'">마이페이지</button>
</nav>
</header>


<div class="content travel-content">
    <jsp:include page="${content}"></jsp:include>
</div>

<div class="site-footer">
    <jsp:include page="/jsp/footer.jsp"/>
</div>

</body>
</html>
