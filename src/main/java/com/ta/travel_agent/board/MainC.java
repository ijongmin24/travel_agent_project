package com.ta.travel_agent.board;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/board")
public class MainC extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
//       페이징
        String p = request.getParameter("p");

        int pageNum = 1;

        if (p != null && !p.isEmpty()) {
            pageNum = Integer.parseInt(p);
        }

//         게시글 전체 조회
        BoardDAO.select(request);

        // 페이징 처리
        BoardDAO.paging(pageNum, request);

        request.setAttribute("content", "jsp/board/board_main.jsp");

        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

    }
}