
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
                <div>주요 소도시 정보</div>
                <div>특산품 구매</div>
                <div>일정 짜는 법 가이드</div>
                <div>게시판 사용법</div>
                <div>공지사항</div>
                <div>자주 묻는 질문</div>
                <div>고객센터</div>
            </div>
        </div>
        <input id="keyword-input" aria-label="여행 일정 검색" placeholder="여행 일정 검색" name="search-keyword">
        <button id="search-button">검색</button>
    </div>
</body>
<script src="/js/search.js"></script>
</html>
