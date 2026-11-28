package com.yarez.solid.GOOD.SRP.payroll;

/** Pure data: no behaviour that depends on pay rules, storage or reporting. */
public record Employee(String name, double hourlyRate, double hoursWorked) {}
