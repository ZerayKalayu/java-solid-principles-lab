package com.yarez.solid.GOOD.OCP.export;

import java.util.List;

public interface Exporter {
    String format();
    String export(List<String> rows);
}
