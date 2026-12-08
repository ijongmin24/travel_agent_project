
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="/css/search.css">
</head>
<body>
    <div class="search-flex-wrapper" style="display: flex;">
        <div class="search-dropdown">
            <button class="search-menu" type="button" onclick="handleSearchDropDown()" aria-controls="search-dropdown-list" aria-label="검색 메뉴"><span aria-hidden="true"></span></button>
            <div class="search-dropdown-list" id="search-dropdown-list" style="display: none; position: absolute; background-color: white; z-index: 999">
                <div onclick="location.href='/service'">서비스 소개</div>
                <div onclick="location.href='/terms'">이용 약관</div>
                <div onclick="location.href='/privacy'">개인정보 처리 방침</div>
                <div onclick="location.href='/info'">관광지 정보</div>
                <div onclick="location.href='/board'">여행 게시판</div>
            </div>
        </div>
        <input id="keyword-input" aria-label="여행 일정 검색" placeholder="여행 일정 검색" name="search-keyword">
        <button id="search-button">검색</button>
    </div>
</body>
<script src="/js/search.js"></script>
</html>
