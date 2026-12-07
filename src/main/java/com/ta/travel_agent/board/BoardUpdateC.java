package com.ta.travel_agent.board;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/board/edit")
public class BoardUpdateC extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        BoardDAO.detail(request);

        request.setAttribute("content", "/jsp/board/board_edit.jsp");
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        request.setCharacterEncoding("UTF-8");

        int b_no = BoardDAO.editBoard(request);

        if (b_no > 0) {
            response.sendRedirect("/board/detail?b_no=" + b_no);
        } else {
            response.sendRedirect("/board");
        }
    }
}