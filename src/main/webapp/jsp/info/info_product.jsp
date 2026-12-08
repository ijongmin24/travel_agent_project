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

    <%-- 클릭할 소도시명 --%>
<<<<<<< HEAD
    <div class="sa_names">
=======
    <div class="sa_names" data-jp-name="${sa.sa_jp_name}">
>>>>>>> e6d8dae504c7c9e52b6cb0b0179cb41bd8239649
            ${sa.sa_name}
    </div>

    <%-- 해당 소도시의 제품 목록 --%>
    <div>

        <c:forEach items="${sa.products}" var="p">

            <article class="product-card">

                    <%-- 제품 사진 --%>
                <div class="product-info-img">
                    <img src="${p.p_img}">
                </div>

                    <%-- 제품 상세정보 --%>
                <div class="product-Details">
                    <span>
                            ${p.p_name}
                    </span>

                    <div>가격: ${p.p_price} 원</div>
                    <div>${p.p_info}</div>
                </div>

            </article>

        </c:forEach>

    </div>

</c:forEach>


</body>
</html>
