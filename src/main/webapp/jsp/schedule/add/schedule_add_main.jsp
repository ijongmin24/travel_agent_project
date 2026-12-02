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
    <script src="https://cdn.jsdelivr.net/npm/sortablejs@1.15.6/Sortable.min.js"></script>
</head>
<body>

<div style="display: flex; flex-direction: row; width: 100%; margin-top : 20px">
    <div style="display:flex; flex-direction: column; justify-content:center; align-items:center; gap:16px;min-width: 50%;"
         id="all-spot-list">
        <%--        <div class="route-container">--%>
        <%--            <div>day ${v.s_day} ${formatDate(v.s_date)}</div>--%>
        <%--            <button class="route-point start" id="dep">--%>
        <%--                <span class="point-icon">S</span>--%>
        <%--                <span>${first_spot} → ${last_spot}</span>--%>
        <%--            </button>--%>

        <%--            <div class="spot-list">--%>
        <%--                ${renderSpot(v.spotList)}--%>
        <%--            </div>--%>

        <%--            ${renderAddSpot(v.s_no)}--%>

        <%--            <div class="route-line"></div>--%>

        <%--            <button class="route-point end" id="dest">--%>
        <%--                <span class="point-icon">E</span>--%>
        <%--                <span>${last_spot} → ${first_spot}</span>--%>
        <%--            </button>--%>
        <%--        </div>--%>
    </div>

    <div class="map-wrapper">

        <div style="display:flex; flex-direction:column; align-items:center; justify-content:center;">
            <div style="display: flex; width: 100%; gap :12px; justify-content:center; margin-bottom: 20px">
                <button>보조 기능</button>
                <div>상세 보기</div>
                <button>다른 사람 일정 가져오기</button>
            </div>

            <div id="map-container" style="height: 400px; width: 400px;"></div>
            <div id="text-input-card">
                <input
                        type="text"
                        id="text-input"
                        placeholder="Search for a place"/>
                <input type="button" id="text-input-button" value="Search"/>

                <div id="suggestions"></div>
            </div>

            <label for="date">날짜</label>
            <input type="date" id="date" readonly>
            <label for="place">장소</label>
            <input type="text" id="place" readonly>
            <label for="price">비용</label>
            <input type="number" id="price"/>

            <div style="display: flex; align-items: center; justify-content: center; gap: 16px">
                <button id="add-spot-btn" data-s_no="" onclick="addSpot()" disabled>등록</button>
                <button id="update-spot-btn" data-s_no="" data-spot_no="" onclick="updateSpot()" disabled>수정</button>
                <button id="delete-spot-btn" data-s_no="" data-spot_no="" data-spot_visit_order=""
                        onclick="deleteSpot()" disabled>삭제
                </button>
            </div>
        </div>


        <%--    총예산--%>
        <div class="spend-container">
            <span>총 예상 비용</span>
            <strong id="total-price">0원</strong>
        </div>
    </div>
</div>
</body>
<script src="/js/schedule/google_map.js"></script>
<script src="/js/schedule/schedule_get_spots.js"></script>
<script src="/js/schedule/schedule_add_main.js"></script>
</html>
