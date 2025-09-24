package ru.open.cu.student.catalog.storage;

import java.nio.file.Path;

public class CatalogPage {

    private final byte[] data;
    private final int pageSize = 4096;

    public CatalogPage() {
        this.data = new byte[pageSize];
    }

    public void addRecord(byte[] record) {
        // реализация добавления записи
    }

    public byte[] getRecord(int index) {
        // реализация получения записи
        return new byte[0];
    }

    public int getRecordCount() {
        // реализация подсчёта записей
        return 0;
    }

    public byte[] getData() {
        return data;
    }

}
