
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

            <!-- 이미지 업로드 -->
            <div class="write-section">
                <label>이미지 첨부</label>

                <div class="file-upload-box">

                    <!-- ★ 수정: 기본 파일 선택 버튼 대신 디자인 버튼 -->
                    <label for="b_file" class="upload-label">
                        <span class="upload-icon">+</span>
                        <strong>여행 사진을 추가해 보세요</strong>
                        <span>클릭하여 이미지를 선택하세요.</span>
                        <small>JPG, PNG 등 이미지 파일</small>
                    </label>

                    <!-- 기존 ID 유지 -->
                    <input type="file" id="b_file" multiple accept="image/*">

                    <!-- 기존 미리보기 -->
                    <div id="preview"></div>

                    <!-- 기존 서버 전송용 input -->
                    <input type="file" name="b_file" id="uploadFiles" multiple hidden>

                </div>
            </div>
            <!-- 본문 -->
            <div class="write-section">
                <label for="b_content">본문</label>

                <!-- ★ 수정: 안내 문구 및 높이 개선 -->
                <textarea name="b_content"
                          id="b_content"
                          placeholder="여행 경험이나 정보를 자유롭게 작성해 주세요."></textarea>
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
