package com.hr;

import java.util.List;

public class HRService {
    private List<Employee> employees;   // list injected by Spring

    public List<Employee> getEmployees() { return employees; }
    public void setEmployees(List<Employee> employees) { this.employees = employees; }

    public void displayAll() {
        System.out.println(String.format("%-4s %-10s %-18s %10s   %s",
                "ID", "Name", "Designation", "Salary", "Department"));
        System.out.println("-----------------------------------------------------------------------");
        for (Employee e : employees) {
            System.out.println(e);
        }
    }

    public double totalSalary() {
        double total = 0;
        for (Employee e : employees) total += e.getSalary();
        return total;
    }

    public Employee findById(int id) {
        for (Employee e : employees) {
            if (e.getEmpId() == id) return e;
        }
        return null;
    }

    public void raiseSalary(int id, double percent) {
        Employee e = findById(id);
        if (e != null) {
            e.setSalary(e.getSalary() * (1 + percent / 100.0));
        }
    }
}
