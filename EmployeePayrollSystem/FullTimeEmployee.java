// FullTimeEmployee.java
public class FullTimeEmployee extends Employee {
    private double bonus;

    public FullTimeEmployee(String name, int id, double baseSalary, double bonus) {
        super(name, id, baseSalary); // the parent constructor sets name, id and baseSalary
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    // Override: full-time pay is the base salary plus the bonus
    @Override
    public double calculatePay() {
        return getBaseSalary() + bonus;
    }

    // Override with no arguments: prints everything, including the bonus
    @Override
    public void displayInfo() {
        displayInfo(true);
    }

    // Overload: same name, different parameter list
    public void displayInfo(boolean showBonus) {
        super.displayInfo();
        if (showBonus) {
            System.out.println("Bonus: " + bonus);
        }
    }
}
