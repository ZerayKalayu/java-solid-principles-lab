package com.yarez.solid.GOOD.ISP.printer;

public class BasicPrinter implements Printer {
    @Override public void print(String doc) { System.out.println("Basic printer printing " + doc); }
}
