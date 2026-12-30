package com.calcite.example.adapter.memory;

import org.apache.calcite.jdbc.CalciteConnection;
import org.apache.calcite.schema.SchemaPlus;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Properties;

/**
 * 功能：内存表示例
 * 作者：SmartSi
 * CSDN博客：https://smartsi.blog.csdn.net/
 * 公众号：大数据生态
 * 日期：2023/5/30 上午8:21
 */
public class MemoryExample {
    public static void main(String[] args) throws Exception {
        // 1. 加载 Calcite JDBC 驱动
        Class.forName("org.apache.calcite.jdbc.Driver");
        Properties info = new Properties();
        info.setProperty("lex", "MYSQL"); // 用 MySQL 词法风格，大小写更宽松
        Connection connection = DriverManager.getConnection("jdbc:calcite:", info);

        // 2. 拿到 root schema，把内存表 Schema 挂成 DEMO 子 schema（表由 getTableMap 提供）
        // 根 Schema：root
        SchemaPlus root = connection.unwrap(CalciteConnection.class).getRootSchema();
        // 加载子 Schema：DEMO
        root.add("DEMO", new MemorySchema());
        // 类似 Use DEMO
        connection.setSchema("DEMO");

        // 3. 执行一条 JOIN + 聚合 + 排序的 SQL
        String sql = """
                SELECT p.CATEGORY, SUM(o.AMOUNT) AS TOTAL
                FROM ORDERS o
                JOIN PRODUCTS p
                ON o.PRODUCT_ID = p.ID
                GROUP BY p.CATEGORY ORDER BY TOTAL DESC
                """;
        Statement statement = connection.createStatement();
        ResultSet rs = statement.executeQuery(sql);

        // 4. 遍历打印结果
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
