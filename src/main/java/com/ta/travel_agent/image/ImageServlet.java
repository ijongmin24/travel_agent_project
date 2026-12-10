package com.ta.travel_agent.image;

import com.ta.travel_agent.MyBatis;
import org.apache.ibatis.session.SqlSession;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLDecoder;
import java.text.Normalizer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.Set;

@WebServlet({
        "/img/uploadImg/*",
        "/uploads/img/uploadImg/*",
        "/upload/schedule/*",
        "/uploads/upload/schedule/*",
        "/api/image",
        "/uploads/api/image"
})
public class ImageServlet extends HttpServlet {

    private static final String LEGACY_SCHEDULE_DIR =
            "\\\\192.168.1.145\\uploads\\upload\\schedule";

    private static final Set<String> IMAGE_TYPES = new HashSet<>();

    static {
        IMAGE_TYPES.add("image/jpeg");
        IMAGE_TYPES.add("image/png");
        IMAGE_TYPES.add("image/gif");
        IMAGE_TYPES.add("image/webp");
        IMAGE_TYPES.add("image/avif");
    }

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws IOException {

        String requestPath = request.getRequestURI();
        String contextPath = request.getContextPath();
        if (contextPath != null && !contextPath.isEmpty()
                && requestPath.startsWith(contextPath)) {
            requestPath = requestPath.substring(contextPath.length());
        }

        if (requestPath.startsWith("/img/uploadImg/")
                || requestPath.startsWith("/uploads/img/uploadImg/")) {
            serveUploadedFile(request, response, requestPath);
            return;
        }

        if (requestPath.startsWith("/upload/schedule/")
                || requestPath.startsWith("/uploads/upload/schedule/")) {
            serveScheduleImage(request, response, requestPath);
            return;
        }

        String name;

        if (requestPath.endsWith("/api/image")) {
            name = request.getParameter("name");
        } else {
            String path = request.getPathInfo();

            name = path == null ? null : path.substring(1);
        }

        // 파일명 확인
        if (name == null || name.trim().isEmpty()) {
            response.sendError(400, "파일명이 없습니다.");
            return;
        }

        name = ImageStorage.safeOriginalName(decodeName(name));
        if (name.isEmpty() || name.contains("..")) {
            response.sendError(400, "잘못된 파일명입니다.");
            return;
        }

        try (SqlSession ss = MyBatis.connect()) {

            // DB에서 이미지 조회
            ImageDTO image = findStoredImage(ss, name);

            if (image == null || image.getData() == null) {
                response.sendError(404, "이미지가 없습니다.");
                return;
            }

            String contentType = ImageStorage.normalizeContentType(image.getContentType());
            if (!IMAGE_TYPES.contains(contentType)) {
                contentType = ImageStorage.contentTypeForName(name);
            }

            // 허용된 이미지 MIME 타입만 응답
            if (contentType == null || !IMAGE_TYPES.contains(contentType)) {

                response.sendError(415);
                return;
            }

            // 응답 헤더 설정
            response.setContentType(contentType);
            response.setContentLength(image.getData().length);
            response.setHeader("X-Content-Type-Options", "nosniff");
            response.setHeader("Cache-Control", "public, max-age=86400");

            // 이미지 바이너리 데이터 응답
            response.getOutputStream().write(image.getData());

        } catch (RuntimeException e) {

            e.printStackTrace();

            if (!response.isCommitted()) {
                response.sendError(500, "이미지 조회 실패");
            }
        }
    }

