package com.yarez.solid.BAD.ISP.printer;

public class BasicPrinter implements Machine {
    @Override public void print(String doc) { System.out.println("Basic printer printing " + doc); }
    @Override public void scan(String doc) { throw new UnsupportedOperationException("Basic printer cannot scan"); }
    @Override public void fax(String doc) { throw new UnsupportedOperationException("Basic printer cannot fax"); }
}
