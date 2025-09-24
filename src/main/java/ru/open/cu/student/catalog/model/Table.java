package ru.open.cu.student.catalog.model;

import java.util.*;

public class Table {
    private final String name;
    private final int oid;
    private final int schemaOid;
    private final int pageId;
    private final List<Column> columns = new ArrayList<>();

    public Table(String name, int oid, int schemaOid, int pageId) {
        this.name = name;
        this.oid = oid;
        this.schemaOid = schemaOid;
        this.pageId = pageId;
    }

    public String getName() { return name; }
    public int getOid() { return oid; }
    public int getSchemaOid() { return schemaOid; }
    public int getPageId() { return pageId; }
    public List<Column> getColumns() { return columns; }

    public void addColumn(Column column) {
        columns.add(column);
    }
}
