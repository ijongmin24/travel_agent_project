
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="/css/footer.css">
</head>
<body>
<footer class="footer">
    <div class="footer-inner">

        <!-- 로고 및 소개 -->
        <div class="footer-brand">
            <h2>dokoe.</h2>
            <p>일본의 숨은 여행지부터 나만의 여행 일정까지.</p>
            <span>日本の旅を、もっと自由に。</span>
        </div>

        <!-- 푸터 메뉴 -->
        <div class="footer-menu">

            <div class="footer-menu-group">
                <h3>여행하기</h3>
                <a href="${pageContext.request.contextPath}/schedule">여행 일정</a>
                <a href="${pageContext.request.contextPath}/info">관광지 정보</a>
            </div>

            <div class="footer-menu-group">
                <h3>커뮤니티</h3>
                <a href="${pageContext.request.contextPath}/board">여행 게시판</a>
            </div>

            <div class="footer-menu-group">
                <h3>서비스</h3>
                <a href="${pageContext.request.contextPath}/service">서비스 소개</a>
                <a href="${pageContext.request.contextPath}/terms">이용약관</a>
                <a href="${pageContext.request.contextPath}/privacy">개인정보 처리방침</a>
            </div>

        </div>

    </div>

    <!-- 하단 정보 -->
    <div class="footer-bottom">
        <p>© 2026 dokoe. All rights reserved.</p>
        <p>Travel Japan with dokoe.</p>
    </div>
</footer>

</body>
</html>
