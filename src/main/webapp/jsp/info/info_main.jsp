<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <!-- Info　Main CSS -->
    <link rel="stylesheet" href="/css/info/info.css">

    <!-- Slick 기본 CSS -->
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/slick-carousel@1.8.1/slick/slick.css">

    <!-- Slick 테마 CSS -->
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/slick-carousel@1.8.1/slick/slick-theme.css">
</head>
<body>

<%-- 메인 top 고정부분 --%>
<jsp:include page="info_mainTOP.jsp"></jsp:include>

<%-- Main slider --%>
<div class="single-item">
    <%--    <h1>현재 진행중인 이벤트 배너</h1>--%>
    <button class="prev-btn">❮</button>

    <div class="slider eventslider">
        <div>
            <figure><img src="/img/info/slider-event/hachioji.png" alt="하치오지 여행 풍경">
                <figcaption>하치오지<span lang="ja">八王子</span></figcaption>
            </figure>
        </div>
        <div>
            <figure><img src="/img/info/slider-event/otaru.png" alt="오타루 여행 풍경">
                <figcaption>오타루<span lang="ja">小樽</span></figcaption>
            </figure>
        </div>
        <div>
            <figure><img src="/img/info/slider-event/kanazawa.png" alt="카나자와 여행 풍경">
                <figcaption>카나자와<span lang="ja">金沢</span></figcaption>
            </figure>
        </div>
    </div>

    <button class="next-btn">❯</button>
</div>

<%-- 특산품 추천 --%>
<div class="specialty-product-recommend">
    <h1>요즘 많이 찾는 지역 특산품은 뭘까?</h1>
    <div class="recommend">
        <c:forEach items="${products}" var="p">
            <div onclick="location.href='/info/product?r_no='+${p.p_ba_no}">
                <img src="${p.p_img}">
                <span>${p.p_name}</span>
            </div>
        </c:forEach>
    </div>
</div>

<div class="recommend-board">
    <%-- 식당 추천 --%>
    <div>
        <h1 id="resH1">요즘 찾는 맛집</h1>
        <div class="single-item2">
            <button class="prev-btn2">❮</button>

            <div class="slider restaurant-slider">
                <c:forEach items="${randomSA6}" var="sa">
                    <div class="sa_names" data-jp-name="${sa.sa_jp_name}" data-sa_ba_no="${sa.sa_ba_no}" data-sa_no="${sa.sa_no}">${sa.sa_name}</div>
                </c:forEach>
            </div>

            <button class="next-btn2">❯</button>
        </div>
    </div>
    <%-- 게시판 --%>
        <div class="info-mini-board">
        <h1 id="infoBoard-title">여행자들의 인기 글</h1>
        <c:forEach items="${boards}" var="b">
                <div class="info-mini-boards" onclick="location.href='/board/detail?b_no='+${b.b_no}">
                    <span class="mini-board-title">${b.b_title}</span>
                    <span class="mini-board-meta">
                    <time><span class="mini-board-label">날짜</span><fmt:formatDate value="${b.b_created_date}"
                                                                                  pattern="yyyy-MM-dd"/></time>
                    <span class="mini-board-author"><span class="mini-board-label">유저</span>${b.u_name}</span>
                </span>
                </div>
                </c:forEach>
            </div>
</div>

            <!-- jQuery -->
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>

    <!-- Slick JS -->
    <script src="https://cdn.jsdelivr.net/npm/slick-carousel@1.8.1/slick/slick.min.js"></script>

<%-- Main Slider JS --%>
<script src="/js/info/info_main.js"></script>
<script src="/js/info/restaurant_tl_data.js"></script>
<script src="/js/info/temp3.js"></script>

</body>
</html>
