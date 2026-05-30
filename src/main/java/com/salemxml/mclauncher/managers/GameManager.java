package com.salemxml.mclauncher.managers;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GameManager {
    private static final Logger logger = LoggerFactory.getLogger(GameManager.class);
    private String gameDir;
    private String javaPath;

    public GameManager() {
        this.gameDir = System.getProperty("user.home") + "/.mclauncher";
        this.javaPath = System.getProperty("java.home") + "/bin/java";
        initializeGameDirectory();
    }

    private void initializeGameDirectory() {
        try {
            Files.createDirectories(Paths.get(gameDir));
            Files.createDirectories(Paths.get(gameDir, "versions"));
            Files.createDirectories(Paths.get(gameDir, "mods"));
            Files.createDirectories(Paths.get(gameDir, "accounts"));
            logger.info("تم إنشاء مجلد اللعبة: " + gameDir);
        } catch (IOException e) {
            logger.error("خطأ في إنشاء مجلد اللعبة", e);
        }
    }

    public boolean launchGame(String version, String account, int ramMB) {
        try {
            ProcessBuilder pb = new ProcessBuilder(
                javaPath,
                "-Xmx" + ramMB + "M",
                "-Xms" + (ramMB / 2) + "M",
                "-jar",
                getVersionPath(version),
                "--username", account,
                "--gameDir", gameDir
            );

            pb.directory(new File(gameDir));
            Process process = pb.start();
            logger.info("تم تشغيل اللعبة: " + version);
            return true;
        } catch (IOException e) {
            logger.error("خطأ في تشغيل اللعبة", e);
            return false;
        }
    }

    public boolean downloadVersion(String version) {
        try {
            logger.info("جاري تحميل الإصدار: " + version);
            // Download implementation here
            return true;
        } catch (Exception e) {
            logger.error("خطأ في تحميل الإصدار", e);
            return false;
        }
    }

    public String getVersionPath(String version) {
        return gameDir + "/versions/" + version + ".jar";
    }

    public String getGameDir() {
        return gameDir;
    }

    public boolean isVersionDownloaded(String version) {
        return new File(getVersionPath(version)).exists();
    }
}
