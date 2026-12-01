<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="/css/schedule/schedule_add_pre.css">
</head>
<body>
<form class="schedule-pre-form" action="/schedule/add/pre" method="post"
      style="display: flex; align-items: center; justify-content: center; width: 100%; height: 300px; gap : 16px">
    <label for="region">지역</label>
    <select name="r_no" id="region" required>
        <option value="" selected disabled>-- 지역 선택 --</option>
        <c:forEach items="${regions}" var="r">
            <option value="${r.r_no}">${r.r_name}</option>
        </c:forEach>
    </select>

    <label for="title">여행 제목</label>
    <input type="text" name="title" required>

    <label for="startDate">시작일</label>
    <input type="date" name="startDate" required>
    <label for="endDate">종료일</label>
    <input type="date" name="endDate" required>

    <button>다음</button>
</form>
</body>
</html>
