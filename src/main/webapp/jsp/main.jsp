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
<div class="travel-home">
    <div class="search">
        <jsp:include page="/jsp/search.jsp"></jsp:include>
    </div>


    <div class="banner-slider-wrapper">
        <button type="button" class="custom-prev" id="slide1-prev" aria-label="이전 슬라이드">❮</button>
        <div class="banner-slider">
            <%--        forEach--%>
            <div><figure><img src="/img/info/slider-event/matsuyama.jpeg" alt="마쓰야마 여행 풍경"><figcaption>마쓰야마<span lang="ja">松山</span></figcaption></figure></div>
            <div><figure><img src="/img/info/slider-event/nagasaki.jpeg" alt="나가사키 여행 풍경"><figcaption>나가사키<span lang="ja">長崎</span></figcaption></figure></div>
            <div><figure><img src="/img/info/slider-event/yakusima.jpeg" alt="야쿠시마 여행 풍경"><figcaption>야쿠시마<span lang="ja">屋久島</span></figcaption></figure></div>
<%--            <div><figure><img src="/img/info/slider-event/hachioji.png" alt="하치오지 여행 풍경"><figcaption>하치오지<span lang="ja">八王子</span></figcaption></figure></div>--%>
<%--            <div><figure><img src="/img/info/slider-event/otaru.png" alt="오타루 여행 풍경"><figcaption>오타루<span lang="ja">小樽</span></figcaption></figure></div>--%>
<%--            <div><figure><img src="/img/info/slider-event/kanazawa.png" alt="카나자와 여행 풍경"><figcaption>카나자와<span lang="ja">金沢</span></figcaption></figure></div>--%>
        </div>
        <button type="button" class="custom-next" id="slide1-next" aria-label="다음 슬라이드">❯</button>
    </div>

    <div class="wanted-region-wrapper">
        <h1>어느 지역으로 떠날까요?</h1>

        <div class="search-filter">
            <form action="/info/main">
                <label for="region">지역</label>
                <select name="r_no" id="region">
                    <option value="" selected disabled>-- 지역 선택 --</option>
                    <c:forEach items="${regions}" var="r">
                        <option value="${r.r_no}">${r.r_name}</option>
                    </c:forEach>
                </select>

                <button>
                    이동
                </button>
            </form>
        </div>
    </div>

    <div class="recommend-schedule-wrapper">
        <h2>추천 일정</h2>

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
    </div>

    <div class="recommend-tour-spot-wrapper">
        <h2>추천 관광지</h2>

        <div class="recommend-slider-wrapper">
            <button type="button" class="custom-prev" id="slide2-prev" aria-label="이전 슬라이드">❮</button>
            <div class="recommend-slider">
                <c:forEach items="${randomSA6}" var="sa">
                    <div onclick="location.href='/info/area?r_no='+${sa.sa_ba_no}">
                        <h1>${sa.sa_name}</h1>
                        <div class="area-eng-name">
                            ${sa.sa_jp_name}
<%--                            <img src='${imageUrl}'>--%>
                        </div>
                    </div>
                </c:forEach>
            </div>
            <button type="button" class="custom-next" id="slide2-next" aria-label="다음 슬라이드">❯</button>
        </div>
    </div>
</div>
</body>
<script src="/js/info/temp.js"></script>
<script src="/js/schedule/schedule_main.js"></script>
</html>
