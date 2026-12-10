package com.ta.travel_agent.image;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

/** Common validation and naming rules for uploaded images. */
public final class ImageStorage {

    private static final Set<String> ALLOWED_TYPES = new HashSet<>(Arrays.asList(
            "image/jpeg",
            "image/png",
            "image/gif",
            "image/webp",
            "image/avif"
    ));

    private static final Set<String> ALLOWED_EXTENSIONS = new HashSet<>(Arrays.asList(
            ".jpg", ".jpeg", ".png", ".gif", ".webp", ".avif"
    ));

    private ImageStorage() {
    }

    public static boolean isAllowedContentType(String contentType) {
        if (contentType == null) {
            return false;
        }

        String normalized = contentType.split(";", 2)[0].trim().toLowerCase(Locale.ROOT);
        return ALLOWED_TYPES.contains(normalized);
    }

    public static String normalizeContentType(String contentType) {
        if (contentType == null) {
            return null;
        }

        String normalized = contentType.split(";", 2)[0].trim().toLowerCase(Locale.ROOT);
        if ("image/jpg".equals(normalized) || "image/pjpeg".equals(normalized)) {
            return "image/jpeg";
        }
        return normalized;
    }

    public static String safeOriginalName(String submittedName) {
        if (submittedName == null) {
            return "";
        }

        String name = submittedName.replace('\\', '/');
        int slash = name.lastIndexOf('/');
        name = slash >= 0 ? name.substring(slash + 1) : name;

        return name.replaceAll("[\\\\/:*?\"<>|\\p{Cntrl}]", "").trim();
    }

    public static String extensionOf(String fileName) {
        String name = safeOriginalName(fileName).toLowerCase(Locale.ROOT);
        int dot = name.lastIndexOf('.');
        if (dot < 0) {
            return "";
        }

        String extension = name.substring(dot);
        return ALLOWED_EXTENSIONS.contains(extension) ? extension : "";
    }

    public static String contentTypeForName(String fileName) {
        String extension = extensionOf(fileName);
        if (".jpg".equals(extension) || ".jpeg".equals(extension)) {
            return "image/jpeg";
        }
        if (".png".equals(extension)) {
            return "image/png";
        }
        if (".gif".equals(extension)) {
            return "image/gif";
        }
        if (".webp".equals(extension)) {
            return "image/webp";
        }
        if (".avif".equals(extension)) {
            return "image/avif";
        }
        return null;
    }

    public static String createStoredName(String originalName) {
        String extension = extensionOf(originalName);
        return UUID.randomUUID().toString().replace("-", "") + extension;
    }
}
