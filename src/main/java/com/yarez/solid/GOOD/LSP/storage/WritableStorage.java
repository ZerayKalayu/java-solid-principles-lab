package com.yarez.solid.GOOD.LSP.storage;

public interface WritableStorage extends ReadableStorage {
    void write(String key, String value);
}
