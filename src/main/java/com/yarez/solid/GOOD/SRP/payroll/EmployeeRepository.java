package com.yarez.solid.GOOD.SRP.payroll;

/** Reason to change: persistence. */
public class EmployeeRepository {
    public void save(Employee e) {
        System.out.printf("[DB] Saved employee %s%n", e.name());
    }
}
