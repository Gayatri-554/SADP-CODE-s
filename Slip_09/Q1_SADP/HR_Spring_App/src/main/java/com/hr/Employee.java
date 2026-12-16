package com.hr;

public class Employee {
    private int empId;
    private String name;
    private String designation;
    private double salary;
    private Department department;      // dependency injected by Spring

    public int getEmpId() { return empId; }
    public void setEmpId(int empId) { this.empId = empId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }

    @Override
    public String toString() {
        return String.format("%-4d %-10s %-18s %10.2f   %s",
                empId, name, designation, salary, department);
    }
}
