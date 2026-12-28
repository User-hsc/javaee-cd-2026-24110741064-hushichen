package com.hsc.cd.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * 数据库连接与资源关闭工具。
 * 所有 DAO 均通过本类获取连接，SQL 一律使用 PreparedStatement 占位符，避免拼接注入。
 */
public final class DBUtil {

    static {
        try {
            Class.forName(DBConfig.getDriver());
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("JDBC 驱动未找到", e);
        }
    }

    private DBUtil() {
    }

    /** 获取一个新连接。 */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DBConfig.getUrl(), DBConfig.getUsername(), DBConfig.getPassword());
    }

    /** 安静关闭资源，避免空指针与遗漏。 */
    public static void close(Connection conn, Statement stmt, ResultSet rs) {
        if (rs != null) {
            try { rs.close(); } catch (SQLException ignored) { }
        }
        if (stmt != null) {
            try { stmt.close(); } catch (SQLException ignored) { }
        }
        if (conn != null) {
            try { conn.close(); } catch (SQLException ignored) { }
        }
    }

    public static void close(Connection conn, Statement stmt) {
        close(conn, stmt, null);
    }
}
