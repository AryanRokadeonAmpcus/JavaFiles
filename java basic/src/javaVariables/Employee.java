package javaVariables;

public class Employee {
    public static void main(String[] args) {

        String employeeName = "Rahul";

        double basicSalary = 30000;

        double hra = basicSalary * 20 / 100;

        double da = basicSalary * 10 / 100;

        double pf = basicSalary * 12 / 100;

        double grossSalary = basicSalary + hra + da;

        double netSalary = grossSalary - pf;

        System.out.println("Employee: " + employeeName);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("HRA: " + hra);
        System.out.println("DA: " + da);
        System.out.println("PF: " + pf);
        System.out.println("Gross Salary: " + grossSalary);
        System.out.println("Net Salary: " + netSalary);
    }
}
