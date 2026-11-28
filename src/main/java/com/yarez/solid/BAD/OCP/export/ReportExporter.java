package com.yarez.solid.BAD.OCP.export;

import java.util.List;
import java.util.stream.Collectors;

/**
 * VIOLATES OCP: supporting XML or PDF means adding another case to this switch.
 * Pain: the class grows forever and every format change risks the others.
 */
public class ReportExporter {

    public String export(String format, List<String> rows) {
        return switch (format) {
            case "CSV" -> String.join(",", rows);
            case "JSON" -> rows.stream().map(r -> "\"" + r + "\"").collect(Collectors.joining(",", "[", "]"));
            case "TXT" -> String.join(" | ", rows);
            default -> throw new IllegalArgumentException("Unsupported format: " + format);
        };
    }
}
