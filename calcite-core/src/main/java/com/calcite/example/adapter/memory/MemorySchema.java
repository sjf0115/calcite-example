package com.calcite.example.adapter.memory;

import com.google.common.collect.ImmutableMap;
import org.apache.calcite.schema.Table;
import org.apache.calcite.schema.impl.AbstractSchema;
import org.apache.calcite.sql.type.SqlTypeName;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Map;

/**
 * 功能：数据库 Schema
 * 作者：SmartSi
 * CSDN博客：https://smartsi.blog.csdn.net/
 * 公众号：大数据生态
 * 日期：2024/11/24 16:10
 */
public class MemorySchema extends AbstractSchema {

    @Override
    protected Map<String, Table> getTableMap() {
        // 1. USERS 表
        MemoryTable usersTable = new MemoryTable(
                new String[]{"ID", "NAME", "REGION", "TENANT_ID"},
                new SqlTypeName[]{
                        SqlTypeName.INTEGER, SqlTypeName.VARCHAR,
                        SqlTypeName.VARCHAR, SqlTypeName.INTEGER
                },
                Arrays.asList(
                        new Object[]{1, "张三", "华东", 100},
                        new Object[]{2, "李四", "华北", 100},
                        new Object[]{3, "王五", "华南", 200})
        );

        // 2. PRODUCTS 表
        MemoryTable productsTable = new MemoryTable(
                new String[]{"ID", "TITLE", "CATEGORY", "PRICE"},
                new SqlTypeName[]{
                        SqlTypeName.INTEGER, SqlTypeName.VARCHAR,
                        SqlTypeName.VARCHAR, SqlTypeName.DECIMAL
                },
                Arrays.asList(
                        new Object[]{10, "机械键盘", "外设", new BigDecimal("399.00")},
                        new Object[]{11, "显示器", "外设", new BigDecimal("1299.00")},
                        new Object[]{12, "咖啡豆", "食品", new BigDecimal("89.00")})
        );

        // 3. ORDERS 表
        MemoryTable ordersTable = new MemoryTable(
                new String[]{"ID", "USER_ID", "PRODUCT_ID", "AMOUNT", "ORDER_DATE", "TENANT_ID"},
                new SqlTypeName[]{
                        SqlTypeName.INTEGER, SqlTypeName.INTEGER, SqlTypeName.INTEGER,
                        SqlTypeName.DECIMAL, SqlTypeName.DATE, SqlTypeName.INTEGER
                },
                Arrays.asList(
                        new Object[]{1000, 1, 10, new BigDecimal("399.00"),
                                (int) LocalDate.of(2026, 12, 1).toEpochDay(), 100},
                        new Object[]{1001, 1, 12, new BigDecimal("178.00"),
                                (int) LocalDate.of(2026, 12, 2).toEpochDay(), 100},
                        new Object[]{1002, 2, 11, new BigDecimal("1299.00"),
                                (int) LocalDate.of(2026, 12, 3).toEpochDay(), 100},
                        new Object[]{1003, 3, 10, new BigDecimal("798.00"),
                                (int) LocalDate.of(2026, 12, 4).toEpochDay(), 200})
        );

        return ImmutableMap.of(
                "USERS", usersTable,
                "PRODUCTS", productsTable,
                "ORDERS", ordersTable
        );
    }
}
