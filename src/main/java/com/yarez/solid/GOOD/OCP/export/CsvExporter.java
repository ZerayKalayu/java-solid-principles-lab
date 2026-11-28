package com.yarez.solid.GOOD.OCP.export;

import java.util.List;

public class CsvExporter implements Exporter {
    @Override public String format() { return "CSV"; }
    @Override public String export(List<String> rows) { return String.join(",", rows); }
}
