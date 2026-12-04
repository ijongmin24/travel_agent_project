package com.ta.travel_agent.mypage;

import com.ta.travel_agent.user.UserDAO;
import com.ta.travel_agent.user.UserDTO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/mypage")
public class MyPageC extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {

        // 로그인 사용자 정보 가져오기
        UserDTO loginUser = UserDAO.getUserInfo(req);

        if (loginUser == null) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        // 내가 쓴 게시글 조회
        req.setAttribute("myBoards",
                UserDAO.getMyBoards(loginUser.getU_id()));

        // 내가 쓴 댓글 조회
        req.setAttribute("myComments",
                UserDAO.getMyComments(loginUser.getU_id()));

        req.setAttribute("content", "/jsp/mypage/mypage_main.jsp");

        req.getRequestDispatcher("/index.jsp").forward(req, res);
    }


    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        req.setAttribute("content", "/jsp/mypage/mypage_content.jsp");

        req.getRequestDispatcher("/index.jsp").forward(req, res);


    }
}