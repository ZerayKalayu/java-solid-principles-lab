package com.yarez.solid.BAD.SRP.payroll;

/**
 * VIOLATES SRP: the Employee entity calculates pay, talks to the database and renders reports.
 * Pain: overtime policy, DB schema and payslip layout each force an edit to Employee.
 */
public class Employee {
    private final String name;
    private final double hourlyRate;
    private final double hoursWorked;

    public Employee(String name, double hourlyRate, double hoursWorked) {
        this.name = name;
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double calculatePay() {
        double regular = Math.min(hoursWorked, 160);
        double overtime = Math.max(0, hoursWorked - 160);
        return regular * hourlyRate + overtime * hourlyRate * 1.5;
    }

    public void saveToDb() {
        System.out.printf("[DB] Saved employee %s%n", name);
    }

    public void exportReport() {
        System.out.printf("[PAYSLIP] %s | hours=%.1f | pay=%.2f%n", name, hoursWorked, calculatePay());
    }
}
