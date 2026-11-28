package com.yarez.solid.GOOD.SRP.payroll;

public class Main {
    public static void main(String[] args) {
        Employee selam = new Employee("Selam", 20.0, 170.0);

        new EmployeeRepository().save(selam);
        double pay = new PayCalculator().calculate(selam);
        new PayslipReport().print(selam, pay);
    }
}
