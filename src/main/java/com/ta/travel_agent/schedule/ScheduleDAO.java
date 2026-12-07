package com.ta.travel_agent.schedule;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ta.travel_agent.MyBatis;
import com.ta.travel_agent.board.RegionDTO;
import com.ta.travel_agent.info.InfoSADTO;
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

            Map<String, String> params = new HashMap<>();

            UserDTO user = UserDAO.getUserInfo(req);
            String id = null;
            if( user != null ) {
                id = user.getU_id();
                params.put("id", id);
            }
            if( req.getParameter("r_no") != null ){
                params.put("r_no", req.getParameter("r_no"));
            }
            if( req.getParameter("keyword") != null ){
                params.put("keyword", req.getParameter("keyword"));
            }

            List<TravelDTO> travels = ss.selectList("bo.getOthersTravel", params);
            req.setAttribute("travels", travels);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ss.close();
        }
    }

    public static int importTravel(HttpServletRequest req){
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            String t_no = req.getParameter("t_no"); // 기존 TRAVEL NO
            String title = req.getParameter("title");
            String startDate = req.getParameter("startDate");
            String endDate = req.getParameter("endDate");

            System.out.println(startDate + " : " + endDate);

            String id = UserDAO.getUserInfo(req).getU_id();

            System.out.println(t_no);

            ss.getConnection()
                    .createStatement()
                    .execute("ALTER SESSION DISABLE PARALLEL DML");

            TravelDTO travelInfo = ss.selectOne("bo.getTravelInfo", t_no);

            if(id.equals( travelInfo.getT_u_id() )){
                return 0;
            }

            // TRAVEL 정보 변경
            travelInfo.setT_u_id(id);
            travelInfo.setT_title(title);
            travelInfo.setT_start_date(sdf.parse(startDate));
            travelInfo.setT_end_date(sdf.parse(endDate));

            // Title 변경, t_start_date, t_end_date 변경
            ss.insert("bo.copyTravel", travelInfo);
            int new_t_no = ss.selectOne("getTravelSeqNumber");

            // TRAVEL 복사
            List<ScheduleDTO> schedules = ss.selectList("bo.getSchedule", t_no);
            System.out.println(schedules.size());
            for( ScheduleDTO schedule : schedules ){
                int s_no = schedule.getS_no();
                schedule.setS_t_no(new_t_no);

                // SCHEDULE 복사
                ss.insert("bo.copySchedule", schedule);
                int new_s_no = ss.selectOne("bo.getScheduleSeqNo");

                List<SpotDTO> spotList = ss.selectList("bo.getSpotsFromSchedule", s_no);
                // SCHEDULE_PLACE 복사
                for(SpotDTO spot : spotList){
                    ss.insert("bo.copySchedulePlace", spot);
                }

                List<RouteDTO> routeList = ss.selectList("bo.getAllRoutesFromSchedule", s_no);
                // ROUTE 복사
                Map<String, Object> routeParams = new HashMap<>();
                for(RouteDTO route : routeList){
                    routeParams.put("s_no", new_s_no);
                    routeParams.put("s_p_no", route.getRt_spot_no_from());
                    int s_p_no_from = ss.selectOne("bo.getCopyedSchedulePlaceNumber", routeParams);
                    route.setRt_spot_no_from(s_p_no_from);
                    routeParams.put("s_p_no", route.getRt_spot_no_to());
                    int s_p_no_to = ss.selectOne("bo.getCopyedSchedulePlaceNumber", routeParams);
                    route.setRt_spot_no_to(s_p_no_to);

                    ss.insert("bo.copyRoute", route);
                }
            }

            System.out.println("copy successfully");

            ss.commit();

            return new_t_no;

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ss.close();
        }

        return 0;
    }

    public static TravelDTO getTravelInfo(HttpServletRequest req) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            String t_no = req.getParameter("t_no");

            TravelDTO travelInfo = ss.selectOne("bo.getTravelInfo", t_no);

            return travelInfo;

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            if (ss != null) {
                ss.close();
            }
        }

        return null;
    }

    public static void deleteTravel(HttpServletRequest req) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            String t_no = req.getParameter("t_no");

            UserDTO user = UserDAO.getUserInfo(req);

            if (user != null) {
                String u_id = user.getU_id();

                Map<String, String> params = new HashMap<>();
                params.put("t_no", t_no);
                params.put("u_id", u_id);

                int row = ss.delete("bo.deleteTravel", params);

                if(row == 1){
                    System.out.println("delete successfully");
                    ss.commit();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            if (ss != null) {
                ss.close();
            }
        }
    }

    public static void getScrapTravel(HttpServletRequest req, HttpServletResponse res) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            String t_no = req.getParameter("t_no");

            UserDTO user = UserDAO.getUserInfo(req);

            Map<String, String> params = new HashMap<>();
            params.put("t_no", t_no);

            Map<String, Object> result = new HashMap<>();

            if (user != null) {
                // 스크랩 여부 확인
                String u_id = user.getU_id();
                params.put("u_id", u_id);
                int check = ss.selectOne("bo.checkScrapTravel", params);

                result.put("check", check);
            }

            // 스크랩 카운트 확인
            int count = ss.selectOne("bo.getCountScrapTravel", params);
            result.put("count", count);

            String json = new Gson().toJson(result);

            res.setContentType("application/json; charset=UTF-8");
            res.getWriter().println(json);

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            if (ss != null) {
                ss.close();
            }
        }
    }

    public static void scrapTravel(HttpServletRequest req, HttpServletResponse res) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            String t_no = req.getParameter("t_no");

            UserDTO user = UserDAO.getUserInfo(req);

            if (user == null) {
                res.sendError(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }

            String u_id = user.getU_id();

            Map<String, String> params = new HashMap<>();
            params.put("t_no", t_no);
            params.put("u_id", u_id);

            // 스크랩 여부 확인
            int check = ss.selectOne("bo.checkScrapTravel", params);

            if (check == 0) {
                ss.insert("bo.scrapTravel", params);
            }
            else {
                ss.delete("bo.deleteScrapTravel", params);
            }

            // 변경사항 저장
            ss.commit();

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            if (ss != null) {
                ss.close();
            }
        }
    }

    public static void getLikeTravel(HttpServletRequest req, HttpServletResponse res) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            String t_no = req.getParameter("t_no");

            UserDTO user = UserDAO.getUserInfo(req);

            Map<String, String> params = new HashMap<>();
            params.put("t_no", t_no);

            Map<String, Object> result = new HashMap<>();

            if (user != null) {

                String u_id = user.getU_id();
                params.put("u_id", u_id);
                int check = ss.selectOne("bo.checkLikeTravel", params);

                result.put("check", check);
            }

            // 좋아요 여부 확인
            int count = ss.selectOne("bo.getCountLikeTravel", params);
            result.put("count", count);

            String json = new Gson().toJson(result);

            res.setContentType("application/json; charset=UTF-8");
            res.getWriter().println(json);

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            if (ss != null) {
                ss.close();
            }
        }
    }

    public static void likeTravel(HttpServletRequest req, HttpServletResponse res) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            String t_no = req.getParameter("t_no");

            UserDTO user = UserDAO.getUserInfo(req);

            if (user == null) {
                res.sendError(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }

            String u_id = user.getU_id();

            Map<String, String> params = new HashMap<>();
            params.put("t_no", t_no);
            params.put("u_id", u_id);

            // 좋아요 여부 확인
            int check = ss.selectOne("bo.checkLikeTravel", params);

            if (check == 0) {
                ss.insert("bo.likeTravel", params);
            }
            else {
                ss.delete("bo.deleteLikeTravel", params);
            }

            // 변경사항 저장
            ss.commit();

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            if (ss != null) {
                ss.close();
            }
        }
    }


    public static void getMyScrapTravelList(HttpServletRequest req) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            String id = UserDAO.getUserInfo(req).getU_id();

            List<TravelDTO> travels = ss.selectList("bo.getMyScrapTravel", id);
            req.setAttribute("travels", travels);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ss.close();
        }
    }


    public static void getTop3TravelByLike(HttpServletRequest req) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            List<TravelDTO> travels = ss.selectList("bo.getTop3TravelByLike");
            req.setAttribute("top3", travels);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ss.close();
        }
    }

    public static void getRandomSchedule(HttpServletRequest req) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            List<TravelDTO> randomSchedules = ss.selectList("bo.getRandomSchedule");
            req.setAttribute("randomSchedule6", randomSchedules);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ss.close();
        }
    }

    public static void getRandomSA(HttpServletRequest req) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            List<InfoSADTO> randomSAs = ss.selectList("bo.getRandomSmallArea");
            req.setAttribute("randomSA6", randomSAs);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ss.close();
        }
    }
}
