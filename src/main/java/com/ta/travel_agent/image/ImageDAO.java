package com.ta.travel_agent.image;

import org.apache.ibatis.session.SqlSession;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class ImageDAO {

    public static void save(
            SqlSession ss,
            String name,
            String contentType,
            InputStream input
    ) throws IOException {

        if (name == null || name.trim().isEmpty()) {
            throw new IOException("이미지 이름이 없습니다.");
        }
        if (!ImageStorage.isAllowedContentType(contentType)) {
            throw new IOException("지원하지 않는 이미지 형식입니다.");
        }

        ByteArrayOutputStream output =
                new ByteArrayOutputStream();

        byte[] buffer = new byte[8192];
        int length;
        int total = 0;

        while ((length = input.read(buffer)) != -1) {
            total += length;
            if (total > 30 * 1024 * 1024) {
                throw new IOException("이미지 파일이 너무 큽니다.");
            }
            output.write(buffer, 0, length);
        }

        Map<String, Object> params = new HashMap<>();

        params.put("name", name);
        params.put("type", contentType);
        params.put("data", output.toByteArray());

        ss.insert("users.insertImage", params);
    }

    public static ImageDTO getImage(SqlSession ss, String name) {
        return ss.selectOne("users.getImage", name);
    }
}
