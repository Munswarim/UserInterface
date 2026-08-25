package utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;

import org.slf4j.LoggerFactory;

import config.Config;

public final class FileUtils {

    private static final String TINY_PNG_BASE64 =
        "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAwMCAO+/p9sAAAAASUVORK5CYII=";

    private FileUtils() {
    }

    public static Path projectPath(String relativePath) {
        return Path.of(System.getProperty("user.dir")).resolve(relativePath).normalize();
    }

    public static Path ensureDefaultAvatarExists() {
        Path avatarPath = projectPath(Config.avatarImagePath());
        if (Files.exists(avatarPath)) {
            return avatarPath;
        }

        try {
            LoggerFactory.getLogger(FileUtils.class).warn("Avatar image unexpectedly not found. Creating new image.");
            Path directory = avatarPath.getParent();
            if (directory != null) {
                Files.createDirectories(directory);
                Files.write(avatarPath, Base64.getDecoder().decode(TINY_PNG_BASE64));
            }
        } catch (IOException e) {
            throw new IllegalStateException("Unable to create avatar image at " + avatarPath, e);
        }

        return avatarPath;
    }
}
