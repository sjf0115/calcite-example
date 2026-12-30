package com.calcite.example.adapter.memory;

import org.apache.calcite.jdbc.CalciteConnection;
import org.apache.calcite.schema.SchemaPlus;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Properties;

/**
 * 功能：JDBC 直连
 * 作者：SmartSi
 * CSDN博客：https://smartsi.blog.csdn.net/
 * 公众号：大数据生态
 * 日期：2023/5/30 上午8:21
 */
public class MemoryJdbcExample {
    public static void main(String[] args) throws Exception {
        Class.forName("org.apache.calcite.jdbc.Driver");
        Properties info = new Properties();
        info.setProperty("lex", "MYSQL");
        Connection connection = DriverManager.getConnection("jdbc:calcite:", info);

        // 直接把内存表 Schema 挂到 root 下，表由 getTableMap 提供
        SchemaPlus root = connection.unwrap(CalciteConnection.class).getRootSchema();
        root.add("DEMO", new MemorySchema());
        connection.setSchema("DEMO");

        String sql = """
                SELECT p.CATEGORY, SUM(o.AMOUNT) AS TOTAL
                FROM ORDERS o
                JOIN PRODUCTS p
                ON o.PRODUCT_ID = p.ID
                GROUP BY p.CATEGORY ORDER BY TOTAL DESC
                """;
        Statement statement = connection.createStatement();
        ResultSet rs = statement.executeQuery(sql);
        while (rs.next()) {
            StringBuilder sb = new StringBuilder();
            int n = rs.getMetaData().getColumnCount();
            for (int i = 1; i <= n; i++) {
                String columnName = rs.getMetaData().getColumnLabel(i);
                Object columnValue = rs.getObject(i);
                sb.append(i > 1 ? ", " : "").append(columnName).append("=").append(columnValue);
            }
            System.out.println(sb);
        }
    }
}
