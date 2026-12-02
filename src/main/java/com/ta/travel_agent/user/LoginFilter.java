package com.ta.travel_agent.user;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter(urlPatterns = {
        "/mypage/*",
        "/schedule/list", "/schedule/add/pre", "/schedule/add/main", "/schedule/list/edit"
})
public class LoginFilter implements Filter {

    @Override
    public void doFilter( ServletRequest request, ServletResponse response, FilterChain chain ) throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;

        HttpServletResponse res = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);

        UserDTO loginUser = null;

        if (session != null) {
            loginUser = (UserDTO) session.getAttribute("loginUser");
        }

        if (loginUser == null) {
            String returnUrl = req.getRequestURI();

            if (req.getQueryString() != null) {
                returnUrl += "?" + req.getQueryString();
            }
            req.getSession().setAttribute("returnUrl", returnUrl);

            // 로그인 아닐때
            res.sendRedirect(req.getContextPath() + "/login" );
            return;
        }

        // 로그인 상태라면 원래 요청 진행
        chain.doFilter(req, res);
    }
}
