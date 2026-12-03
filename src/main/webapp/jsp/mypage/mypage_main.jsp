<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="/css/mypage/mypage_main.css">
</head>
<body>
<div class="mypage-wrapper">
    <div class="profile-container">
        <div class="profile-image">프로필 사진</div>
        <div class="profile-name">
            ${sessionScope.loginUser.u_name}님
        </div>
    </div>

    <div class="button-container">
        <div>내 좋아요 내역</div>
        <div>내 스크랩 내역</div>
        <div onclick="location.href='/mypage/edit'">내 정보 수정</div>
    </div>

    <div class="menu-section">
        <div class="menu-title">내 활동</div>

        <div class="menu-list">
            <div>내 일정</div>
            <div>내 게시물</div>
            <div>내가 쓴 댓글</div>
        </div>
    </div>

    <div class="menu-section">
        <div class="menu-title">스크랩</div>

        <div class="menu-list">
            <div>스크랩한 일정</div>
            <div>스크랩한 게시물</div>
        </div>
    </div>
</body>
</html>
