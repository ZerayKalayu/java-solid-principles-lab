package com.yarez.solid.BAD.LSP.storage;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Storage readWrite = new Storage();
        Storage readOnly = new ReadOnlyStorage(Map.of("config", "v1"));

        for (Storage s : List.of(readWrite, readOnly)) {
            try {
                s.write("backup-marker", "done");
                System.out.println("Wrote marker to " + s.getClass().getSimpleName());
            } catch (UnsupportedOperationException e) {
                System.out.println("CRASH in " + s.getClass().getSimpleName() + ": " + e.getMessage());
            }
        }
    }
}
