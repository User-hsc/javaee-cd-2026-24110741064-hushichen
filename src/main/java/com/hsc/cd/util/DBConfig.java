package com.hsc.cd.util;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * 数据库连接参数加载：读取 classpath 下的 db.properties。
 * 该文件为本机本地配置，已被 .gitignore 排除，不入库。
 */
public final class DBConfig {

    private static final Properties PROPS = new Properties();

    static {
        try (InputStream in = DBConfig.class.getClassLoader().getResourceAsStream("db.properties")) {
            if (in == null) {
                throw new IllegalStateException("未找到 db.properties，请在 src/main/resources 下按本机环境创建");
            }
            PROPS.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("加载 db.properties 失败", e);
        }
    }

    private DBConfig() {
    }

    public static String getDriver() {
        return PROPS.getProperty("jdbc.driver");
    }

    public static String getUrl() {
        return PROPS.getProperty("jdbc.url");
    }

    public static String getUsername() {
        return PROPS.getProperty("jdbc.username");
    }

    public static String getPassword() {
        return PROPS.getProperty("jdbc.password");
    }
}
