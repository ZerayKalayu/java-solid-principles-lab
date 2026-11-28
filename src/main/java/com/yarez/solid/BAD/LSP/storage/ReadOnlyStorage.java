package com.yarez.solid.BAD.LSP.storage;

import java.util.Map;

/**
 * VIOLATES LSP: strengthens the contract by refusing writes.
 * Pain: code written against Storage (e.g. a backup routine) crashes when given this subtype.
 */
public class ReadOnlyStorage extends Storage {
    public ReadOnlyStorage(Map<String, String> initial) {
        data.putAll(initial);
    }

    @Override
    public void write(String key, String value) {
        throw new UnsupportedOperationException("Storage is read-only");
    }
}
