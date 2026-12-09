package com.ta.travel_agent.mypage;

import com.ta.travel_agent.schedule.ScheduleDAO;
import com.ta.travel_agent.user.UserDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/mypage/schedule/scrap")
public class MyPageScheduleScrapC extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {
        //       페이징
        String p = req.getParameter("p");

        int pageNum = 1;

        if (p != null && !p.isEmpty()) {
            pageNum = Integer.parseInt(p);
        }

        // 스크랩 조회
        ScheduleDAO.getMyScrapTravelList(req);

        // 페이징 처리
        UserDAO.schedulePaging(pageNum, req);

        req.setAttribute("content", "/jsp/mypage/mypage_schedule_scrap.jsp");

        req.getRequestDispatcher("/index.jsp").forward(req, res);
    }


    public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException, ServletException {

    }
}