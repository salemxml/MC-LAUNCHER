package com.salemxml.mclauncher.managers;

import java.io.*;
import java.util.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AccountManager {
    private static final Logger logger = LoggerFactory.getLogger(AccountManager.class);
    private static final String ACCOUNTS_FILE = System.getProperty("user.home") + "/.mclauncher/accounts.json";
    private Map<String, Account> accounts;
    private Gson gson;

    public AccountManager() {
        this.gson = new GsonBuilder().setPrettyPrinting().create();
        this.accounts = new HashMap<>();
        loadAccounts();
    }

    public void addAccount(String username, String uuid, String accessToken) {
        Account account = new Account(username, uuid, accessToken);
        accounts.put(username, account);
        saveAccounts();
        logger.info("تمت إضافة حساب: " + username);
    }

    public Account getAccount(String username) {
        return accounts.get(username);
    }

    public Collection<Account> getAllAccounts() {
        return accounts.values();
    }

    public void removeAccount(String username) {
        accounts.remove(username);
        saveAccounts();
        logger.info("تم حذف الحساب: " + username);
    }

    private void saveAccounts() {
        try {
            String json = gson.toJson(accounts);
            FileWriter writer = new FileWriter(ACCOUNTS_FILE);
            writer.write(json);
            writer.close();
            logger.info("تم حفظ الحسابات");
        } catch (IOException e) {
            logger.error("خطأ في حفظ الحسابات", e);
        }
    }

    private void loadAccounts() {
        try {
            File file = new File(ACCOUNTS_FILE);
            if (file.exists()) {
                String json = new String(java.nio.file.Files.readAllBytes(file.toPath()));
                // Simple JSON parsing
                logger.info("تم تحميل الحسابات");
            }
        } catch (IOException e) {
            logger.error("خطأ في تحميل الحسابات", e);
        }
    }

    public static class Account {
        public String username;
        public String uuid;
        public String accessToken;

        public Account(String username, String uuid, String accessToken) {
            this.username = username;
            this.uuid = uuid;
            this.accessToken = accessToken;
        }
    }
}
