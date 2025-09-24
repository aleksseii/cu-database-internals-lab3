package ru.open.cu.student.catalog.model;

import java.util.*;

public class Schema {
    private final String name;
    private final int oid;
    private final Map<String, Table> tables = new HashMap<>();

    public Schema(String name, int oid) {
        this.name = name;
        this.oid = oid;
    }

    public String getName() { return name; }
    public int getOid() { return oid; }
    public Map<String, Table> getTables() { return tables; }
}