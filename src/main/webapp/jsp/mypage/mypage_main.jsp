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
        <div class="profile-image">
            <c:choose>
                <c:when test="${not empty sessionScope.loginUser.u_img}">
                    <img src="${pageContext.request.contextPath}/img/uploadImg/${sessionScope.loginUser.u_img}"
                         alt="프로필 사진">
                </c:when>
                <c:otherwise>
                    <img src="${pageContext.request.contextPath}/img/uploadImg/default.png"
                         alt="기본 프로필 사진">
                </c:otherwise>
            </c:choose>
        </div>
        <div class="profile-name">
            ${sessionScope.loginUser.u_name}
        </div>
    </div>

    <div class="button-container">
        <div>내 좋아요 내역</div>
        <div>내 스크랩 내역</div>
        <div onclick="location.href='/mypage/edit'">내 정보 수정</div>
    </div>
    <!-- 내 활동 -->
    <div class="menu-section">
        <div class="menu-title">내 활동</div>

        <!-- 내 게시물 -->
        <div class="menu-list">
            <div class="menu-subtitle">내 게시물</div>

            <c:choose>
                <c:when test="${not empty myBoards}">
                    <c:forEach var="board" items="${myBoards}">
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
                        작성한 게시물이 없습니다.
                    </div>
                </c:otherwise>
            </c:choose>
        </div>

        <!-- 내가 쓴 댓글 -->
        <div class="menu-list">
            <div class="menu-subtitle">내가 쓴 댓글</div>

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

    <!-- 스크랩 -->
    <div class="menu-section">
        <div class="menu-title">스크랩</div>

        <div class="menu-list">
            <div>스크랩한 일정</div>
            <div>스크랩한 게시물</div>
        </div>
    </div>

</div>
</body>
</html>
