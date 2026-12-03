public class Developer extends Employee {
    private String programmingLanguage;

    public Developer(String name, double baseSalary, String programmingLanguage) {
        super(name, baseSalary);
        this.programmingLanguage = programmingLanguage;
    }

    public String getProgrammingLanguage() {
        return programmingLanguage;
    }

    @Override
    public double calculatePay() {
        return baseSalary * 1.10;
    }

    @Override
    public String getDetails() {
        return "Developer: " + name + " | Language: " + programmingLanguage + " | Total Pay: $" + calculatePay();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Developer developer = (Developer) o;
        return Double.compare(developer.baseSalary, baseSalary) == 0 &&
               Objects.equals(programmingLanguage, developer.programmingLanguage);
    }
}