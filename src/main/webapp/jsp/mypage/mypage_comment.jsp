<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!DOCTYPE html>
<html>
<head>
    <title>내가 쓴 댓글</title>
    <link rel="stylesheet" href="/css/index.css">
    <link rel="stylesheet" href="/css/content.css">
</head>
<body>

<div class="container itinerary-list">
    <h1 style="text-align: center">내가 쓴 댓글</h1>

    <div class="content">

        <div class="board" style="display: flex; gap: 20px;">
            <div>게시글 제목</div>
            <div>댓글 내용</div>
            <div>작성 날짜</div>
        </div>

        <c:choose>
            <c:when test="${not empty comments}">
                <c:forEach var="comment" items="${comments}">
                    <div class="board" style="display: flex; gap: 20px;">

                        <div onclick="location.href='/board/detail?b_no=${comment.c_b_no}'">
                                ${comment.b_title}
                        </div>

                        <div>
                                ${comment.c_content}
                        </div>

                        <div>
                            <fmt:formatDate value="${comment.c_created_date}"
                                            pattern="yyyy-MM-dd"/>
                        </div>

                    </div>
                </c:forEach>
            </c:when>

            <c:otherwise>
                <div class="empty-message" style="margin-top: 20px; margin-left: 20px;">
                    작성한 댓글이 없습니다.
                </div>
            </c:otherwise>
        </c:choose>

    </div>

    <div class="page">
        <c:choose>
            <c:when test="${currentPage != 1}">
                <button class="board-btn pn" type="button"
                        onclick="location.href='/mypage/comment?p=${currentPage-1}'">
                    이전
                </button>
            </c:when>
            <c:otherwise>
                <button class="board-btn pn shake" type="button" disabled>
                    이전
                </button>
            </c:otherwise>
        </c:choose>

        <c:choose>
            <c:when test="${currentPage != totalPage}">
                <button class="board-btn pn" type="button"
                        onclick="location.href='/mypage/comment?p=${currentPage+1}'">
                    다음
                </button>
            </c:when>
            <c:otherwise>
                <button class="board-btn pn shake" type="button" disabled>
                    다음
                </button>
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