package com.ta.travel_agent.schedule;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.ta.travel_agent.MyBatis;
import com.ta.travel_agent.schedule.spot.ScheduleDTO;
import com.ta.travel_agent.schedule.spot.ScheduleSpotDTO;
import com.ta.travel_agent.schedule.spot.SpotDTO;
import com.ta.travel_agent.schedule.spot.SpotOrderDTO;
import com.ta.travel_agent.schedule.route.RouteDTO;
import org.apache.ibatis.session.SqlSession;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.util.*;
import java.util.stream.Collectors;
import java.lang.reflect.Type;

public class SpotDAO {

    public static JsonObject getSchedulePlaceDetail(HttpServletRequest req, HttpServletResponse res) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            String spot_no = req.getParameter("spot_no");

            SpotDTO spot = ss.selectOne("bo.getSpotDetail", spot_no);

            JsonObject obj = new JsonObject();
            JsonParser parser = new JsonParser();
            obj.add("spot", parser.parse(spot.toJSON()));

            return obj;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ss.close();
        }
        return null;
    }

    public static JsonObject addSpot(HttpServletRequest req, HttpServletResponse res) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            Map<String, String> params = new HashMap<>();

            params.put("s_no", req.getParameter("s_no"));

            params.put("spot_name", req.getParameter("spot_name"));
            params.put("spot_address", req.getParameter("spot_address"));
            params.put("spot_latitude", req.getParameter("spot_latitude"));
            params.put("spot_longitude", req.getParameter("spot_longitude"));
            params.put("spot_spotcode", req.getParameter("spot_spotcode"));
            params.put("spot_phone", req.getParameter("spot_phone"));
            params.put("spot_postal", req.getParameter("spot_postal"));
            params.put("spot_category", req.getParameter("spot_category"));
            params.put("spot_subcategory", req.getParameter("spot_subcategory"));
            params.put("spot_price", req.getParameter("spot_price"));

            System.out.println(params);

            SpotDTO isSpot = ss.selectOne("bo.isSpot", req.getParameter("spot_spotcode"));
            if (isSpot == null ) {
                int rows = ss.insert("bo.addSpot", params);
                if( rows == 1 ) {
                    System.out.println("spot added successfully");
                    ss.commit();
                }
            }

            SpotDTO spot = ss.selectOne("bo.isSpot", req.getParameter("spot_spotcode"));
            int spot_no = spot.getSpot_no();
            int visit_order = ss.selectOne("bo.getScheduleVisitOrder", req.getParameter("s_no") );

            params.put("spot_no", String.valueOf(spot_no));
            params.put("visit_order", String.valueOf(visit_order+1));
            ss.insert("bo.addSchedulePlace", params);
            ss.commit();

            JsonObject obj = new JsonObject();
            obj.addProperty("msg", "success");

            return obj;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ss.close();
        }
        return null;

    }

    public static JsonObject deleteSpot(HttpServletRequest req, HttpServletResponse res) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            Map<String, Object> params = new HashMap<>();

            params.put("s_no", req.getParameter("s_no"));
            params.put("spot_no", req.getParameter("spot_no"));
            params.put("s_p_no", req.getParameter("s_p_no"));

            System.out.println(params);

            ss.getConnection()
                    .createStatement()
                    .execute("ALTER SESSION DISABLE PARALLEL DML");

            int visitOrder = ss.selectOne("bo.getVisitOrder", params);
            params.put("visit_order", visitOrder);

            int row = ss.delete("bo.deleteSchedulePlace", params);
            if(row == 1){
                ss.update("bo.updateVisitOrderAfterDelete", params);

                ss.commit();
            }

            JsonObject obj = new JsonObject();
            obj.addProperty("msg", "success");

            return obj;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ss.close();
        }
        return null;

    }

    public static String getSpots(HttpServletRequest req, HttpServletResponse res) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            String t_no = req.getParameter("t_no");

            List<ScheduleDTO> schedules = ss.selectList("bo.getSchedule", t_no);
            int totalPrice = 0;
            for( ScheduleDTO schedule : schedules ){
                int s_no = schedule.getS_no();
                List<SpotDTO> spotList = ss.selectList("bo.getSpotsFromSchedule", s_no);
                schedule.setSpotList(spotList);

                List<RouteDTO> routeList = ss.selectList("bo.getActiveRoutesFromSchedule", s_no);
                schedule.setRouteList(routeList);

                int totalPriceSch = ss.selectOne("bo.getTotalPriceFromSchedule", s_no);
                schedule.setS_price(totalPriceSch);
                totalPrice += totalPriceSch;
            }
            List<Integer> s_no_list = ss.selectList("bo.getScheduleNumber", t_no);

            String isMoreDay = ss.selectOne("bo.isMoreDay", t_no);

            Map<String, Object> result = new HashMap<>();

            result.put("spots", schedules);

            if(s_no_list.size() == 1){
                result.put("s_no", s_no_list.get(0));
            }
            result.put("t_no", Integer.parseInt(t_no));
            result.put("isMoreDay", isMoreDay);
            result.put("totalPrice", totalPrice);

            String json = new Gson().toJson(result);

            return json;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ss.close();
        }
        return null;
    }

    public static String addDay(HttpServletRequest req, HttpServletResponse res) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            String t_no = req.getParameter("t_no");

            ScheduleDTO lastSchedule = ss.selectOne("bo.getLastDay", t_no);
            Date lastDate = lastSchedule.getDate();
            int lastDay = lastSchedule.getS_day();
            Calendar cal = Calendar.getInstance();
            cal.setTime(lastDate);
            cal.add(Calendar.DATE, 1);

            Date newDate = cal.getTime();
            int newDay = lastDay+1;

            Map<String, Object> params = new HashMap<>();
            params.put("t_no", t_no);
            params.put("date", newDate);
            params.put("day", newDay);

            int row = ss.insert("bo.addDay", params);
            if( row == 1 ){
                System.out.println("add schedule successfully");
                ss.commit();
            }

            Map<String, Object> result = new HashMap<>();

            String json = new Gson().toJson(result);

            return json;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ss.close();
        }
        return null;
    }

    public static String updateVisitOrder(HttpServletRequest req, HttpServletResponse res) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            StringBuilder sb = new StringBuilder();
            String line;

            try (BufferedReader reader = req.getReader()) {
                while ((line = reader.readLine()) != null) {
                    sb.append(line);
                }
            }

            String json = sb.toString();

            // JSON 파싱
            Gson gson = new Gson();

            Type listType = new TypeToken<List<SpotOrderDTO>>() {}.getType();

            List<SpotOrderDTO> orderList =
                    gson.fromJson(json, listType);

            // 데이터 확인
            int s_no = orderList.get(0).getS_no();
