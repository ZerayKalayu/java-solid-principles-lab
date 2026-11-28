package com.yarez.solid.GOOD.OCP.export;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Closed for modification: new formats are new Exporter classes, registered at the composition root. */
public class ExportService {
    private final Map<String, Exporter> exporters = new HashMap<>();

    public ExportService(List<Exporter> exporterList) {
        for (Exporter e : exporterList) {
            exporters.put(e.format(), e);
        }
    }

    public String export(String format, List<String> rows) {
        Exporter exporter = exporters.get(format);
        if (exporter == null) {
            throw new IllegalArgumentException("Unsupported format: " + format);
        }
        return exporter.export(rows);
    }
}
