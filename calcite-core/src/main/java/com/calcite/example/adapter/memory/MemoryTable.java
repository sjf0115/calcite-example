package com.calcite.example.adapter.memory;

import org.apache.calcite.DataContext;
import org.apache.calcite.linq4j.AbstractEnumerable;
import org.apache.calcite.linq4j.Enumerable;
import org.apache.calcite.linq4j.Enumerator;
import org.apache.calcite.linq4j.Linq4j;
import org.apache.calcite.rel.type.RelDataType;
import org.apache.calcite.rel.type.RelDataTypeFactory;
import org.apache.calcite.schema.ScannableTable;
import org.apache.calcite.schema.impl.AbstractTable;
import org.apache.calcite.sql.type.SqlTypeName;

import java.util.List;

/**
 * 功能：内存表：行类型 + 静态数据，一次定义全系列复用
 * 作者：SmartSi
 * CSDN博客：https://smartsi.blog.csdn.net/
 * 公众号：大数据生态
 * 日期：2024/11/24 16:12
 */
public class MemoryTable  extends AbstractTable implements ScannableTable {
    private final String[] fieldNames;
    private final SqlTypeName[] fieldTypes;
    private final List<Object[]> rows;

    public MemoryTable(String[] fieldNames, SqlTypeName[] fieldTypes, List<Object[]> rows) {
        this.fieldNames = fieldNames;
        this.fieldTypes = fieldTypes;
        this.rows = rows;
    }

    @Override
    public RelDataType getRowType(RelDataTypeFactory typeFactory) {
        RelDataTypeFactory.Builder b = typeFactory.builder();
        for (int i = 0; i < fieldNames.length; i++) {
            b.add(fieldNames[i], fieldTypes[i]);
        }
        return b.build();
    }

    @Override
    public Enumerable<Object[]> scan(DataContext root) {
        return new AbstractEnumerable<Object[]>() {
            @Override public Enumerator<Object[]> enumerator() {
                return Linq4j.enumerator(rows);
            }
        };
    }
}
