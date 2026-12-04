<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <script src="/js/config.js"></script>
    <script src="https://code.jquery.com/jquery-3.8.0.js"
            integrity="sha256-/kBJEgNvXFuC0vfFREdzfv7vyPT1es3X+YuHXzwOmtA=" crossorigin="anonymous"></script>
    <link rel="stylesheet" href="/css/schedule/schedule_add_main.css">
    <link rel="stylesheet" href="/css/schedule/schedule_add_main_route_modal.css">
    <script src="/js/date_share.js"></script>
    <script src="/js/debounce.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/sortablejs@1.15.6/Sortable.min.js"></script>
</head>
<body>

<div style="display : flex; justify-content : end; gap : 16px">
    <button onclick="location.href='/schedule/delete?t_no='+${param.t_no}">
        삭제하기
    </button>
</div>

<div id="schedule-img-wrapper"></div>

<div id="schedule-upload-wrapper"></div>

<div style="display: flex; flex-direction: row; width: 100%; margin-top : 20px">
    <div style="display:flex; flex-direction: column; align-items:center; gap:16px;min-width: 50%;"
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

        <div style="display:flex; flex-direction:column; align-items:center;">
            <div style="display: flex; width: 100%; gap :12px; margin-bottom: 20px">
                <div>상세 보기</div>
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
            <label for="price">비용 ¥</label>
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
            <strong id="total-price-yen">0¥</strong>
            <strong id="total-price">0원</strong>
        </div>
    </div>
</div>

<%-- 경로 등록 및 수정 모달 --%>
<dialog id="route-modal">
    <form id="route-form">

        <div class="route-modal-header">
            <h2 id="route-modal-title">이동 경로 정보 등록</h2>
            <button type="button" class="modal-close"
                    onclick="closeRouteModal()">×
            </button>
        </div>

        <!-- 출발지 / 도착지 -->
        <div class="route-location">
            <div>
                <label>출발 장소</label>
                <div id="route-from-name"></div>
            </div>

            <span>→</span>

            <div>
                <label>도착 장소</label>
                <div id="route-to-name"></div>
            </div>
        </div>

        <!-- 실제 전송할 ID -->
        <input type="hidden" name="rt_no">
        <input type="hidden" name="rt_s_no">
        <input type="hidden" name="rt_spot_no_from">
        <input type="hidden" name="rt_spot_no_to">

        <div class="route-form-group">
            <label for="rt_transport_type">교통수단</label>
            <select name="rt_transport_type"
                    id="rt_transport_type" required>
                <option value="">선택하세요</option>
                <option value="도보">도보</option>
                <option value="전철">전철</option>
                <option value="버스">버스</option>
                <option value="택시">택시</option>
                <option value="자동차">자동차</option>
                <option value="기타">기타</option>
            </select>
        </div>

        <div class="route-form-row">
            <div class="route-form-group">
                <label for="rt_distance">이동 거리</label>
                <input type="text" name="rt_distance"
                       id="rt_distance" placeholder="예: 3.5km">
            </div>

            <div class="route-form-group">
                <label for="rt_duration">소요 시간</label>
                <input type="text" name="rt_duration"
                       id="rt_duration" placeholder="예: 25분">
            </div>
        </div>

        <div class="route-form-group">
            <label for="rt_price">예상 비용 ¥</label>
            <input type="number" name="rt_price"
                   id="rt_price" min="0" value="0">
        </div>

        <div class="route-modal-footer">
            <button type="button" class="cancel-btn"
                    onclick="closeRouteModal()">취소
            </button>

            <button type="submit" class="save-btn">등록</button>
        </div>

    </form>
</dialog>

</body>
<script src="/js/schedule/google_map.js"></script>
<script src="/js/schedule/exchange_rate.js"></script>
<script src="/js/schedule/schedule_get_spots.js"></script>
<script src="/js/schedule/schedule_add_main.js"></script>
<script src="/js/schedule/schedule_add_main_route_modal.js"></script>
<script src="/js/schedule/schedule_img_file.js"></script>
</html>
