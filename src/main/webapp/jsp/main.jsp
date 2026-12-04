<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <script src="https://code.jquery.com/jquery-3.8.0.js"></script>
    <script type="text/javascript" src="//cdn.jsdelivr.net/npm/slick-carousel@1.8.1/slick/slick.min.js"></script>
    <link rel="stylesheet" type="text/css" href="//cdn.jsdelivr.net/npm/slick-carousel@1.8.1/slick/slick.css"/>
    <link rel="stylesheet" href="/css/schedule/schedule_main.css"/>
</head>
<body>
    <div class="banner-slider-wrapper">
        <button type="button" class="custom-prev" id="slide1-prev">❮</button>
        <div class="banner-slider">
            <%--        forEach--%>
            <div><img src="${pageContext.request.contextPath}/img/info/slider-event/matsuyama.jpeg"></div>
            <div><img src="${pageContext.request.contextPath}/img/info/slider-event/nagasaki.jpeg"></div>
            <div><img src="${pageContext.request.contextPath}/img/info/slider-event/yakusima.jpeg"></div>
        </div>
        <button type="button" class="custom-next" id="slide1-next">❯</button>
    </div>
    <div>
<h4>- 내 조건에 맞는 여행지는 어디일까?</h4>
    </div>
<div>
    <select name="" id="">
        <option value=""></option>
    </select>
    <input type="text">

    <select name="" id="">
        <option value=""></option>
    </select>
    <input type="text">

    <select name="" id="">
        <option value=""></option>
    </select>
    <input type="text">

    <select name="" id="">
        <option value=""></option>
    </select>
    <input type="text">

    <button>
        검색
    </button>

    

</div>
</body>
<script src="/js/schedule/schedule_main.js"></script>
</html>
