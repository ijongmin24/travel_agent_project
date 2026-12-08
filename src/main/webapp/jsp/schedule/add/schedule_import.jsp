<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="/css/schedule/schedule_add_pre.css">
</head>
<body>
<form class="schedule-pre-form" action="/schedule/import" method="post"
      >
    <h1>일정 가져오기</h1>
    <label for="title">여행 제목</label>
    <input type="text" id="title" name="title" required>

    <label for="startDate">시작일</label>
    <input type="date" id="startDate" name="startDate" required value="${travelInfo.t_start_date}">
    <label for="endDate">종료일</label>
    <input type="date" id="endDate" name="endDate" required value="${travelInfo.t_end_date}">

    <input hidden name="t_no" value="${t_no}">

    <button>다음</button>
</form>
</body>
</html>
