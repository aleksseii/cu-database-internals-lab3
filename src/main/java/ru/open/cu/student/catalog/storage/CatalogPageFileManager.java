package ru.open.cu.student.catalog.storage;

public interface CatalogPageFileManager {

    void writePage(int pageId, byte[] data);

    byte[] readPage(int pageId);

}