//            for (SpotOrderDTO spot : orderList) {
//                System.out.println(
//                        spot.getSpotNo() + " : " + spot.getOrder() + " : " + spot.getS_no()
//                );
//            }

            // 데이터 변경
            ss.getConnection()
                    .createStatement()
                    .execute("ALTER SESSION DISABLE PARALLEL DML");

            for (SpotOrderDTO spot : orderList) {
                ss.update("bo.updateVisitOrder", spot);
            }

            // Route 수정
            ss.update("bo.inactiveAllRoute", s_no);

            Map<String, Object> params = new HashMap<>();
            params.put("s_no", s_no);

            List<SpotDTO> spotList = ss.selectList("bo.getSpotsFromSchedule", s_no);
            for( int i = 0; i < spotList.size() - 1; i++ ){
                int fromNo = spotList.get(i).getS_p_no();
                int toNo = spotList.get(i + 1).getS_p_no();

                params.put("fromNo", fromNo);
                params.put("toNo", toNo);

                ss.update("bo.activeRoute", params);
            }

            ss.commit();

            res.setContentType("application/json");
            res.setCharacterEncoding("UTF-8");
            res.getWriter().write("{\"success\":true}");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ss.close();
        }
        return null;
    }

    public static void updatePriceSpot(HttpServletRequest req, HttpServletResponse res){
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            Map<String, String> params = new HashMap<>();
            params.put("updated_price", req.getParameter("spot_price"));
            params.put("s_no", req.getParameter("s_no"));
            params.put("spot_no", req.getParameter("spot_no"));

            int row = ss.update("bo.updatePrice", params);
            if(row == 1){
                System.out.println("update price successfully");
            }

            ss.commit();

            res.setContentType("application/json");
            res.setCharacterEncoding("UTF-8");
            res.getWriter().write("{\"success\":true}");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ss.close();
        }
    }
}
