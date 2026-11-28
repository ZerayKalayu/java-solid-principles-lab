package com.yarez.solid.GOOD.ISP.printer;

public class MultiFunctionPrinter implements Printer, DocumentScanner, FaxSender {
    @Override public void print(String doc) { System.out.println("MFP printing " + doc); }
    @Override public void scan(String doc) { System.out.println("MFP scanning " + doc); }
    @Override public void fax(String doc) { System.out.println("MFP faxing " + doc); }
}
