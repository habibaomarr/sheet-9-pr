
package javaapplication56;

public class JavaApplication56 {
    public static void processEmployee(Employee emp) {
        if (emp == null) {
            System.out.println("Null employee reference.");
            return;
        }

        // Dynamic method dispatch (runtime polymorphism)
        System.out.println(emp.getDetails());
        System.out.println(" -> Pay with standard $500 corporate bonus: $" + emp.calculatePay(500));

        // Safe runtime type check and explicit downcasting
        if (emp instanceof Manager) {
            Manager m = (Manager) emp;
            System.out.println(" -> [Manager Specific Call] Department: " + m.getDepartment());
        } else if (emp instanceof Developer) {
            Developer d = (Developer) emp;
            System.out.println(" -> [Developer Specific Call] Language: " + d.getProgrammingLanguage());
        }
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("  1. POLYMORPHIC METHOD PROCESSING & DOWNCASTING");
        System.out.println("====================================================");

        Manager emp1 = new Manager("Mohammed", 85000.0, "IT Operations", 12000.0);
        Developer emp2 = new Developer("Salma", 75000.0, "Java");

        processEmployee(emp1);
        processEmployee(emp2);

        System.out.println("====================================================");
        System.out.println("  2. EQUALITY COMPARISON (== vs .equals())");
        System.out.println("====================================================");

        Developer emp3 = new Developer("Salma", 75000.0, "Java");

        System.out.println("Comparing emp2 (Developer) and emp3 (Developer):");
        System.out.println("emp2 == emp3          : " + (emp2 == emp3) + " (Reference Comparison)");
        System.out.println("emp2.equals(emp3)     : " + emp2.equals(emp3) + " (Content Comparison)");
    }
}
