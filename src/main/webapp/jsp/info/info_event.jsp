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
    <!-- JS 연결 -->
    <script src="/js/info/info_event.js" defer></script>

</head>
<body>

<%-- 메인 top 고정부분 --%>
<jsp:include page="info_mainTOP.jsp"></jsp:include>

<%-- 대도시명 --%>
<div class="ba_name">
    ${viewBA[0].ba_name}
</div>

<%-- 이벤트/축제 정보 --%>
<%-- 클릭할 소도시명 --%>
<c:forEach items="${viewEvent}" var="sa" varStatus="status">
    <div class="sa_names" data-jp-name="${sa.sa_jp_name}"
         onclick="clickSA('products-${status.index}','${sa.sa_jp_name}')">
            ${sa.sa_name}
    </div>


    <div id="products-${status.index}" class="product-list">


        <c:forEach items="${sa.events}" var="e">
            <div class="area-info" data-fes="${e.e_name_jp}" data-fes-en="${e.e_name_en}">
                    <%-- 이벤트/축제 사진 --%>
                <div class="area-img">
                    <img class="festival-img">
                </div>
                    <%-- 이벤트/축제 이름 + 설명 --%>
                <div class="area-details">
                    <div class="area-name">${e.e_name} (${e.e_name_jp})</div>
                    <div class="res-description">
                        <div>${e.e_info}</div>
                        <div>장소: ${e.e_place}</div>
                        <div>기간: ${e.e_date}</div>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</c:forEach>


</body>
</html>
