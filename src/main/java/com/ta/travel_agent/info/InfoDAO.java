package com.ta.travel_agent.info;

import com.ta.travel_agent.MyBatis;
import com.ta.travel_agent.user.UserDAO;
import com.ta.travel_agent.user.UserDTO;
import org.apache.ibatis.session.SqlSession;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public class InfoDAO {
    // 관광지 메인화면 HOT 게시물
    public static void viewHotBoard(HttpServletRequest request) {
        SqlSession ss = null;
        try {
            ss = MyBatis.connect();
            String r_no = request.getParameter("r_no");
            List<BoardDTO> boards = ss.selectList("gyu.viewHotBoard", r_no);
            request.setAttribute("boards", boards);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (ss != null) {
                ss.close();
            }
        }
    }

    // 특산품 페이지
    public static void viewProduct(HttpServletRequest request) {
        SqlSession ss = null;
        try {
            ss = MyBatis.connect();
            String r_no = request.getParameter("r_no");
            List<InfoProductDTO> products = ss.selectList("gyu.viewProducts", r_no);
            request.setAttribute("products", products);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (ss != null) {
                ss.close();
            }
        }
    }

    // 대도시 조회 (BigArea)
    public static void viewBA(HttpServletRequest request) {
        SqlSession ss = null;
        try {
            ss = MyBatis.connect();
            String r_no = request.getParameter("r_no");
            List<InfoBADTO> viewBA = ss.selectList("gyu.viewBA", r_no);
            request.setAttribute("viewBA", viewBA);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (ss != null) {
                ss.close();
            }
        }
    }

    // 소도시 조회 (SmallArea)
    public static void viewSA(HttpServletRequest request) {
        SqlSession ss = null;
        try {
            ss = MyBatis.connect();
            String r_no = request.getParameter("r_no");
            List<InfoSADTO> viewSA = ss.selectList("gyu.viewSA", r_no);

            for (InfoSADTO infoSADTO : viewSA) {
                int sa_no = infoSADTO.getSa_no();
                List<InfoProductDTO> products = ss.selectList("gyu.viewProducts", sa_no);
                infoSADTO.setProducts(products);
            }
            request.setAttribute("viewSA", viewSA);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (ss != null) {
                ss.close();
            }
        }
    }

    // 가게 조회
    public static void viewRes(HttpServletRequest request) {
        SqlSession ss = null;
        try {
            ss = MyBatis.connect();
            String r_no = request.getParameter("r_no");
            List<InfoSADTO> sas = ss.selectList("gyu.viewSA", r_no);
            for (InfoSADTO sa : sas) {
                int sa_no = sa.getSa_no();
                List<InfoRestaurantDTO> restaurants = ss.selectList("gyu.viewRes", sa_no);
                sa.setRestaurants(restaurants);
            }
            request.setAttribute("viewRes", sas);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (ss != null) {
                ss.close();
            }
        }
    }

    // 이벤트 조회
    public static void viewEvent(HttpServletRequest request) {
        SqlSession ss = null;
        try {
            ss = MyBatis.connect();
            String r_no = request.getParameter("r_no");
            List<InfoSADTO> sas = ss.selectList("gyu.viewSA", r_no);
            for (InfoSADTO sa : sas) {
                int sa_no = sa.getSa_no();
                List<InfoEventDTO> events = ss.selectList("gyu.viewEvent", sa_no);
                sa.setEvents(events);
            }
            request.setAttribute("viewEvent", sas);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (ss != null) {
                ss.close();
            }
        }
    }

    public static void getRestaurants(HttpServletRequest request, HttpServletResponse response) {
        Properties properties = new Properties();

        InputStream input = InfoDAO.class
                .getClassLoader()
                .getResourceAsStream("db.properties");

        try {
            properties.load(input);
            String apiKey = properties.getProperty("hotpepper");
            System.out.println(apiKey);
            String addr = request.getParameter("address");
            System.out.println(addr);
            String url = "http://webservice.recruit.co.jp/hotpepper/gourmet/v1/"
                    + "?count=10&key=" + URLEncoder.encode(apiKey, "UTF-8")
                    + "&address=" + URLEncoder.encode(addr, "UTF-8")
                    + "&format=json";

            URL apiUrl = new URL(url);

            HttpURLConnection conn =
                    (HttpURLConnection) apiUrl.openConnection();

            conn.setRequestMethod("GET");

            response.setContentType("application/json;charset=UTF-8");
            try (InputStream in = conn.getInputStream()) {
                in.transferTo(response.getOutputStream());
            } finally {
                conn.disconnect();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }


    public static void getProduct3(HttpServletRequest request) {
        SqlSession ss = null;
        try {
            ss = MyBatis.connect();
            List<InfoProductDTO> products = ss.selectList("gyu.getProduct3");

            request.setAttribute("products", products);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (ss != null) {
                ss.close();
            }
        }
    }

    public static void getRandomSA(HttpServletRequest request) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            List<InfoSADTO> randomSAs = ss.selectList("bo.getRandomRestaurant");
            request.setAttribute("randomSA6", randomSAs);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ss.close();
        }
    }
}








