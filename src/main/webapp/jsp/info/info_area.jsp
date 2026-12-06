<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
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

<%-- 대도시명 --%>
<div class="ba_name">
    ${viewBA[0].ba_name}
</div>

<%-- 소도시명 --%>
<c:forEach items="${viewSA}" var="sa">
    <div class="area-info">
            <%-- 지역 사진 --%>
        <div class="area-eng-name">${sa.sa_jp_name}</div>
            <%-- 지역 이름 + 설명 --%>
        <div class="area-details">

            <div class="area-name">${sa.sa_name}</div>
            <div class="area-description">${sa.sa_info}</div>
        </div>

    </div>
</c:forEach>

</body>
<script src="/js/info/temp.js"></script>
</html>
