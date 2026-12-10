package com.ta.travel_agent.board;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.InputStream;
import java.lang.reflect.Type;
import com.oreilly.servlet.multipart.*;
import com.ta.travel_agent.image.ImageDAO;
import com.ta.travel_agent.image.ImageStorage;
import com.ta.travel_agent.MyBatis;
import org.apache.ibatis.session.SqlSession;
import com.ta.travel_agent.user.UserDTO;
import com.ta.travel_agent.user.UserDAO;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.*;

public class BoardDAO {


    public static void select(HttpServletRequest request) {
        // mybatis _> DB ORM Framework -> 다 해주는거
        // 유지보수 -> 설정 (db 서버정보, sql) 외부파일에 (.xml)
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();
            List<RegionDTO> regions = ss.selectList("jmqqq.getRegion");
            List<CategoryDTO> categories = ss.selectList("jmqqq.getCategory");

            String place = request.getParameter("place");
            String category = request.getParameter("category");
            String keyword = request.getParameter("keyword");
            String sort = request.getParameter("sort");

            // 기본 정렬은 최신순
            if (sort == null || sort.isEmpty()) {
                sort = "date";
            }

            Map<String, String> params = new HashMap<>();
            params.put("place", place);
            params.put("category", category);
            params.put("keyword", keyword);
            params.put("sort", sort);
            List<BoardDTO> boards = ss.selectList("jmqqq.getBoard", params);

            request.setAttribute("regions",regions);
            request.setAttribute("categories",categories);
            request.setAttribute("boards",boards);
            request.setAttribute("sort", sort);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (ss != null) {
                ss.close();
            }
        }
    }

    public static int add(HttpServletRequest request) {

        SqlSession ss = null;

        try {
            ss = MyBatis.connect();
            request.setCharacterEncoding("UTF-8");

            // 로그인 확인
            UserDTO user = UserDAO.getUserInfo(request);

            if (user == null) {
                throw new Exception("로그인이 필요합니다.");
            }

            // 게시글 번호 미리 생성
            int b_no = ss.selectOne("jmqqq.getBoardNo");

            Map<String, String> params = new HashMap<>();

            // 업로드된 이미지 경로 목록
            List<String> imagePaths = new ArrayList<>();

            MultipartParser mr = new MultipartParser(
                    request,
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

                    if (!"b_file".equals(part.getName())) {
                        continue;
                    }

                    if (filePart.getFileName() == null) {
                        continue;
                    }

                    String contentType = ImageStorage.normalizeContentType(filePart.getContentType());

                    if (!ImageStorage.isAllowedContentType(contentType)) {
                        throw new Exception(
                                "이미지 파일만 업로드할 수 있습니다."
                        );
                    }

                    String originalName = ImageStorage.safeOriginalName(filePart.getFileName());
                    if (ImageStorage.extensionOf(originalName).isEmpty()) {
                        throw new Exception("지원하지 않는 이미지 형식입니다.");
                    }
                    String savedName = ImageStorage.createStoredName(originalName);

                    // Oracle DB에 이미지 BLOB 저장
                    try (InputStream input = filePart.getInputStream()) {

                        ImageDAO.save(
                                ss,
                                savedName,
                                contentType,
                                input
                        );
                    }

                    // 이미지 조회 URL 저장
                    imagePaths.add("/api/image?name=" + savedName);
                }
            }

            // 전송된 파라미터 확인
            System.out.println("===== 전송된 파라미터 확인 =====");

            for (String key : params.keySet()) {
                System.out.println(key + " = " + params.get(key));
            }

            String contentJson = params.get("contentData");

            System.out.println("===== contentData 확인 =====");
            System.out.println("contentJson = " + contentJson);

            // 게시글 기본 정보 설정
            params.put("b_no", String.valueOf(b_no));
            params.put("b_view", "0");
            params.put("b_status", "Y");
            params.put("b_u_id", user.getU_id());
            params.put("b_region_no", params.get("b_region"));
            params.put("b_cg_no", params.get("b_category"));

            if (contentJson == null || contentJson.trim().isEmpty()) {
                throw new Exception("본문 데이터가 없습니다.");
            }

            // JSON 파싱
            Gson gson = new Gson();

            Type listType = new TypeToken<
                    List<Map<String, Object>>
                    >() {}.getType();

            List<Map<String, Object>> contentList =
                    gson.fromJson(contentJson, listType);

            // 기존 BOARD 테이블의 B_CONTENT에 넣을 텍스트 추출
            StringBuilder bContent = new StringBuilder();

            for (Map<String, Object> content : contentList) {

                if ("TEXT".equals(content.get("type"))) {

                    String text = (String) content.get("content");

                    if (text != null) {
                        bContent.append(text).append("\n");
                    }
                }
            }

            params.put("b_content", bContent.toString());

            // 게시글 등록
            int result = ss.insert("jmqqq.addBoard", params);

            if (result != 1) {
                throw new Exception("게시글 등록 실패");
            }

            // 기존 IMAGE 테이블에도 이미지 URL 저장
            for (int i = 0; i < imagePaths.size(); i++) {

                BoardImgDTO img = new BoardImgDTO();

                img.setI_b_no(b_no);
                img.setI_url(imagePaths.get(i));
                img.setI_sequence(i + 1);

                ss.insert("jmqqq.addImage", img);
            }

            int sequence = 1;

            // 본문 TEXT / IMAGE 순서대로 저장
            for (Map<String, Object> content : contentList) {

                String type = (String) content.get("type");

                Map<String, Object> data = new HashMap<>();

                data.put("bc_b_no", b_no);
                data.put("bc_type", type);
                data.put("bc_sequence", sequence++);

                if ("TEXT".equals(type)) {

                    data.put("bc_content", content.get("content"));

                } else if ("IMAGE".equals(type)) {

                    int fileIndex = ((Number) content.get("fileIndex"))
                            .intValue();

                    if (fileIndex < 0 || fileIndex >= imagePaths.size()) {
                        throw new Exception("잘못된 이미지 번호입니다.");
                    }

                    data.put("bc_content", imagePaths.get(fileIndex));

                } else {
                    throw new Exception("잘못된 본문 유형입니다.");
                }

                ss.insert("jmqqq.addBoardContent", data);
            }

            // 게시글 및 이미지 일괄 커밋
            ss.commit();

            System.out.println("게시글 등록 성공");
            System.out.println("이미지 개수 : " + imagePaths.size());

            return b_no;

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

        return 0;
    }

    public static void detail(HttpServletRequest request) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            String b_no = request.getParameter("b_no");
            ss.commit();

            // 조회수 증가
            ss.update("jmqqq.increaseView", b_no);
            ss.commit();

            // 게시글 조회
            List<BoardDTO> boards = ss.selectList("jmqqq.detailBoard", b_no);
            request.setAttribute("boards",boards);

            // 좋아요 수 조회
            int likeCount = ss.selectOne("jmqqq.countLike", b_no);
            request.setAttribute("likeCount", likeCount);

            // 로그인 사용자 좋아요 여부 확인
            UserDTO user = UserDAO.getUserInfo(request);

            int isLiked = 0;

            if (user != null) {
                Map<String, String> data = new HashMap<>();
                data.put("b_no", b_no);
                data.put("u_id", user.getU_id());

                isLiked = ss.selectOne("jmqqq.checkLike", data);
            }

            request.setAttribute("isLiked", isLiked);

            // 지역 목록 조회
            List<RegionDTO> regions = ss.selectList("jmqqq.getRegion");
            request.setAttribute("regions", regions);

            // 카테고리 목록 조회
            List<CategoryDTO> categories = ss.selectList("jmqqq.getCategory");
            request.setAttribute("categories", categories);

            List<BoardImgDTO> images = ss.selectList("jmqqq.getImages", b_no);

            request.setAttribute("images",images);

            // 본문 텍스트 및 이미지 순서 조회
            List<Map<String, Object>> contents =
                    ss.selectList("jmqqq.getBoardContent", b_no);

            request.setAttribute("contents", contents);

            List<CommentsDTO> comments = ss.selectList("jmqqq.selectComment", b_no);

