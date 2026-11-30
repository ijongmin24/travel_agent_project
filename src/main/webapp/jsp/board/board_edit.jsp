<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="/css/index.css">
    <link rel="stylesheet" href="/css/add.css">
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <script src="/js/board/addFile.js"></script>
</head>
<body>
<c:forEach items="${boards}" var="b">

    <form action="${pageContext.request.contextPath}/board/edit" method="post">

        <div class="container">

            <input type="hidden" name="b_no" value="${b.b_no}">

            <div>
                제목
                <input type="text" name="b_title"
                       value="${b.b_title}" required>
            </div>

            <div>
                주제
                <select name="b_cg_no" id="category">
                    <option value="">주제</option>
                    <c:forEach items="${categories}" var="cg">
                        <option value="${cg.cg_no}"
                            ${param.category == cg.cg_no ? 'selected' : ''}>
                                ${cg.cg_name}</option>
                    </c:forEach>
                </select>
            </div>

            <div>
                지역
                <select name="b_region_no" id="place">
                    <option value="">전체</option>
                    <c:forEach items="${regions}" var="r">
                        <option value="${r.r_no}"
                            ${param.place == r.r_no ? 'selected' : ''}>
                                ${r.r_name}</option>
                    </c:forEach>
                </select>
            </div>

            <div>
                <textarea name="b_content" cols="30" rows="10"
                          required>${b.b_content}</textarea>
            </div>

            <div>
                <button type="submit">수정 완료</button>

                <button type="button"
                        onclick="history.back();">
                    취소
                </button>
            </div>

        </div>

    </form>

</c:forEach>

</body>
</html>
