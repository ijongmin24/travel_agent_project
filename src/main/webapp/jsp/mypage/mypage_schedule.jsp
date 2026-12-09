<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <script src="https://code.jquery.com/jquery-3.8.0.js"
            integrity="sha256-/kBJEgNvXFuC0vfFREdzfv7vyPT1es3X+YuHXzwOmtA=" crossorigin="anonymous"></script>
    <link rel="stylesheet" href="/css/index.css">
    <link rel="stylesheet" href="/css/content.css">
    <script src="/js/date_share.js"></script>
<body>
<div class="container itinerary-list">
    <h1 style="text-align: center">내가 만든 일정</h1>
    <div class="content">
        <div class="board" style="display: flex; gap: 20px;">
            <div>지역</div>
            <div>제목</div>
            <div>시작일</div>
            <div>종료일</div>
            <div>만든 날짜</div>
            <div>수정한 날짜</div>
            <div aria-hidden="true"></div>
        </div>
        <c:choose>
            <c:when test="${not empty travels}">
                <c:forEach items="${travels}" var="t">
                    <div class="board" style="display: flex; gap: 20px;">
                        <div>${t.r_name}</div>
                        <div onclick="location.href='/schedule/detail?t_no='+${t.t_no}">${t.t_title}</div>
                        <div>${t.t_start_date}</div>
                        <div>${t.t_end_date}</div>
                        <div>${t.t_created_date}</div>
                        <div>${t.t_updated_date}</div>
                        <button onclick="location.href = '/schedule/add/main?t_no=' + ${t.t_no} + '&r_no=' + ${t.t_r_no}">
                            수정하기
                        </button>
                    </div>
                </c:forEach>
            </c:when>

            <c:otherwise>
                <div class="empty-message" style="margin-top: 20px; margin-left: 20px;">
                    작성한 일정이 없습니다.
                </div>
            </c:otherwise>
        </c:choose>
    </div>

    <div class="page">
        <c:choose>
            <c:when test="${currentPage != 1}">
                <button class="board-btn pn" type="button" onclick=
                        "location.href='/mypage/schedule?p=${currentPage-1}'">이전
                </button>
            </c:when>
            <c:otherwise>
                <button class="board-btn pn shake" type="button" disabled>이전</button>
            </c:otherwise>
        </c:choose>
        <c:choose>
            <c:when test="${currentPage != totalPage}">
                <button class="board-btn pn" type="button" onclick=
                        "location.href='/mypage/schedule?p=${currentPage + 1}'">다음
                </button>
            </c:when>
            <c:otherwise>
                <button class="board-btn pn shake" type="button" disabled>다음</button>
            </c:otherwise>
        </c:choose>
    </div>
    <div class="pageNum">
        <a href="/mypage/schedule?p=1"> 처음 </a>
        <c:forEach begin="1" end="${totalPage}" var="i">
            <a href="/mypage/schedule?p=${i}">${i}</a>
        </c:forEach>
        <a href="/mypage/schedule?p=${totalPage}"> 마지막 </a>
    </div>
</div>
</body>
</html>
