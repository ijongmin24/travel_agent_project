package com.ta.travel_agent.schedule;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ta.travel_agent.MyBatis;
import com.ta.travel_agent.schedule.route.RouteDTO;
import com.ta.travel_agent.schedule.spot.SpotOrderDTO;
import org.apache.ibatis.session.SqlSession;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.lang.reflect.Type;
import java.util.List;

public class RouteDAO {

    public static void updateRoute(HttpServletRequest req, HttpServletResponse res) {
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

            RouteDTO route = gson.fromJson(json, RouteDTO.class);

            int row = ss.update("bo.updateRoute", route);
            if( row == 1 ){
                System.out.println("update successfully");
                ss.commit();
            }

            res.setContentType("application/json");
            res.setCharacterEncoding("UTF-8");
            res.getWriter().write("{\"success\":true}");

        } catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            ss.close();
        }
    }

    public static void addRoute(HttpServletRequest req, HttpServletResponse res) {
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

            RouteDTO route = gson.fromJson(json, RouteDTO.class);

            int row = ss.insert("bo.addRoute", route);
            if( row == 1 ){
                System.out.println("insert successfully");
                ss.commit();
            }

            res.setContentType("application/json");
            res.setCharacterEncoding("UTF-8");
            res.getWriter().write("{\"success\":true}");

        } catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            ss.close();
        }
    }

    public static void deleteRoute(HttpServletRequest req, HttpServletResponse res) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            String rt_no = req.getParameter("rt_no");

            int row = ss.delete("bo.deleteRoute", rt_no);
            if( row == 1 ){
                System.out.println("delete successfully");
                ss.commit();
            }

            res.setContentType("application/json");
            res.setCharacterEncoding("UTF-8");
            res.getWriter().write("{\"success\":true}");

        } catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            ss.close();
        }
    }
}