    private void serveScheduleImage(
            HttpServletRequest request,
            HttpServletResponse response,
            String requestPath
    ) throws IOException {
        String pathInfo = request.getPathInfo();
        String prefix = requestPath.startsWith("/uploads/")
                ? "/uploads/upload/schedule/"
                : "/upload/schedule/";
        String name = pathInfo != null && pathInfo.length() > 1
                ? pathInfo.substring(1)
                : requestPath.substring(prefix.length());

        name = ImageStorage.safeOriginalName(decodeName(name));
        if (name.isEmpty() || name.contains("..")) {
            response.sendError(400, "잘못된 파일명입니다.");
            return;
        }

        // 신규 업로드는 IMAGE_FILE BLOB에서 먼저 조회한다.
        try (SqlSession ss = MyBatis.connect()) {
            ImageDTO image = findStoredImage(ss, name);
            if (image != null && image.getData() != null) {
                String contentType = ImageStorage.normalizeContentType(image.getContentType());
                if (!IMAGE_TYPES.contains(contentType)) {
                    contentType = ImageStorage.contentTypeForName(name);
                }
                if (IMAGE_TYPES.contains(contentType)) {
                    writeImage(response, image.getData(), contentType);
                    return;
                }
            }
        } catch (RuntimeException ignored) {
            // 레거시 파일 저장소 fallback을 계속 시도한다.
        }

        Path file = findScheduleFile(request, name);
        InputStream input = null;
        long length = -1;

        if (file != null) {
            input = Files.newInputStream(file);
            length = Files.size(file);
        } else {
            String[] resourcePaths = {
                    (requestPath.startsWith("/uploads/") ? "/uploads" : "")
                            + "/upload/schedule/" + name,
                    "/upload/schedule/" + name,
                    "/uploads/upload/schedule/" + name
            };
            for (String resourcePath : resourcePaths) {
                input = request.getServletContext().getResourceAsStream(resourcePath);
                if (input != null) {
                    break;
                }
            }
        }

        if (input == null) {
            response.sendError(404, "이미지가 없습니다.");
            return;
        }

        String contentType = ImageStorage.contentTypeForName(name);
        if (contentType == null) {
            if (file != null) {
                contentType = ImageStorage.normalizeContentType(Files.probeContentType(file));
            }
        }
        if (!IMAGE_TYPES.contains(contentType)) {
            input.close();
            response.sendError(415, "지원하지 않는 이미지 형식입니다.");
            return;
        }

        response.setContentType(contentType);
        if (length >= 0) {
            response.setContentLengthLong(length);
        }
        response.setHeader("X-Content-Type-Options", "nosniff");
        response.setHeader("Cache-Control", "public, max-age=86400");
        try (InputStream stream = input) {
            copy(stream, response);
        }
    }

    private Path findScheduleFile(HttpServletRequest request, String name) {
        String[] roots = {
                request.getServletContext().getRealPath("/upload/schedule"),
                request.getServletContext().getRealPath("/uploads/upload/schedule"),
                LEGACY_SCHEDULE_DIR
        };

        for (String rootValue : roots) {
            if (rootValue == null || rootValue.trim().isEmpty()) {
                continue;
            }
            Path root = Paths.get(rootValue).toAbsolutePath().normalize();
            String[] names = {name, normalizeUnicode(name), denormalizeUnicode(name)};
            for (String candidate : names) {
                Path file = root.resolve(candidate).normalize();
                if (file.startsWith(root) && Files.isRegularFile(file)) {
                    return file;
                }
            }
        }
        return null;
    }

    private void writeImage(
            HttpServletResponse response,
            byte[] data,
            String contentType
    ) throws IOException {
        response.setContentType(contentType);
        response.setContentLength(data.length);
        response.setHeader("X-Content-Type-Options", "nosniff");
        response.setHeader("Cache-Control", "public, max-age=86400");
        response.getOutputStream().write(data);
    }

    private void copy(InputStream input, HttpServletResponse response) throws IOException {
        byte[] buffer = new byte[8192];
        int read;
        while ((read = input.read(buffer)) != -1) {
            response.getOutputStream().write(buffer, 0, read);
        }
    }

    private ImageDTO findStoredImage(SqlSession ss, String name) {
        String[] names = {name, normalizeUnicode(name), denormalizeUnicode(name)};
        ImageDTO image = null;
        for (String candidate : names) {
            if (image == null) {
                image = ImageDAO.getImage(ss, candidate);
            }
        }
        return image;
    }

    private String normalizeUnicode(String name) {
        return Normalizer.normalize(name, Normalizer.Form.NFC);
    }

