package com.ta.travel_agent.schedule;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/schedule/import")
public class ScheduleImportC extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {

        String t_no = req.getParameter("t_no");
        req.setAttribute("t_no", t_no);

        TravelDTO travelInfo = ScheduleDAO.getTravelInfo(req);

        req.setAttribute("travelInfo", travelInfo);

        req.setAttribute("content", "/jsp/schedule/add/schedule_import.jsp");

        req.getRequestDispatcher("/index.jsp").forward(req, res);
    }

    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        req.setCharacterEncoding("UTF-8");

        int t_no = ScheduleDAO.importTravel(req);

        res.sendRedirect("/schedule/add/main?t_no=" + t_no);
    }
}