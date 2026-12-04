package com.ta.travel_agent.mypage;

import com.ta.travel_agent.schedule.ScheduleDAO;
import com.ta.travel_agent.user.UserDAO;
import com.ta.travel_agent.user.UserDTO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/mypage/schedule")
public class MyPageScheduleC extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {

        ScheduleDAO.getMyTravelList(req);

        req.setAttribute("content", "/jsp/mypage/mypage_schedule.jsp");

        req.getRequestDispatcher("/index.jsp").forward(req, res);
    }


    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {

    }
}