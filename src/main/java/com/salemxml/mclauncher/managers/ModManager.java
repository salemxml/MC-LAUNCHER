package com.salemxml.mclauncher.managers;

import java.io.File;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ModManager {
    private static final Logger logger = LoggerFactory.getLogger(ModManager.class);
    private String modsDir;
    private List<Mod> installedMods;

    public ModManager(String gameDir) {
        this.modsDir = gameDir + "/mods";
        this.installedMods = new ArrayList<>();
        loadInstalledMods();
    }

    public void installMod(String modPath) {
        try {
            File modFile = new File(modPath);
            File destination = new File(modsDir, modFile.getName());
            
            java.nio.file.Files.copy(
                modFile.toPath(),
                destination.toPath(),
                java.nio.file.StandardCopyOption.REPLACE_EXISTING
            );
            
            Mod mod = new Mod(modFile.getName(), modFile.length());
            installedMods.add(mod);
            logger.info("تم تثبيت الـ Mod: " + modFile.getName());
        } catch (Exception e) {
            logger.error("خطأ في تثبيت الـ Mod", e);
        }
    }

    public void removeMod(String modName) {
        try {
            File modFile = new File(modsDir, modName);
            if (modFile.delete()) {
                installedMods.removeIf(m -> m.name.equals(modName));
                logger.info("تم حذف الـ Mod: " + modName);
            }
        } catch (Exception e) {
            logger.error("خطأ في حذف الـ Mod", e);
        }
    }

    public List<Mod> getInstalledMods() {
        return new ArrayList<>(installedMods);
    }

    public void enableMod(String modName) {
        installedMods.stream()
            .filter(m -> m.name.equals(modName))
            .forEach(m -> m.enabled = true);
        logger.info("تم تفعيل الـ Mod: " + modName);
    }

    public void disableMod(String modName) {
        installedMods.stream()
            .filter(m -> m.name.equals(modName))
            .forEach(m -> m.enabled = false);
        logger.info("تم تعطيل الـ Mod: " + modName);
    }

    private void loadInstalledMods() {
        try {
            File modsDirFile = new File(modsDir);
            if (!modsDirFile.exists()) {
                modsDirFile.mkdirs();
            }
            
            File[] files = modsDirFile.listFiles((dir, name) -> name.endsWith(".jar"));
            if (files != null) {
                for (File file : files) {
                    installedMods.add(new Mod(file.getName(), file.length()));
                }
            }
            logger.info("تم تحميل " + installedMods.size() + " Mods");
        } catch (Exception e) {
            logger.error("خطأ في تحميل الـ Mods", e);
        }
    }

    public static class Mod {
        public String name;
        public long size;
        public boolean enabled;

        public Mod(String name, long size) {
            this.name = name;
            this.size = size;
            this.enabled = true;
        }
    }
}
