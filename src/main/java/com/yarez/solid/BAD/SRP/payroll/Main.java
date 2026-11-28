package com.yarez.solid.BAD.SRP.payroll;

public class Main {
    public static void main(String[] args) {
        Employee selam = new Employee("Selam", 20.0, 170.0);
        selam.saveToDb();
        selam.exportReport();
    }
}
