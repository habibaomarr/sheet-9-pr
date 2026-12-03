public class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double calculatePay() {
        return baseSalary;
    }

    public double calculatePay(double bonus) {
        return baseSalary + bonus;
    }

    public String getDetails() {
        return "Employee: " + name + " | Base Salary: $" + baseSalary;
    }
}