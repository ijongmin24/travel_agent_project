package com.ta.travel_agent.schedule.spot;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import com.ta.travel_agent.schedule.SpotDAO;

@WebServlet("/spot/order")
public class SpotOrderC extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {

    }

    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        SpotDAO.updateVisitOrder(req, res);
    }
}