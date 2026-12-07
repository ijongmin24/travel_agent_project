package com.ta.travel_agent.mypage;

import com.ta.travel_agent.board.BoardDAO;
import com.ta.travel_agent.user.UserDAO;
import com.ta.travel_agent.user.UserDTO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/mypage/content")
public class MyPageContentC extends HttpServlet {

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

        // 내가 쓴 게시글 조회
        req.setAttribute("boards",
                UserDAO.getMyBoards(loginUser.getU_id()));

        // 페이징 처리
        UserDAO.paging(pageNum, req);


        req.setAttribute("content", "/jsp/mypage/mypage_content.jsp");

        req.getRequestDispatcher("/index.jsp").forward(req, res);
    }


    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {


    }
}