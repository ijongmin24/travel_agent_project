package com.ta.travel_agent.schedule;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ta.travel_agent.MyBatis;
import com.ta.travel_agent.board.RegionDTO;
import com.ta.travel_agent.schedule.route.RouteDTO;
import com.ta.travel_agent.schedule.spot.ScheduleDTO;
import com.ta.travel_agent.schedule.spot.ScheduleSpotDTO;
import com.ta.travel_agent.schedule.spot.SpotDTO;
import com.ta.travel_agent.user.UserDAO;
import com.ta.travel_agent.user.UserDTO;
import org.apache.ibatis.session.SqlSession;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ScheduleDAO {

    public static int initTravel(HttpServletRequest req) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            String id = UserDAO.getUserInfo(req).getU_id();

            Map<String, String> params = new HashMap<>();
            params.put("r_no", req.getParameter("r_no"));
            params.put("u_id", id);
            params.put("title", req.getParameter("title"));
            params.put("startDate", req.getParameter("startDate"));
            params.put("endDate", req.getParameter("endDate"));

            if( ss.insert("initTravel", params) == 1 ){
                if( ss.insert("initSchedule", params) == 1 ){
                    int t_no = ss.selectOne("getTravelSeqNumber");

                    ss.commit();

                    return t_no;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ss.close();
        }

        return 0;
    }

    public static void getRegion(HttpServletRequest req) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            List<RegionDTO> regions = ss.selectList("jmqqq.getRegion");
            req.setAttribute("regions", regions);


        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ss.close();
        }

    }

    public static void getTravel(HttpServletRequest req) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            String t_no = req.getParameter("t_no");

            List<ScheduleSpotDTO> places = ss.selectList("bo.getAllPlace", t_no);
            req.setAttribute("places", places);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ss.close();
        }
    }

    public static void getMyTravelList(HttpServletRequest req) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            String id = UserDAO.getUserInfo(req).getU_id();

            List<TravelDTO> travels = ss.selectList("bo.getMyTravel", id);
            req.setAttribute("travels", travels);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ss.close();
        }
    }

    public static void getOthersTravelList(HttpServletRequest req) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            UserDTO user = UserDAO.getUserInfo(req);
            String id = null;
            if( user != null ) {
                id = user.getU_id();
            }

            List<TravelDTO> travels = ss.selectList("bo.getOthersTravel", id);
            req.setAttribute("travels", travels);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ss.close();
        }
    }

    public static void importTravel(HttpServletRequest req){
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            String t_no = req.getParameter("t_no");
            String title = req.getParameter("title");
            String startDate = req.getParameter("startDate");
            String endDate = req.getParameter("endDate");

            System.out.println(startDate + " : " + endDate);

            String id = UserDAO.getUserInfo(req).getU_id();

            ss.getConnection()
                    .createStatement()
                    .execute("ALTER SESSION DISABLE PARALLEL DML");

            TravelDTO travelInfo = ss.selectOne("bo.getTravelInfo", t_no);
            // TRAVEL 정보 변경
            travelInfo.setT_u_id(id);
            travelInfo.setT_title(title);
            travelInfo.setT_start_date(sdf.parse(startDate));
            travelInfo.setT_end_date(sdf.parse(endDate));

            // Title 변경, t_start_date, t_end_date 변경
            ss.insert("bo.copyTravel", travelInfo);

            // TRAVEL 복사
            List<ScheduleDTO> schedules = ss.selectList("bo.getSchedule", t_no);
            for( ScheduleDTO schedule : schedules ){
                int s_no = schedule.getS_no();
                // SCHEDULE 복사
                ss.insert("bo.copySchedule", schedule);

                List<SpotDTO> spotList = ss.selectList("bo.getSpotsFromSchedule", s_no);
                // SCHEDULE_PLACE 복사
                for(SpotDTO spot : spotList){
                    ss.insert("bo.copySchedulePlace", spot);
                }

                List<RouteDTO> routeList = ss.selectList("bo.getActiveRoutesFromSchedule", s_no);
                // ROUTE 복사
                for(RouteDTO route : routeList){
                    ss.insert("bo.copyRoute", route);
                }
            }

            System.out.println("copy successfully");

            ss.commit();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ss.close();
        }
    }
}
