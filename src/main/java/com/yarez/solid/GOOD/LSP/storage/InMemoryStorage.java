package com.yarez.solid.GOOD.LSP.storage;

import java.util.HashMap;
import java.util.Map;

public class InMemoryStorage implements WritableStorage {
    private final Map<String, String> data = new HashMap<>();

    @Override public String read(String key) { return data.get(key); }
    @Override public void write(String key, String value) { data.put(key, value); }
}
