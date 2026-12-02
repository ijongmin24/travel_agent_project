package com.ta.travel_agent.schedule.spot;

import com.google.gson.JsonObject;
import com.ta.travel_agent.schedule.SpotDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/spot/update")
public class SpotUpdatePriceC extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {


    }

    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        SpotDAO.updatePriceSpot(req, res);
    }
}