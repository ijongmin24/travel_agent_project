package com.ta.travel_agent.schedule.route;

import com.ta.travel_agent.schedule.RouteDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/route/update")
public class RouteUpdateC extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {


    }

    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        req.setCharacterEncoding("UTF-8");

        RouteDAO.updateRoute(req, res);

        res.setContentType("application/json; charset=UTF-8");
//        res.getWriter().println(obj);
    }
}