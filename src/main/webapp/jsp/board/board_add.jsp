
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>게시글 작성</title>

    <link rel="stylesheet" href="/css/index.css">
    <link rel="stylesheet" href="/css/add.css">

    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <script src="/js/board/addFile.js"></script>
</head>
<body>

<!-- ★ 수정: 전체 작성 화면을 감싸는 영역 추가 -->
<div class="board-write-page">

    <form action="/board/add" method="post" enctype="multipart/form-data">

        <!-- ★ 수정: 게시글 작성 컨테이너 -->
        <div class="board-write-container">

            <!-- ★ 추가: 작성 화면 제목 -->
            <div class="write-header">
                <h2>게시글 작성</h2>
                <p>여행 경험과 정보를 다른 사람들과 공유해 보세요.</p>
            </div>

            <!-- 제목 -->
            <div class="write-section">
                <label for="b_title">제목</label>
                <input type="text"
                       id="b_title"
                       name="b_title"
                       placeholder="제목을 입력하세요.">
            </div>

            <!-- ★ 수정: 주제와 지역을 한 줄에 배치 -->
            <div class="write-options">

                <div class="write-section">
                    <label for="category">주제</label>
                    <select name="b_category" id="category">
                        <option value="" selected disabled>주제 선택</option>
                        <c:forEach items="${categories}" var="cg">
                            <option value="${cg.cg_no}">
                                    ${cg.cg_name}
                            </option>
                        </c:forEach>
                    </select>
                </div>

                <div class="write-section">
                    <label for="region">지역</label>
                    <select name="b_region" id="region">
                        <option value="" selected disabled>지역 선택</option>
                        <c:forEach items="${regions}" var="r">
                            <option value="${r.r_no}">
                                    ${r.r_name}
                            </option>
                        </c:forEach>
                    </select>
                </div>

            </div>

            <!-- 본문 편집기 -->
            <div class="write-section">
                <label>본문</label>

                <!-- 글과 사진을 함께 작성하는 영역 -->
                <div id="editor"
                     class="content-editor"
                     contenteditable="true"
                     data-placeholder="여행 경험이나 정보를 자유롭게 작성해 주세요.">
                </div>

                <!-- 사진 삽입 버튼 -->
                <div class="editor-buttons">
                    <button type="button" id="addImageBtn">
                        + 사진 삽입
                    </button>
                </div>

                <!-- 서버 전송용 데이터 -->
                <input type="hidden"
                       name="contentData"
                       id="contentData">

                <input type="hidden"
                       name="b_content"
                       id="b_content">

                <!-- 이미지 선택 -->
                <input type="file"
                       id="blockFile"
                       accept="image/*"
                       hidden>

                <!-- 서버로 전송할 이미지 -->
                <input type="file"
                       name="b_file"
                       id="uploadFiles"
                       multiple
                       hidden>
            </div>

            <!-- ★ 수정: 버튼 영역 분리 -->
            <div class="write-buttons">

                <button type="button"
                        onclick="history.back()"
                        class="cancel-btn">
                    취소
                </button>

                <button type="submit" class="submit-btn">
                    게시글 등록
                </button>

            </div>

        </div>
    </form>
</div>

</body>
</html>
