public class Manager extends Employee {
    private String department;
    private double bonus;

    public Manager(String name, double baseSalary, String department, double bonus) {
        super(name, baseSalary);
        this.department = department;
        this.bonus = bonus;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public double calculatePay() {
        return baseSalary + bonus;
    }

    @Override
    public String getDetails() {
        return "Manager: " + name + " | Dept: " + department + " | Total Pay: $" + calculatePay();
    }
}