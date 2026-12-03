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

        if (session == null) {
            return null;
        }
        return (UserDTO) session.getAttribute("loginUser");
    }

    public static void register(HttpServletRequest req, HttpServletResponse res) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            String userId = req.getParameter("id");
            String userName = req.getParameter("name");
            String userPw  = req.getParameter("pw");
            String userImg = req.getParameter("u_img");
            String userPhone = req.getParameter("phone");
            String userEmail = req.getParameter("mail");

            // 아이디 중복 확인
            int count = ss.selectOne("users.checkUserId", userId);

            if (count > 0) {
                req.setAttribute("error", "이미 사용중인 아이디입니다.");
                req.setAttribute("content", "/jsp/register.jsp");
                req.getRequestDispatcher("/index.jsp").forward(req, res);
                return;
            }

            UserDTO users  = new UserDTO();

            users.setU_id(userId);
            users.setU_name(userName);
            users.setU_password(userPw);
            users.setU_img("default.png");
            users.setU_phone(userPhone);
            users.setU_mail(userEmail);

            // 회원가입
            int result = ss.insert("users.insertUser", users);

            if (result == 1) {
                ss.commit();
                res.sendRedirect(req.getContextPath() + "/login");
            } else {
                ss.rollback();
                req.setAttribute("error", "회원가입에 실패했습니다.");
                req.setAttribute("content", "/jsp/register.jsp");
                req.getRequestDispatcher("/index.jsp").forward(req, res);
            }

        } catch (Exception e) {
            e.printStackTrace();
            if (ss != null) {
                ss.rollback();
            }
        } finally {
            if (ss != null) {
                ss.close();
            }
        }

    }
}
