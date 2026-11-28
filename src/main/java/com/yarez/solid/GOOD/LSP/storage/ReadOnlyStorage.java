package com.yarez.solid.GOOD.LSP.storage;

import java.util.Map;

public class ReadOnlyStorage implements ReadableStorage {
    private final Map<String, String> data;

    public ReadOnlyStorage(Map<String, String> initial) {
        this.data = Map.copyOf(initial);
    }

    @Override public String read(String key) { return data.get(key); }
}
