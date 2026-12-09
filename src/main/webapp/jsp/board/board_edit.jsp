<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="/css/index.css">
    <link rel="stylesheet" href="/css/add.css">
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <script src="/js/board/editFile.js"></script>
</head>
<body>
<form action="/board/edit" method="post" enctype="multipart/form-data">

    <c:forEach items="${boards}" var="b">
        <input type="hidden" name="b_no" value="${b.b_no}">

        <div class="write-section">
            <label for="b_title">제목</label>
            <input type="text" id="b_title" name="b_title"
                   value="${b.b_title}" required>
        </div>

        <div class="write-options">
            <div class="write-section">
                <label for="category">주제</label>
                <select name="b_cg_no" id="category" required>
                    <c:forEach items="${categories}" var="cg">
                        <option value="${cg.cg_no}"
                            ${b.b_cg_no == cg.cg_no ? 'selected' : ''}>
                                ${cg.cg_name}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div class="write-section">
                <label for="place">지역</label>
                <select name="b_region_no" id="place" required>
                    <c:forEach items="${regions}" var="r">
                        <option value="${r.r_no}"
                            ${b.b_region_no == r.r_no ? 'selected' : ''}>
                                ${r.r_name}
                        </option>
                    </c:forEach>
                </select>
            </div>
        </div>
    </c:forEach>

    <div class="write-section">
        <label>본문</label>

        <div id="editor" class="content-editor" contenteditable="true"
             data-placeholder="여행 경험이나 정보를 자유롭게 작성해 주세요.">

            <c:choose>
                <c:when test="${not empty contents}">
                    <c:forEach items="${contents}" var="item">
                        <c:choose>
                            <c:when test="${item.BC_TYPE eq 'TEXT'}">
                                <div class="editor-text"><c:out value="${item.BC_CONTENT}"/></div>
                            </c:when>

                            <c:when test="${item.BC_TYPE eq 'IMAGE'}">
                                <div class="editor-image"
                                     contenteditable="false"
                                     data-existing-image="${item.BC_CONTENT}">
                                    <img src="${pageContext.request.contextPath}/uploads${item.BC_CONTENT}"
                                         alt="게시글 이미지">
                                    <button type="button" class="delete-image">×</button>
                                </div>
                            </c:when>
                        </c:choose>
                    </c:forEach>
                </c:when>

                <c:otherwise>
                    <div class="editor-text"></div>
                </c:otherwise>
            </c:choose>
        </div>

        <div class="editor-buttons">
            <button type="button" id="addImageBtn">+ 사진 삽입</button>
        </div>

        <input type="hidden" name="contentData" id="contentData">
        <input type="hidden" name="b_content" id="b_content">

        <input type="file" id="blockFile" accept="image/*" hidden>
        <input type="file" name="b_file" id="uploadFiles"
               multiple hidden>
    </div>

    <div class="write-buttons">
        <button type="button" onclick="history.back()" class="cancel-btn">
            취소
        </button>
        <button type="submit" class="submit-btn">수정 완료</button>
    </div>

</form>

</body>
</html>
