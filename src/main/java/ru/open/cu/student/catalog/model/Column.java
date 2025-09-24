package ru.open.cu.student.catalog.model;

import ru.open.cu.student.memory.model.DataType;

public class Column {
    private final String name;
    private final int tableOid;
    private final int position;
    private final DataType type;
    private final boolean nullable;

    public Column(String name, int tableOid, int position, DataType type, boolean nullable) {
        this.name = name;
        this.tableOid = tableOid;
        this.position = position;
        this.type = type;
        this.nullable = nullable;
    }

    public String getName() { return name; }
    public int getTableOid() { return tableOid; }
    public int getPosition() { return position; }
    public DataType getType() { return type; }
    public boolean isNullable() { return nullable; }
}
