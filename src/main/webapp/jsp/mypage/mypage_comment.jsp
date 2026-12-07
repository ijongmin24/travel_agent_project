<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="/css/mypage/mypage_main.css">
</head>
<body>
<div class="mypage-wrapper">
    <!-- 내가 쓴 댓글 -->
    <div class="menu-list">
        <div class="menu-subtitle"><h1 style="text-align: center">내가 쓴 댓글</h1></div>

        <c:choose>
            <c:when test="${not empty comments}">
                <c:forEach var="comment" items="${comments}">
                    <div class="activity-item"
                         onclick="location.href='/board/detail?b_no=${comment.c_b_no}'">

                        <div class="activity-title">
                                ${comment.b_title}
                        </div>

                        <div class="activity-content">
                                ${comment.c_content}
                        </div>

                        <div class="activity-date">
                            <fmt:formatDate value="${comment.c_created_date}"
                                            pattern="yyyy-MM-dd"/>
                        </div>
                    </div>
                </c:forEach>
            </c:when>

            <c:otherwise>
                <div class="empty-message">
                    작성한 댓글이 없습니다.
                </div>
            </c:otherwise>
        </c:choose>
    </div>

    <div class="page">
        <c:choose>
            <c:when test="${currentPage != 1}">
                <button class="board-btn pn" type="button" onclick=
                        "location.href='/mypage/comment?p=${currentPage-1}'">이전</button>
            </c:when>
            <c:otherwise>
                <button class="board-btn pn shake" type="button" disabled>이전</button>
            </c:otherwise>
        </c:choose>
        <c:choose>
            <c:when test="${currentPage != totalPage}">
                <button class="board-btn pn" type="button" onclick=
                        "location.href='/mypage/comment?p=${currentPage + 1}'">다음</button>
            </c:when>
            <c:otherwise>
                <button class="board-btn pn shake" type="button" disabled>다음</button>
            </c:otherwise>
        </c:choose>
    </div>
    <div class="pageNum">
        <a href="/mypage/comment?p=1"> 처음 </a>
        <c:forEach begin="1" end="${totalPage}" var="i">
            <a href="/mypage/comment?p=${i}">${i}</a>
        </c:forEach>
        <a href="/mypage/comment?p=${totalPage}"> 마지막 </a>
    </div>
</div>
</body>
</html>
