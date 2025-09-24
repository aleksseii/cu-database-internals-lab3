package ru.open.cu.student.catalog.operation;

import java.util.List;

public interface OperationManager {

    void insert(String schemaName, String tableName, List<Object> values);

    List<Object> select(String schemaName, String tableName, List<String> columnNames);

}
