//David Ackom Hayford |22483130 | Question 3

public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    // Calls getRole() and calculatePay() dynamically so subclasses print their own values
    @Override
    public String toString() {
        return String.format("%s | %s (%s) | Pay: GHS %.2f", staffId, name, getRole(), calculatePay());
    }
}