    private String denormalizeUnicode(String name) {
        return Normalizer.normalize(name, Normalizer.Form.NFD);
    }

    private String decodeName(String name) throws IOException {
        try {
            return URLDecoder.decode(name, "UTF-8");
        } catch (IllegalArgumentException e) {
            throw new IOException("잘못된 이미지 경로입니다.", e);
        }
    }

    private void serveUploadedFile(
            HttpServletRequest request,
            HttpServletResponse response,
            String requestPath
    ) throws IOException {
        String prefix = requestPath.startsWith("/uploads/")
                ? "/uploads/img/uploadImg/"
                : "/img/uploadImg/";
        String pathInfo = request.getPathInfo();
        String name = pathInfo != null && pathInfo.length() > 1
                ? pathInfo.substring(1)
                : requestPath.substring(prefix.length());

        name = decodeName(name);
        if (name.isEmpty() || name.contains("..") || name.contains("/") || name.contains("\\")) {
            response.sendError(400, "잘못된 파일명입니다.");
            return;
        }

        String realPath = request.getServletContext().getRealPath("/img/uploadImg");
        Path file = null;
        if (realPath != null) {
            Path root = Paths.get(realPath).toAbsolutePath().normalize();
            file = root.resolve(name).normalize();
            if (!file.startsWith(root) || !Files.isRegularFile(file)) {
                file = null;
            }
        }

        InputStream resourceStream = file != null
                ? Files.newInputStream(file)
                : request.getServletContext().getResourceAsStream(
                (requestPath.startsWith("/uploads/") ? "/uploads" : "")
                        + "/img/uploadImg/" + name);
        if (resourceStream == null && file == null) {
            resourceStream = request.getServletContext()
                    .getResourceAsStream("/img/uploadImg/" + name);
        }
        if (resourceStream == null && file == null) {
            String normalized = normalizeUnicode(name);
            if (!normalized.equals(name)) {
                resourceStream = request.getServletContext().getResourceAsStream(
                        (requestPath.startsWith("/uploads/") ? "/uploads" : "")
                                + "/img/uploadImg/" + normalized);
                if (resourceStream == null) {
                    resourceStream = request.getServletContext()
                            .getResourceAsStream("/img/uploadImg/" + normalized);
                }
            }
        }

        // 예전 게시글 등록은 원본 파일명을 IMAGE_FILE BLOB에도 저장했다.
        if (resourceStream == null && file == null) {
            try (SqlSession ss = MyBatis.connect()) {
                ImageDTO image = findStoredImage(ss, name);
                if (image != null && image.getData() != null) {
                    String contentType = ImageStorage.normalizeContentType(image.getContentType());
                    if (!IMAGE_TYPES.contains(contentType)) {
                        contentType = ImageStorage.contentTypeForName(name);
                    }
                    if (IMAGE_TYPES.contains(contentType)) {
                        writeImage(response, image.getData(), contentType);
                        return;
                    }
                }
            } catch (RuntimeException ignored) {
                // 아래에서 404로 처리한다.
            }
        }

        if (resourceStream == null) {
            response.sendError(404, "이미지가 없습니다.");
            return;
        }

        String contentType = ImageStorage.normalizeContentType(
                file != null ? Files.probeContentType(file)
                        : request.getServletContext().getMimeType(name));
        if (!IMAGE_TYPES.contains(contentType)) {
            contentType = ImageStorage.contentTypeForName(name);
        }
        if (!IMAGE_TYPES.contains(contentType)) {
            resourceStream.close();
            response.sendError(415, "지원하지 않는 이미지 형식입니다.");
            return;
        }

        response.setContentType(contentType);
        if (file != null) {
            response.setContentLengthLong(Files.size(file));
        }
        response.setHeader("X-Content-Type-Options", "nosniff");
        response.setHeader("Cache-Control", "public, max-age=86400");

        try (InputStream input = resourceStream) {
            byte[] buffer = new byte[8192];
            int read;
            while ((read = input.read(buffer)) != -1) {
                response.getOutputStream().write(buffer, 0, read);
            }
        }
    }
}
