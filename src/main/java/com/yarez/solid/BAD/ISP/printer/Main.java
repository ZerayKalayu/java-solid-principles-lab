package com.yarez.solid.BAD.ISP.printer;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        for (Machine m : List.of(new MultiFunctionPrinter(), new BasicPrinter())) {
            m.print("report.pdf");
            try {
                m.scan("contract.pdf");
            } catch (UnsupportedOperationException e) {
                System.out.println("CRASH: " + e.getMessage());
            }
        }
    }
}
