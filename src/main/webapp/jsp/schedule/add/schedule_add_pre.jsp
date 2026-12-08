<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="/css/schedule/schedule_add_pre.css">
</head>
<body>
<form class="schedule-pre-form" action="/schedule/add/pre" method="post"
      >
    <h1>새 일정 만들기</h1>
    <label for="region">지역</label>
    <select name="r_no" id="region" required>
        <option value="" selected disabled>-- 지역 선택 --</option>
        <c:forEach items="${regions}" var="r">
            <option value="${r.r_no}">${r.r_name}</option>
        </c:forEach>
    </select>

    <label for="title">여행 제목</label>
    <input type="text" id="title" name="title" required>

    <label for="startDate">시작일</label>
    <input type="date" id="startDate" name="startDate" required>
    <label for="endDate">종료일</label>
    <input type="date" id="endDate" name="endDate" required>

    <button>다음</button>
</form>
</body>
</html>
