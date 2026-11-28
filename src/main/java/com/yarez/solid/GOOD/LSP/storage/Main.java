package com.yarez.solid.GOOD.LSP.storage;

import java.util.Map;

public class Main {
    public static void main(String[] args) {
        InMemoryStorage readWrite = new InMemoryStorage();
        ReadOnlyStorage readOnly = new ReadOnlyStorage(Map.of("config", "v1"));

        saveMarker(readWrite);
        // saveMarker(readOnly);   // does not compile: ReadOnlyStorage is not WritableStorage

        System.out.println("marker=" + readWrite.read("backup-marker"));
        System.out.println("config=" + readOnly.read("config"));
    }

    private static void saveMarker(WritableStorage storage) {
        storage.write("backup-marker", "done");
        System.out.println("Wrote marker to " + storage.getClass().getSimpleName());
    }
}
