<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="/css/login.css">
</head>
<body>
<div class="login-container">
    <h1>내 정보 수정</h1>

    <form action="/mypage/edit" method="post" enctype="multipart/form-data">

        <label for="id">아이디</label>
        <input id="id" name="id" maxlength="15" required value="${sessionScope.loginUser.u_id}" disabled>

        <label for="profile">프로필 사진</label>
        <input id="profile" name="profile" type="file" accept="image/*">

        <label for="name">이름</label>
        <input id="name" name="name" maxlength="10" required value="${sessionScope.loginUser.u_name}">

        <label for="pw">비밀번호</label>
        <input id="pw" name="pw" type="password"
               maxlength="20" required  value="${sessionScope.loginUser.u_password}">

        <label for="phone">전화번호</label>
        <input id="phone" name="phone"
               type="tel" maxlength="15" required value="${sessionScope.loginUser.u_phone}">

        <label for="mail">이메일</label>
        <input id="mail" name="mail"
               type="email" maxlength="50" required value="${sessionScope.loginUser.u_mail}">

        <button type="submit">회원 정보 변경</button>

    </form>
</div>
</body>
</html>
