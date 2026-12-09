<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <link rel="stylesheet" href="/css/index.css">
    <link rel="stylesheet" href="/css/detail.css">
    <script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
    <script src="/js/board/comment.js"></script>
    <script src="/js/board/like.js"></script>
</head>
<body>
<div class="container">
    <c:forEach items="${boards}" var="b">
    <div class="wrap">
        <div>
            <div>${b.b_title}</div>
            <c:if test="${sessionScope.loginUser.u_id eq b.b_u_id}">
                <button type="button"
                        onclick="location.href='/board/edit?b_no=${b.b_no}'">
                    수정
                </button>

                <button type="button"
                        onclick="if(confirm('정말 삭제하시겠습니까?')) {
                                location.href='/board/delete?b_no=${b.b_no}';
                                }">
                    삭제
                </button>
            </c:if>
        </div>
        <div>${b.cg_name}</div>
        <div>${b.r_name}</div>
            <%-- 본문 텍스트 및 이미지 출력 --%>
        <div class="board_content">
            <c:forEach items="${contents}" var="item">
                <c:choose>
                    <c:when test="${item.BC_TYPE eq 'TEXT'}">
                        <span class="content_text"><c:out value="${item.BC_CONTENT}"/></span>
                    </c:when>

                    <c:when test="${item.BC_TYPE eq 'IMAGE'}">
                        <img class="content_image"
                             src="${pageContext.request.contextPath}/uploads${item.BC_CONTENT}"
                             alt="게시글 이미지">
                    </c:when>
                </c:choose>
            </c:forEach>
        </div>

        <div class="board-actions">
            <button type="button"
                    id="likeBtn"
                    data-no="${b.b_no}"
                    data-liked="${isLiked}"
                    data-empty="/img/board/heart_empty.jpg"
                    data-filled="/img/board/heart_filled.jpg">

                <img id="heartIcon"
                     src="/img/board/${isLiked == 1 ? 'heart_filled.jpg' : 'heart_empty.jpg'}"
                     alt="좋아요"
                     width="22">

                좋아요 <span id="likeCount">${likeCount}</span>
            </button>
        </div>
    </c:forEach>


    <div class="comment_write">
        <textarea name="c_content" id="c_content"
                  placeholder="댓글을 입력해주세요."
                  data-no="${boards[0].b_no}"></textarea>
        <div class="comment_write_button">
            <button type="button" id="cancelBtn">취소</button>
            <button type="button" id="submitBtn">등록</button>
        </div>
    </div>

    <div class="comment">
        <div id="commentList"
             data-delete-url="/board/comment/delete">
            <c:forEach items="${comments}" var="com">

                <div class="comment_item">
                    <div class="comment_writer"> ${com.u_name} </div>
                    <div class="comment_content"> ${com.c_content}
                        <div class="reply-edit-btn">
                            <c:if test="${sessionScope.loginUser.u_id eq com.c_u_id}">
                            <button type="button"
                                    class="deleteCommentBtn"
                                    data-no="${com.c_no}"
                                    data-b_no="${boards[0].b_no}">
                                삭제
                            </button>
                        <button type="button"
                                class="editCommentBtn"
                                data-no="${com.c_no}"
                                data-b_no="${boards[0].b_no}">
                            수정
                        </button>
                            </c:if>

                    </div>
                    </div>
                    <div class="comment_info">
                        <span><fmt:formatDate value="${com.c_created_date}" pattern="yyyy-MM-dd"/></span>
                        <button type="button"
                                class="replyBtn"
                                data-no="${com.c_no}">
                            답글
                        </button>
                    </div>

                    <div class="reply_list">
                        <c:forEach items="${com.replies}" var="reply">

                            <div class="reply_item">
                                <div class="comment_writer">
                                        ${reply.u_name}
                                </div>

                                <div class="comment_content">
                                        ${reply.c_content}
                                </div>

                                <div class="comment_info">
                                    <fmt:formatDate value="${reply.c_created_date}"
                                                    pattern="yyyy-MM-dd"/>
                                </div>
                            </div>

                        </c:forEach>
                    </div>
                </div>
            </c:forEach>
        </div>
    </div>


</div>


</body>
</html>
