package com.yarez.solid.GOOD.OCP.export;

import java.util.List;
import java.util.stream.Collectors;

public class JsonExporter implements Exporter {
    @Override public String format() { return "JSON"; }
    @Override public String export(List<String> rows) {
        return rows.stream().map(r -> "\"" + r + "\"").collect(Collectors.joining(",", "[", "]"));
    }
}
