package com.yarez.solid.BAD.OCP.export;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        ReportExporter exporter = new ReportExporter();
        List<String> rows = List.of("Alice", "Bob", "Carol");
        for (String format : List.of("CSV", "JSON", "TXT")) {
            System.out.println("[" + format + "] " + exporter.export(format, rows));
        }
    }
}
