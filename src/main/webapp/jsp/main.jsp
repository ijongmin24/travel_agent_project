<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <script src="https://code.jquery.com/jquery-3.8.0.js"></script>
    <script type="text/javascript" src="//cdn.jsdelivr.net/npm/slick-carousel@1.8.1/slick/slick.min.js"></script>
    <link rel="stylesheet" type="text/css" href="//cdn.jsdelivr.net/npm/slick-carousel@1.8.1/slick/slick.css"/>
    <link rel="stylesheet" href="/css/index.css"/>
</head>
<body>
<div>
    <div class="search">
        <jsp:include page="/jsp/search.jsp"></jsp:include>
    </div>


    <div class="banner-slider-wrapper">
        <button type="button" class="custom-prev" id="slide1-prev">❮</button>
        <div class="banner-slider">
            <%--        forEach--%>
            <div><img src="/img/info/slider-event/matsuyama.jpeg"></div>
            <div><img src="/img/info/slider-event/nagasaki.jpeg"></div>
            <div><img src="/img/info/slider-event/yakusima.jpeg"></div>
        </div>
        <button type="button" class="custom-next" id="slide1-next">❯</button>
    </div>
    <div>
        <h4>- 내 조건에 맞는 여행지는 어디일까?</h4>
    </div>
    <div class="search-filter">
        <form action="/schedule/list/others">
            <label for="region">지역</label>
            <select name="r_no" id="region">
                <option value="" selected disabled>-- 지역 선택 --</option>
                <c:forEach items="${regions}" var="r">
                    <option value="${r.r_no}">${r.r_name}</option>
                </c:forEach>
            </select>

            <%--    <select name="" id="">--%>
            <%--        <option value=""></option>--%>
            <%--    </select>--%>
            <%--    <input type="text">--%>

            <%--    <select name="" id="">--%>
            <%--        <option value=""></option>--%>
            <%--    </select>--%>
            <%--    <input type="text">--%>

            <%--    <select name="" id="">--%>
            <%--        <option value=""></option>--%>
            <%--    </select>--%>
            <%--    <input type="text">--%>

            <button>
                검색
            </button>
        </form>
    </div>

    <div>
        <h4>- 추천 일정</h4>
    </div>

    <div class="schedule">
        <c:forEach items="${top3}" var="s">
            <div class="schedule-item" onclick="location.href = '/schedule/detail?t_no='+${s.t_no}">
                <div class="schedule-img">
                    <img src="/upload/schedule/${s.t_img}">
                </div>
                <h3>${s.t_title}</h3>
            </div>
        </c:forEach>
    </div>

    <div>
        <h4>- 관광지 추천</h4>

        <div class="recommend-slider-wrapper">
            <button type="button" class="custom-prev" id="slide2-prev">❮</button>
            <div class="recommend-slider">
                <c:forEach items="${randomSA6}" var="sa">
                    <div onclick="location.href='/info/area?r_no=+${sa.sa_ba_no}'">
                        <h1>${sa.sa_name}</h1>
                        <div class="area-eng-name">${sa.sa_jp_name}</div>
                    </div>
                </c:forEach>
            </div>
            <button type="button" class="custom-next" id="slide2-next">❯</button>
        </div>
    </div>
</div>
</body>
<script src="/js/schedule/schedule_main.js"></script>
<script src="/js/info/temp.js"></script>
</html>
