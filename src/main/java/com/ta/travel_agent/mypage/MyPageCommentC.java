package com.ta.travel_agent.mypage;

import com.ta.travel_agent.user.UserDAO;
import com.ta.travel_agent.user.UserDTO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/mypage/comment")
public class MyPageCommentC extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        //       페이징
        String p = req.getParameter("p");

        int pageNum = 1;

        if (p != null && !p.isEmpty()) {
            pageNum = Integer.parseInt(p);
        }

        // 로그인 사용자 정보 가져오기
        UserDTO loginUser = UserDAO.getUserInfo(req);

        if (loginUser == null) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        // 내가 쓴 댓글 조회
        req.setAttribute("comments",
                UserDAO.getMyComments(loginUser.getU_id()));

        UserDAO.commentPaging(pageNum, req);

        req.setAttribute("content", "/jsp/mypage/mypage_comment.jsp");

        req.getRequestDispatcher("/index.jsp").forward(req, res);
    }


    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {


    }
}