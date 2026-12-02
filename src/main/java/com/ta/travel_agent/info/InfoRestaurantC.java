package com.ta.travel_agent.info;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/info/restaurant")
public class InfoRestaurantC extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

        if (request.getParameter("r_no") == null || request.getParameter("r_no").equals("")) {
            request.setAttribute("content", "jsp/info/info_error.jsp");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        } else {
            InfoDAO.viewBA(request);
            InfoDAO.viewSA(request);
            InfoDAO.viewRes(request);

            request.setAttribute("content", "jsp/info/info_restaurant.jsp");
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        }

    }

}