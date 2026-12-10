package com.ta.travel_agent.schedule.add;

import com.google.gson.Gson;
import com.ta.travel_agent.image.ImageDAO;
import com.ta.travel_agent.image.ImageStorage;
import com.ta.travel_agent.MyBatis;
import org.apache.ibatis.session.SqlSession;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Collections;

// ImageDAO는 실제 패키지 경로에 맞게 import

@WebServlet("/schedule/add/image")
@MultipartConfig(
        maxFileSize = 5 * 1024 * 1024,
        maxRequestSize = 6 * 1024 * 1024
)
public class ScheduleAddImageC extends HttpServlet {

    // 이미지 업로드
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException, ServletException {

        request.setCharacterEncoding("UTF-8");
        response.setContentType("application/json;charset=UTF-8");

        SqlSession ss = null;

        try {

            Part part = request.getPart("b_file");

            if (part == null || part.getSize() == 0) {
                response.sendError(400, "파일이 없습니다.");
                return;
            }

            String t_no = request.getParameter("t_no");

            if (t_no == null || t_no.trim().isEmpty()) {
                response.sendError(400, "여행 번호가 없습니다.");
                return;
            }

            String contentType = ImageStorage.normalizeContentType(part.getContentType());

            if (!ImageStorage.isAllowedContentType(contentType)) {
                response.sendError(400, "이미지 파일만 가능합니다.");
                return;
            }

            // 기존 파일명 추출 (Windows, Mac 경로 대응)
            String originalName = ImageStorage.safeOriginalName(part.getSubmittedFileName());
            String extension = ImageStorage.extensionOf(originalName);

            // 허용 확장자 확인
            if (extension.isEmpty()) {
                response.sendError(
                        400, "지원하지 않는 이미지 형식입니다."
                );
                return;
            }

            ss = MyBatis.connect();

            String savedName = ImageStorage.createStoredName(originalName);

            // Oracle BLOB에 이미지 저장
            try (InputStream input = part.getInputStream()) {

                ImageDAO.save(
                        ss,
                        savedName,
                        contentType,
                        input
                );
            }

            // 이미지 조회 URL
            String imageUrl = request.getContextPath()
                    + "/api/image?name="
                    + URLEncoder.encode(savedName, "UTF-8");

            // 기존 여행 테이블에 이미지 이름 저장
            Map<String, Object> params = new HashMap<>();

            params.put("t_no", t_no);
            params.put("savedName", savedName);

            int row = ss.update("bo.updateTravelImage", params);

            if (row != 1) {
                throw new Exception("여행 이미지 등록 실패");
            }

            // 이미지 저장 및 여행 정보 수정 일괄 커밋
            ss.commit();

            // 응답 JSON
            Map<String, Object> result = new HashMap<>();

            result.put("name", savedName);
            result.put("url", imageUrl);

            response.getWriter().write(new Gson().toJson(result));

        } catch (Exception e) {

            e.printStackTrace();

            if (ss != null) {
                ss.rollback();
            }

            if (!response.isCommitted()) {
                response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                response.getWriter().write(new Gson().toJson(
                        Collections.singletonMap("error", "이미지 업로드에 실패했습니다.")));
            }

        } finally {

            if (ss != null) {
                ss.close();
            }
        }
    }


    // 이미지 조회
    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        String t_no = request.getParameter("t_no");

        response.setContentType("application/json;charset=UTF-8");

        try (SqlSession ss = MyBatis.connect()) {

            String name = ss.selectOne(
                    "bo.getTravelImage",
                    t_no
            );

            Map<String, Object> result = new HashMap<>();

            result.put("t_no", t_no);

            if (name != null && !name.isEmpty()) {

                String url = request.getContextPath()
                        + "/api/image?name="
                        + URLEncoder.encode(name, "UTF-8");

                Map<String, Object> img = new HashMap<>();

                img.put("name", name);
                img.put("url", url);

                result.put("img", img);
            }

            response.getWriter().write(
                    new Gson().toJson(result)
            );

        } catch (Exception e) {

            e.printStackTrace();

            response.setStatus(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR
            );
        }
    }
}
