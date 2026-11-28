package com.yarez.solid.GOOD.SRP.payroll;

/** Reason to change: pay and overtime rules. */
public class PayCalculator {
    public double calculate(Employee e) {
        double regular = Math.min(e.hoursWorked(), 160);
        double overtime = Math.max(0, e.hoursWorked() - 160);
        return regular * e.hourlyRate() + overtime * e.hourlyRate() * 1.5;
    }
}
