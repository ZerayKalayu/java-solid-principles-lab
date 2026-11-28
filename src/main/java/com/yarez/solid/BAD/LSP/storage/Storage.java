package com.yarez.solid.BAD.LSP.storage;

import java.util.HashMap;
import java.util.Map;

public class Storage {
    protected final Map<String, String> data = new HashMap<>();

    public String read(String key) { return data.get(key); }
    public void write(String key, String value) { data.put(key, value); }
}
