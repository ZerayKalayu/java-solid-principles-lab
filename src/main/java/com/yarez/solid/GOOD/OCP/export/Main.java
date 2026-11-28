package com.yarez.solid.GOOD.OCP.export;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        // To add XML: write XmlExporter implements Exporter, then add ONE line here.
        ExportService service = new ExportService(List.of(
                new CsvExporter(), new JsonExporter(), new TxtExporter()));

        List<String> rows = List.of("Alice", "Bob", "Carol");
        for (String format : List.of("CSV", "JSON", "TXT")) {
            System.out.println("[" + format + "] " + service.export(format, rows));
        }
    }
}
