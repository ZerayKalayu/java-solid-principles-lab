package com.yarez.solid.GOOD.ISP.printer;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        MultiFunctionPrinter mfp = new MultiFunctionPrinter();
        BasicPrinter basic = new BasicPrinter();

        for (Printer p : List.<Printer>of(mfp, basic)) {
            p.print("report.pdf");
        }

        DocumentScanner scanner = mfp;      // only devices that can scan are accepted
        scanner.scan("contract.pdf");
        // DocumentScanner s = basic;       // does not compile
    }
}