//             답글 조회
            for (CommentsDTO comment : comments) {

                List<CommentsDTO> replies = ss.selectList("jmqqq.replyComment", comment.getC_no());

                comment.setReplies(replies);
            }
            request.setAttribute("comments", comments);
        } catch (Exception e) {
            throw new RuntimeException(e);

        } finally {
            ss.close();
        }
    }

    public static void addComment(HttpServletRequest request, HttpServletResponse response) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            String c_content = request.getParameter("c_content");
            SimpleDateFormat c_created_date = new SimpleDateFormat("yyyy-MM-dd");
            SimpleDateFormat c_updated_date = new SimpleDateFormat("yyyy-MM-dd");
            String c_status = "N";
            String c_b_no = request.getParameter("c_b_no");
            String c_parent_comment = request.getParameter("c_parent_comment");
//            String c_u_id ="bo";
//            String c_u_id = request.getParameter("c_u_id");

            UserDTO user = UserDAO.getUserInfo(request);

            if (user == null) {
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }

            String c_u_id = user.getU_id();

            Map<String, String> params = new HashMap<>();
            params.put("c_content", c_content);
            params.put("c_created_date", c_created_date.format(new Date()));
            params.put("c_updated_date", c_updated_date.format(new Date()));
            params.put("c_status", c_status);
            params.put("c_b_no", c_b_no);
            params.put("c_parent_comment", c_parent_comment);
            params.put("c_u_id", c_u_id);

            //db comments b_no = c_b_no조회
            // List<comment>
            // req.setAtttr

            if (ss.insert("jmqqq.addComment", params) == 1) {
                System.out.println("add success");
                ss.commit();

                // 답글인 경우
                if (c_parent_comment != null && !c_parent_comment.trim().isEmpty()) {

                    response.setContentType("text/plain;charset=UTF-8");
                    response.getWriter().print(c_u_id);

                } else {
                    // 일반 댓글인 경우
                    List<CommentsDTO> comments = ss.selectList("jmqqq.selectComment", c_b_no);

                    ArrayList<String> comments_json = new ArrayList<>();
                    for (CommentsDTO comment : comments) {
                        comments_json.add(comment.toJson());
                    }

                    response.setContentType("application/json;charset=UTF-8");
                    response.getWriter().println(comments_json);
                }
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            ss.close();
        }
    }

    public static void deleteBoard(HttpServletRequest request) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            int b_no = Integer.parseInt(request.getParameter("b_no"));

            ss.update("jmqqq.deleteBoard", b_no);

            ss.commit();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (ss != null) {
                ss.close();
            }
        }
    }

    public static int deleteComment(HttpServletRequest request) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            int c_no = Integer.parseInt(request.getParameter("c_no"));

            // 로그인 사용자 확인
            UserDTO loginUser = (UserDTO) request.getSession().getAttribute("loginUser");
            String userId = loginUser.getU_id();

            // 댓글 번호와 작성자 ID를 함께 전달
            Map<String, Object> param = new HashMap<>();
            param.put("c_no", c_no);
            param.put("userId", userId);

            int result = ss.update("jmqqq.deleteComment", param);

            ss.commit();

            int b_no =  Integer.parseInt(request.getParameter("b_no"));
            List<CommentsDTO> comments = ss.selectList("jmqqq.selectComment", b_no);
            ArrayList<String> comments_json = new ArrayList<>();
            for(CommentsDTO comment : comments){
                comments_json.add(comment.toJson());
            }
            JsonObject obj = new JsonObject();
            JsonParser jsonParser = new JsonParser();
            obj.add("comments", jsonParser.parse(comments_json.toString()) );

            return result;

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (ss != null) {
                ss.close();
            }
        }
        return 0;
    }

    public static void paging(int pageNum, HttpServletRequest request) {

        List<BoardDTO> boards = (List<BoardDTO>) request.getAttribute("boards");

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

    public static int editBoard(HttpServletRequest request) {
        SqlSession ss = null;
        List<File> savedFiles = new ArrayList<>();

        try {
            request.setCharacterEncoding("UTF-8");

            // 파일 저장 경로
            String uploadPath = request.getServletContext()
                    .getRealPath("img/uploadImg");

            File saveDir = new File(uploadPath);

            if (!saveDir.exists()) {
                saveDir.mkdirs();
            }

            // multipart 데이터 읽기
            MultipartParser mr = new MultipartParser(
                    request, 30 * 1024 * 1024,
                    true, true, "utf-8"
            );

            Map<String, String> params = new HashMap<>();
            List<String> imagePaths = new ArrayList<>();

            Part part;

            while ((part = mr.readNextPart()) != null) {

                if (part.isParam()) {
                    ParamPart param = (ParamPart) part;
                    params.put(param.getName(), param.getStringValue());

                } else if (part.isFile()) {
                    FilePart filePart = (FilePart) part;

                    if ("b_file".equals(filePart.getName())) {

                        String originalName = ImageStorage.safeOriginalName(filePart.getFileName());

                        if (originalName.isEmpty()) {
                            continue;
                        }

                        String contentType = filePart.getContentType();

                        if (!ImageStorage.isAllowedContentType(contentType)
                                || ImageStorage.extensionOf(originalName).isEmpty()) {
                            throw new Exception("이미지 파일만 업로드할 수 있습니다.");
                        }

                        String fileName = ImageStorage.createStoredName(originalName);
                        File savedFile = new File(saveDir, fileName);
                        filePart.writeTo(savedFile);

                        savedFiles.add(savedFile);

                        imagePaths.add("/img/uploadImg/" + fileName);
                    }
                }
            }

            // 필수값 검사
            String bNo = params.get("b_no");
            String regionNo = params.get("b_region_no");
            String categoryNo = params.get("b_cg_no");
            String contentJson = params.get("contentData");

            if (bNo == null || bNo.trim().isEmpty()
                    || regionNo == null || regionNo.trim().isEmpty()
                    || categoryNo == null || categoryNo.trim().isEmpty()
                    || contentJson == null || contentJson.trim().isEmpty()) {
                throw new Exception("게시글 수정에 필요한 데이터가 없습니다.");
            }

            int b_no = Integer.parseInt(bNo);

            ss = MyBatis.connect();

            // 기존 본문 조회
            List<Map<String, Object>> oldContents =
                    ss.selectList("jmqqq.getBoardContent", b_no);

            // 기존 이미지 경로 수집
            Set<String> oldImagePaths = new HashSet<>();

            for (Map<String, Object> old : oldContents) {

                String type = String.valueOf(old.get("BC_TYPE"));

                if ("IMAGE".equals(type)) {
                    oldImagePaths.add(String.valueOf(old.get("BC_CONTENT")));
                }
            }

            // 수정된 본문 JSON 파싱
            Gson gson = new Gson();

            Type listType = new TypeToken<List<Map<String, Object>>>() {}.getType();

            List<Map<String, Object>> contentList =
                    gson.fromJson(contentJson, listType);

            if (contentList == null) {
                throw new Exception("본문 데이터가 올바르지 않습니다.");
            }

            // 게시글의 기존 b_content 생성
            StringBuilder bContent = new StringBuilder();

            for (Map<String, Object> content : contentList) {

                String type = (String) content.get("type");

                if ("TEXT".equals(type)) {
                    String text = (String) content.get("content");

                    if (text != null) {
                        bContent.append(text).append("\n");
                    }

                } else if (!"IMAGE".equals(type)) {
                    throw new Exception("잘못된 본문 형식입니다.");
                }
            }

            // 게시글 기본 정보 수정
            BoardDTO boards = new BoardDTO();

            boards.setB_no(b_no);
            boards.setB_title(params.get("b_title"));
            boards.setB_content(bContent.toString());
            boards.setB_region_no(Integer.parseInt(regionNo));
            boards.setB_cg_no(Integer.parseInt(categoryNo));

            int result = ss.update("jmqqq.editBoard", boards);

            if (result != 1) {
                throw new Exception("게시글 수정에 실패했습니다.");
            }

            // 기존 본문 및 이미지 DB 정보 삭제
            Map<String, Object> deleteParam = new HashMap<>();
            deleteParam.put("b_no", b_no);

            ss.delete("jmqqq.deleteBoardContent", deleteParam);
            ss.delete("jmqqq.deleteImages", deleteParam);

            // 수정된 본문과 이미지 다시 저장
            int sequence = 1;
            int imageSequence = 1;

            for (Map<String, Object> content : contentList) {

                String type = (String) content.get("type");
                String imagePath = null;

                Map<String, Object> data = new HashMap<>();

                data.put("bc_b_no", b_no);
                data.put("bc_type", type);
                data.put("bc_sequence", sequence++);

                if ("TEXT".equals(type)) {

                    data.put("bc_content", content.get("content"));

                } else if ("IMAGE".equals(type)) {

                    // 기존 이미지인 경우
                    if (content.get("content") != null) {

                        imagePath = (String) content.get("content");

                        // 해당 게시글에 원래 존재하던 이미지인지 검사
                        if (!oldImagePaths.contains(imagePath)) {
                            throw new Exception("잘못된 이미지 경로입니다.");
                        }

                    } else {
                        // 새 이미지인 경우
                        Object fileIndexObj = content.get("fileIndex");

                        if (!(fileIndexObj instanceof Number)) {
                            throw new Exception("이미지 파일 정보가 올바르지 않습니다.");
                        }

                        int fileIndex = ((Number) fileIndexObj).intValue();

                        if (fileIndex < 0 || fileIndex >= imagePaths.size()) {
                            throw new Exception("이미지 파일을 찾을 수 없습니다.");
                        }

                        imagePath = imagePaths.get(fileIndex);
                    }

                    data.put("bc_content", imagePath);

                    // IMAGE 테이블에도 이미지 정보 저장
                    BoardImgDTO img = new BoardImgDTO();

                    img.setI_b_no(b_no);
                    img.setI_url(imagePath);
                    img.setI_sequence(imageSequence++);

                    ss.insert("jmqqq.addImage", img);

                } else {
                    throw new Exception("잘못된 본문 형식입니다.");
                }

                ss.insert("jmqqq.addBoardContent", data);
            }

            ss.commit();

            return b_no;

        } catch (Exception e) {
            e.printStackTrace();

            if (ss != null) {
                ss.rollback();
            }

            // 새로 업로드한 파일만 삭제
            for (File file : savedFiles) {
                if (file.exists()) {
                    file.delete();
                }
            }

            return 0;

        } finally {
            if (ss != null) {
                ss.close();
            }
        }
    }

    public static void editComment(HttpServletRequest request, HttpServletResponse response) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            String c_no = request.getParameter("c_no");
            String c_content = request.getParameter("c_content");

            Map<String, String> params = new HashMap<>();
            params.put("c_no", c_no);
            params.put("c_content", c_content);

            if (ss.update("jmqqq.editComment", params) == 1) {
                ss.commit();
                response.setContentType("text/plain;charset=UTF-8");
                response.getWriter().print("success");
            } else {
                ss.rollback();
                response.getWriter().print("fail");
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            ss.close();
        }
    }

    public static void like(HttpServletRequest request, HttpServletResponse response) {
        SqlSession ss = null;

        try {
            ss = MyBatis.connect();

            String b_no = request.getParameter("b_no");

            UserDTO user = UserDAO.getUserInfo(request);

            if (user == null) {
                response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }

            // 임시 로그인 사용자
            String u_id = user.getU_id();

            Map<String, String> data = new HashMap<>();
            data.put("b_no", b_no);
            data.put("u_id", u_id);

            // 좋아요 여부 확인
            int check = ss.selectOne("jmqqq.checkLike", data);

            if (check == 0) {
                ss.insert("jmqqq.addLike", data);
            }
            else {
                ss.delete("jmqqq.deleteLike", data);
            }

            // 변경사항 저장
            ss.commit();

            // 변경 후 좋아요 수 조회
            int count = ss.selectOne("jmqqq.countLike", data);

            response.setContentType("text/plain; charset=UTF-8");
            response.getWriter().print(count);

        } catch (Exception e) {
            if (ss != null) {
                ss.rollback();
            }
            e.printStackTrace();

        } finally {
            if (ss != null) {
                ss.close();
            }
        }
    }

}


