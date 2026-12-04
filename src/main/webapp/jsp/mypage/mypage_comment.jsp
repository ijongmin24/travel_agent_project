<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="/css/mypage/mypage_main.css">
</head>
<body>
<div class="mypage-wrapper">
    <!-- 내가 쓴 댓글 -->
    <div class="menu-list">
        <div class="menu-subtitle" onclick="location.href='${pageContext.request.contextPath}/mypage/comment'">내가 쓴 댓글</div>

        <c:choose>
            <c:when test="${not empty myComments}">
                <c:forEach var="comment" items="${myComments}">
                    <div class="activity-item"
                         onclick="location.href='${pageContext.request.contextPath}/board/detail?b_no=${comment.c_b_no}'">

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
</div>
</body>
</html>
