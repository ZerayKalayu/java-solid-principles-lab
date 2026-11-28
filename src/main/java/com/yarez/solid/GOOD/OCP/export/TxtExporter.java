package com.yarez.solid.GOOD.OCP.export;

import java.util.List;

public class TxtExporter implements Exporter {
    @Override public String format() { return "TXT"; }
    @Override public String export(List<String> rows) { return String.join(" | ", rows); }
}
