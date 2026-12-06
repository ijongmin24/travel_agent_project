package com.ta.travel_agent;

import com.ta.travel_agent.schedule.ScheduleDAO;

import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import javax.servlet.annotation.*;

@WebServlet("/main")
public class HelloServlet extends HttpServlet {

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        ScheduleDAO.getTop3TravelByLike(request);
        ScheduleDAO.getRandomSA(request);
        ScheduleDAO.getRegion(request);

        request.setAttribute("content", "/jsp/main.jsp");

        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {

    }
}