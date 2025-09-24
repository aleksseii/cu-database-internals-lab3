package ru.open.cu.student.catalog.manager;

import ru.open.cu.student.catalog.model.Schema;
import ru.open.cu.student.catalog.model.Table;
import ru.open.cu.student.catalog.model.Column;

import java.util.List;

public interface CatalogManager {
    Schema createSchema(String name);
    Table createTable(Schema schema, String name, List<Column> columns);
    Schema getSchema(String name);
    Table getTable(String schemaName, String tableName);
    Column getColumn(Table table, String columnName);
    Table getTableByPageId(int pageId);
    void save();
    void load();
}