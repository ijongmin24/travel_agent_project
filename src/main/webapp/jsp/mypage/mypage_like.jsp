<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="/css/mypage/mypage_main.css">
</head>
<body>
<div class="mypage-wrapper">
        <!-- 좋아요 누른 게시물 -->
        <div class="menu-list">    

            <div class="menu-subtitle"><h1 style="text-align: center">내 좋아요 내역</h1></div>

            <c:choose>
                <c:when test="${not empty myLikes}">
                    <c:forEach var="board" items="${myLikes}">
                        <div class="activity-item"
                             onclick="location.href='${pageContext.request.contextPath}/board/detail?b_no=${board.b_no}'">

                            <div class="activity-title">
                                    ${board.b_title}
                            </div>

                            <div class="activity-date">
                                <fmt:formatDate value="${board.b_created_date}"
                                                pattern="yyyy-MM-dd"/>
                            </div>
                        </div>
                    </c:forEach>
                </c:when>

                <c:otherwise>
                    <div class="empty-message">
                        좋아요 누른 게시물이 없습니다.
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
</div>
</body>
</html>
