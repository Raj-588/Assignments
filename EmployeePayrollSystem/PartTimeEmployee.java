// PartTimeEmployee.java
public class PartTimeEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(String name, int id, int hoursWorked, double hourlyRate) {
        super(name, id, 0); // part-time staff have no base salary
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    // Override: part-time pay is hours worked times the hourly rate
    @Override
    public double calculatePay() {
        return hoursWorked * hourlyRate;
    }
}
