package com.yarez.solid.GOOD.SRP.payroll;

/** Reason to change: payslip layout. */
public class PayslipReport {
    public void print(Employee e, double pay) {
        System.out.printf("[PAYSLIP] %s | hours=%.1f | pay=%.2f%n", e.name(), e.hoursWorked(), pay);
    }
}
