package com.ta.travel_agent.info;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/info/product")
public class InfoProductC extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        if (request.getParameter("r_no") == null || request.getParameter("r_no").equals("")) {
            request.setAttribute("content", "jsp/info/info_error.jsp");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        } else {
            InfoDAO.viewBA(request);
            InfoDAO.viewSA(request);

            request.setAttribute("content", "jsp/info/info_product.jsp");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        }
    }

}