// Employee.java
public class Employee {
    // private fields: subclasses reach them through the getters
    private String name;
    private int id;
    private double baseSalary;

    public Employee(String name, int id, double baseSalary) {
        this.name = name;
        this.id = id;
        this.baseSalary = baseSalary;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    // Subclasses override this with their own pay rule
    public double calculatePay() {
        return baseSalary;
    }

    // calculatePay() here runs the subclass version when the object is a subclass
    public void displayInfo() {
        System.out.println("Name: " + name + " | ID: " + id);
        System.out.println("Total Pay: " + calculatePay());
    }
}
