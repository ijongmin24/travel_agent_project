package com.ta.travel_agent.user;

import com.oreilly.servlet.multipart.*;
import com.ta.travel_agent.MyBatis;
import com.ta.travel_agent.board.BoardDTO;
import com.ta.travel_agent.board.CommentsDTO;
import com.ta.travel_agent.schedule.TravelDTO;
import com.ta.travel_agent.schedule.spot.ScheduleDTO;
import org.apache.ibatis.session.SqlSession;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.IOException;
import java.util.*;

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

                req.setAttribute("content", "/jsp/user/login.jsp");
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

            // 아이디 누락 확인
            if (userId == null || userId.trim().isEmpty()) {
                req.setAttribute("error", "아이디를 입력해주세요.");
                req.setAttribute("content", "/jsp/user/register.jsp");
                req.getRequestDispatcher("/index.jsp").forward(req, res);
                return;
            }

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

    public static void editProfile(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        SqlSession ss = null;
        File savedFile = null;

        try {
            ss = MyBatis.connect();

            req.setCharacterEncoding("UTF-8");

            // 로그인 사용자 확인
            UserDTO loginUser = getUserInfo(req);

            if (loginUser == null) {
                res.sendRedirect(req.getContextPath() + "/login");
                return;
            }

            // 이미지 저장 폴더
            String saveRealPath = req.getServletContext().getRealPath("img/uploadImg");

            File saveDir = new File(saveRealPath);

            if (!saveDir.exists() && !saveDir.mkdirs()) {
                throw new Exception("이미지 저장 폴더 생성 실패");
            }

            Map<String, String> params = new HashMap<>();

            String newImg = loginUser.getU_img();

            // Multipart 데이터 읽기
            MultipartParser mr = new MultipartParser(
                    req,
                    30 * 1024 * 1024,
                    true,
                    true,
                    "utf-8"
            );

            Part part;

            while ((part = mr.readNextPart()) != null) {

                if (part.isParam()) {

                    ParamPart param = (ParamPart) part;

                    params.put(
                            param.getName(),
                            param.getStringValue()
                    );

                } else if (part.isFile()) {

                    FilePart filePart = (FilePart) part;

                    if (!"profile".equals(part.getName())) {
                        continue;
                    }

                    if (filePart.getFileName() == null ||
                            filePart.getFileName().isEmpty()) {
                        continue;
                    }

                    String contentType = filePart.getContentType();

                    if (contentType == null || !contentType.startsWith("image/")) {
                        throw new Exception("이미지 파일만 업로드할 수 있습니다.");
                    }

                    // 파일명 중복 방지
                    filePart.setRenamePolicy(new DefaultFileRenamePolicy());

                    filePart.writeTo(saveDir);

                    String fileName = filePart.getFileName();

                    File uploadedFile = new File(saveDir, fileName);

                    // DB에 저장할 파일명을 짧게 생성
                    String extension = "";

                    int dot = fileName.lastIndexOf(".");

                    if (dot >= 0) {
                        extension = fileName.substring(dot).toLowerCase();
                    }

                    String newFileName =
                            UUID.randomUUID().toString().replace("-", "").substring(0, 12)
                                    + extension;

                    savedFile = new File(saveDir, newFileName);

                    if (!uploadedFile.renameTo(savedFile)) {
                        uploadedFile.delete();
                        throw new Exception("프로필 사진 저장 실패");
                    }

                    newImg = newFileName;
                }
            }

            // 수정할 회원정보 생성
            UserDTO user = new UserDTO();

            user.setU_id(loginUser.getU_id());
            user.setU_name(params.get("name"));

            // 비밀번호를 비워서 보내면 기존 비밀번호 유지
            String pw = params.get("pw");

            if (pw == null || pw.isEmpty()) {
                user.setU_password(loginUser.getU_password());
            } else {
                user.setU_password(pw);
            }

            user.setU_img(newImg);
            user.setU_phone(params.get("phone"));
            user.setU_mail(params.get("mail"));

            // 회원정보 수정
            int result = ss.update("users.updateUser", user);

            if (result == 1) {

                ss.commit();

                // 세션 정보 갱신
                req.getSession().setAttribute("loginUser", user);

                res.sendRedirect(req.getContextPath() + "/mypage");

            } else {
                throw new Exception("회원정보 수정 실패");
            }

        } catch (Exception e) {

            e.printStackTrace();

            if (ss != null) {
                ss.rollback();
            }

            // DB 수정 실패 시 새로 업로드한 이미지 삭제
            if (savedFile != null && savedFile.exists()) {
                savedFile.delete();
            }

            req.setAttribute("error", "회원정보 수정에 실패했습니다.");
            req.setAttribute("content", "/jsp/mypage/mypage_edit_profile.jsp");

            req.getRequestDispatcher("/index.jsp").forward(req, res);

        } finally {

            if (ss != null) {
                ss.close();
            }
        }

    }

    // 내가 쓴 게시글 조회
    public static List<BoardDTO> getMyBoards(String userId) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            return ss.selectList("users.getMyBoards", userId);

        } catch (Exception e) {
            e.printStackTrace();
            return null;

        } finally {
            if (ss != null) {
                ss.close();
            }
        }
    }

    // 내가 쓴 댓글 조회
    public static List<CommentsDTO> getMyComments(String userId) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            return ss.selectList("users.getMyComments", userId);

        } catch (Exception e) {
            e.printStackTrace();
            return null;

        } finally {
            if (ss != null) {
                ss.close();
            }
        }
    }

    public static List<BoardDTO> getMyLikes(String userId) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            return ss.selectList("users.getMyLikes", userId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (ss != null) {
                ss.close();
            }
        }

    }

    public static void paging(int pageNum, HttpServletRequest request) {

        List<BoardDTO> boards = (List<BoardDTO>) request.getAttribute("boards");

        List<CommentsDTO> comments = (List<CommentsDTO>) request.getAttribute("comments");
        request.setAttribute("currentPage", pageNum);

        int total = boards.size();
        int cnt = 8;

        int totalPage = (int) Math.ceil((double) total / cnt);

        if (totalPage == 0) {
            totalPage = 1;
        }

        if (pageNum > totalPage) {
            pageNum = totalPage;
        }

        if (pageNum < 1) {
            pageNum = 1;
        }

        int start = (pageNum - 1) * cnt;
        int end = Math.min(start + cnt, total);

        ArrayList<BoardDTO> items = new ArrayList<>();

        for (int i = start; i < end; i++) {
            items.add(boards.get(i));
        }

        request.setAttribute("currentPage", pageNum);
        request.setAttribute("totalPage", totalPage);
        request.setAttribute("boards", items);
    }

    public static void commentPaging(int pageNum, HttpServletRequest request) {


        List<CommentsDTO> comments = (List<CommentsDTO>) request.getAttribute("comments");
        request.setAttribute("currentPage", pageNum);

        int total = comments.size();
        int cnt = 8;

        int totalPage = (int) Math.ceil((double) total / cnt);

        if (totalPage == 0) {
            totalPage = 1;
        }

        if (pageNum > totalPage) {
            pageNum = totalPage;
        }

        if (pageNum < 1) {
            pageNum = 1;
        }

        int start = (pageNum - 1) * cnt;
        int end = Math.min(start + cnt, total);

        ArrayList<CommentsDTO> items = new ArrayList<>();

        for (int i = start; i < end; i++) {
            items.add(comments.get(i));
        }

        request.setAttribute("currentPage", pageNum);
        request.setAttribute("totalPage", totalPage);
        request.setAttribute("comments", items);
    }

    public static void schedulePaging(int pageNum, HttpServletRequest request) {


        List<TravelDTO> travels = (List<TravelDTO>) request.getAttribute("travels");
        request.setAttribute("currentPage", pageNum);

        int total = travels.size();
        int cnt = 8;

        int totalPage = (int) Math.ceil((double) total / cnt);

        if (totalPage == 0) {
            totalPage = 1;
        }

        if (pageNum > totalPage) {
            pageNum = totalPage;
        }

        if (pageNum < 1) {
            pageNum = 1;
        }

        int start = (pageNum - 1) * cnt;
        int end = Math.min(start + cnt, total);

        ArrayList<TravelDTO> items = new ArrayList<>();

        for (int i = start; i < end; i++) {
            items.add(travels.get(i));
        }

        request.setAttribute("currentPage", pageNum);
        request.setAttribute("totalPage", totalPage);
        request.setAttribute("travels", items);
    }

}
