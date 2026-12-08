<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="/css/index.css">
    <link rel="stylesheet" href="/css/content.css">
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <script src="/js/board/board.js"></script>
</head>
<body>
<div class="container board-index">
    <h1 style="text-align: center">게시판</h1>
    <div class="content">
        <div class="flex-box" style="display: flex; gap: 16px;">
            <button type="button" onclick="checkLogin()">글쓰기</button>
            <div class="drop_down">
                <select name="place" id="place">
                    <option value="">전체</option>
                    <c:forEach items="${regions}" var="r">
                        <option value="${r.r_no}"
                        ${param.place == r.r_no ? 'selected' : ''}>
                        ${r.r_name}</option>
                    </c:forEach>
                </select>
                <select name="category" id="category">
                    <option value="">주제</option>
                    <c:forEach items="${categories}" var="cg">
                        <option value="${cg.cg_no}"
                        ${param.category == cg.cg_no ? 'selected' : ''}>
                                ${cg.cg_name}</option>
                    </c:forEach>
                </select>
                <select name="sort" id="sort">
                    <option value="date" ${sort == 'date' ? 'selected' : ''}>최신순</option>
                    <option value="view" ${sort == 'view' ? 'selected' : ''}>조회순</option>
                    <option value="like" ${sort == 'like' ? 'selected' : ''}>좋아요순</option>
                </select>
            </div>
            <div class="search">
                <input type="text" id="searchInput" placeholder="검색어를 입력하세요">
                <button type="button"
                        id="searchBtn">
                    검색
                </button>
            </div>
        </div>
        <div class="board" style="display: flex; gap: 20px;">
            <div>작성자</div>
            <div>지역</div>
            <div>제목</div>
            <div>좋아요</div>
            <div>조회수</div>
            <div>날짜</div>
        </div>
        <c:forEach items="${boards}" var="b">
            <div class="board" onclick="location.href='/board/detail?b_no=' + ${b.b_no}">
                <div>${b.u_name}</div>
                <div>${b.r_name}</div>
                <div>${b.b_title}</div>
                <div>${b.b_like}</div>
                <div>${b.b_view}</div>
                <div><fmt:formatDate value="${b.b_created_date}" pattern="yyyy-MM-dd"/></div>
            </div>
        </c:forEach>
    </div>

    <div class="page">
        <c:choose>
            <c:when test="${currentPage != 1}">
                <button class="board-btn pn" type="button" onclick=
                        "location.href='/board?p=${currentPage-1}'">이전</button>
            </c:when>
            <c:otherwise>
                <button class="board-btn pn shake" type="button" disabled>이전</button>
            </c:otherwise>
        </c:choose>
        <c:choose>
            <c:when test="${currentPage != totalPage}">
                <button class="board-btn pn" type="button" onclick=
                "location.href='/board?p=${currentPage + 1}'">다음</button>
            </c:when>
            <c:otherwise>
                <button class="board-btn pn shake" type="button" disabled>다음</button>
            </c:otherwise>
        </c:choose>
    </div>
    <div class="pageNum">
        <a href="board?p=1"> 처음 </a>
        <c:forEach begin="1" end="${totalPage}" var="i">
            <a href="board?p=${i}">${i}</a>
        </c:forEach>
        <a href="board?p=${totalPage}"> 마지막 </a>
    </div>

</div>
<script>
    function checkLogin() {
        const isLogin = ${sessionScope.loginUser != null};

        if (!isLogin) {
            alert("로그인 후 이용해주세요")
            location.href = '/login';
            return;
        }

        location.href = '/board/add';
    }
</script>
</body>
</html>
