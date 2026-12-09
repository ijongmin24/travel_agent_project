package com.ta.travel_agent.schedule.add;

import com.ta.travel_agent.MyBatis;
import org.apache.ibatis.session.SqlSession;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@WebServlet("/schedule/add/image")
@MultipartConfig(
        maxFileSize = 20 * 1024 * 1024,
        maxRequestSize = 21 * 1024 * 1024
)
public class ScheduleAddImageC extends HttpServlet {

    private String uploadPath;

    @Override
    public void init() {

//        uploadPath = getServletContext()
//                .getRealPath("/upload/schedule");
        uploadPath = "\\\\192.168.1.145\\uploads\\upload\\schedule";

        File directory = new File(uploadPath);

        if (!directory.exists()) {
            directory.mkdirs();
        }
    }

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

            String contentType = part.getContentType();

            if (contentType == null ||
                    !contentType.startsWith("image/")) {
                response.sendError(400, "이미지 파일만 가능합니다.");
                return;
            }

            String originalName = Paths.get(
                    part.getSubmittedFileName()
            ).getFileName().toString();

            String extension = originalName.contains(".")
                    ? originalName.substring(
                    originalName.lastIndexOf(".")
            ).toLowerCase()
                    : "";

            // 허용 확장자 확인
            if (!Arrays.asList(".jpg", ".jpeg", ".png", ".gif", ".webp")
                    .contains(extension)) {
                response.sendError(400, "지원하지 않는 이미지 형식입니다.");
                return;
            }

            String savedName = UUID.randomUUID() + extension;

            File file = new File(uploadPath, savedName);

            part.write(file.getAbsolutePath());

            String imageUrl = request.getContextPath()
                    + "/upload/schedule/" + savedName;

            ss = MyBatis.connect();

            Map<String, Object> params = new HashMap<>();
            params.put("t_no", request.getParameter("t_no"));
            params.put("savedName", savedName);

            int row = ss.update("bo.updateTravelImage", params);

            if(row == 1){
                ss.commit();
            }

            response.getWriter().write(
                    "{\"name\":\"" + savedName +
                            "\",\"url\":\"" + imageUrl + "\"}"
            );


        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            ss.close();
        }
    }


    // 이미지 목록 조회
    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        String t_no = request.getParameter("t_no");

        response.setContentType("application/json;charset=UTF-8");

        try (SqlSession ss = MyBatis.connect()) {

            String name = ss.selectOne("bo.getTravelImage", t_no);

            StringBuilder json = new StringBuilder("{");

            json.append("\"t_no\":\"").append(t_no).append("\"");

            if (name != null && !name.isEmpty()) {

                String url = request.getContextPath()
                        + "/upload/schedule/" + name;

                json.append(",\"img\":{");
                json.append("\"name\":\"").append(name).append("\",");
                json.append("\"url\":\"").append(url).append("\"");
                json.append("}");
            }

            json.append("}");

            response.getWriter().write(json.toString());

        } catch (Exception e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
        }
    }
}