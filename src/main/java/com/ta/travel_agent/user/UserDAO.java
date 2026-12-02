package com.ta.travel_agent.user;

import com.ta.travel_agent.MyBatis;
import org.apache.ibatis.session.SqlSession;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class UserDAO {

    public static void login(HttpServletRequest req, HttpServletResponse res) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            String userId = req.getParameter("id");
            String password = req.getParameter("pw");

            UserDTO user = ss.selectOne("users.selectUserById", userId);

            if (user != null && password.equals(user.getU_password())) {

                HttpSession session = req.getSession(true);

                // 세션 고정 공격 방지
                req.changeSessionId();

                session.setAttribute("loginUser", user);

                // 원래 접근하려던 URL 가져오기
                String returnUrl = (String) session.getAttribute("returnUrl");

                // 사용 후 삭제
                session.removeAttribute("returnUrl");

                if (returnUrl != null) {
                    res.sendRedirect(returnUrl);
                } else {
                    res.sendRedirect(req.getContextPath() + "/main");
                }
            } else {
                req.setAttribute("error", "아이디 또는 비밀번호가 틀렸습니다.");

                req.setAttribute("content", "/jsp/login.jsp");
                req.getRequestDispatcher("/index.jsp").forward(req, res);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ss.close();
        }
    }

    public static void logout(HttpServletRequest req, HttpServletResponse res) {
        try {
            HttpSession session = req.getSession(false);

            if (session != null) {
                session.invalidate();
            }

            res.sendRedirect(req.getContextPath() + "/main");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static UserDTO getUserInfo(HttpServletRequest req){
        HttpSession session = req.getSession(false);
        return (UserDTO) session.getAttribute("loginUser");
    }
}
