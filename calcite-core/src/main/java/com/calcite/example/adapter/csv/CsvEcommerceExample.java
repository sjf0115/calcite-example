package com.calcite.example.adapter.csv;

import org.apache.calcite.util.Source;
import org.apache.calcite.util.Sources;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Properties;

/**
 * 功能：CSV Adapter 示例 - 复用系列1电商数据集
 * 作者：SmartSi
 * CSDN博客：https://smartsi.blog.csdn.net/
 * 公众号：大数据生态
 */
public class CsvEcommerceExample {
    public static void main(String[] args) throws Exception {
        Class.forName("org.apache.calcite.jdbc.Driver");
        Properties info = new Properties();
        info.setProperty("lex", "MYSQL");
        info.setProperty("model", getModelPath("ecommerce/model.json"));
        try (Connection connection = DriverManager.getConnection("jdbc:calcite:", info)) {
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

    // 获取模型文件路径
    private static String getModelPath(String model) {
        Source source = Sources.of(CsvEcommerceExample.class.getResource("/" + model));
        return source.file().getAbsolutePath();
    }
}
