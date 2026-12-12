// Main.java
public class Main {
    public static void main(String[] args) {
        FullTimeEmployee rahul = new FullTimeEmployee("Rahul", 101, 75000, 10000);
        PartTimeEmployee priya = new PartTimeEmployee("Priya", 102, 120, 100);

        // 1. Polymorphism: the array type is Employee, but each object runs its own methods
        Employee[] employees = { rahul, priya };

        System.out.println("=== Employee Details ===");
        for (int i = 0; i < employees.length; i++) {
            if (i > 0) {
                System.out.println();
            }
            employees[i].displayInfo();
        }

        // 2. Overloading: displayInfo(boolean) is only on FullTimeEmployee,
        //    so it is called on the FullTimeEmployee variable, not the array
        System.out.println("\n=== Overloaded displayInfo ===");
        System.out.println("rahul.displayInfo(true):");
        rahul.displayInfo(true);
        System.out.println("\nrahul.displayInfo(false):");
        rahul.displayInfo(false);
    }
}
