<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <script src="/js/config.js"></script>
    <script src="https://code.jquery.com/jquery-3.8.0.js"
            integrity="sha256-/kBJEgNvXFuC0vfFREdzfv7vyPT1es3X+YuHXzwOmtA=" crossorigin="anonymous"></script>
    <link rel="stylesheet" href="/css/schedule/schedule_add_main.css">
    <script src="/js/date_share.js"></script>
    <script src="/js/debounce.js"></script>
</head>
<body>

<div style="display : flex; justify-content : end; gap : 16px">
    <button id="like-button">
        <img id="heartIcon"
             src="${pageContext.request.contextPath}/img/board/heart_empty.jpg"
             alt="좋아요"
             width="22">
        좋아요 <span id="like-count">0</span>
    </button>
    <button id="scrap-button">
        <img id="scrapIcon"
             src="${pageContext.request.contextPath}/img/board/heart_empty.jpg"
             alt="좋아요"
             width="22">
        스크랩 <span id="scrap-count">0</span>
    </button>

    <button onclick="location.href='/schedule/import?t_no='+${param.t_no}">내 일정으로 불러오기</button>
</div>

<div id="schedule-img-wrapper"></div>

<div id="schedule-upload-wrapper"></div>

<div style="display: flex; flex-direction: row; width: 100%; margin-top : 20px">
    <div style="display:flex; flex-direction: column; align-items:center; gap:16px;min-width: 50%;" id="all-spot-list">
        <%--        <div class="route-container">--%>
        <%--            <button class="route-point start" id="dep">--%>
        <%--                <span class="point-icon">S</span>--%>
        <%--                <span>출발지</span>--%>
        <%--            </button>--%>

        <%--            <div id="spot-list">--%>

        <%--            </div>--%>

        <%--            <button class="add-spot">+</button>--%>

        <%--            <div class="route-line"></div>--%>

        <%--            <button class="route-point end" id="dest">--%>
        <%--                <span class="point-icon">E</span>--%>
        <%--                <span>도착지</span>--%>
        <%--            </button>--%>
        <%--        </div>--%>
    </div>

    <div class="map-wrapper">
        <div style="display:flex; flex-direction:column; align-items:center; min-width: 50%;">
            <div style="display: flex; width: 100%; gap :12px; margin-bottom: 20px">
                <div>상세 보기</div>
            </div>

            <div id="map-container" style="height: 400px; width: 400px;"></div>

            <label for="startDate">날짜</label>
            <input type="date" id="startDate">
            <label for="place">장소</label>
            <input type="text" id="place">
            <label for="memo">메모</label>
            <textarea id="memo"></textarea>
        </div>

        <div class="spend-container">
            <span>총 예상 비용</span>
            <strong id="total-price-yen">0¥</strong>
            <strong id="total-price">0원</strong>
        </div>
    </div>
</div>
</body>
<script src="/js/schedule/google_map.js"></script>
<script src="/js/schedule/exchange_rate.js"></script>
<script src="/js/schedule/schedule_get_spots.js"></script>
<script src="/js/schedule/travel_scrap_like.js"></script>
<script src="/js/schedule/schedule_img_file.js"></script>
</html>
