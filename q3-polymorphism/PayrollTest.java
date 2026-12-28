// David Ackom Hayford | 22483130 | Question 3 

public class PayrollTest {
    public static void main(String[] args) {
        System.out.println("=== Q3: Staff Payroll Test ===");

        Employee[] staff = {
            new Employee("Abena Osei", "STF-001", 4500.00),
            new HourlyEmployee("Kofi Mensah", "STF-002", 25.00, 170.0),
            new CommissionEmployee("Yaw Boateng", "STF-003", 2000.00, 30000.00, 0.08),
            new Intern("Esi Appiah", "STF-004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n%n", Payroll.totalPayroll(staff));

        // Both overloaded versions of calculateBonus for one employee
        Employee sample = staff[0];
        System.out.printf("Default 10%% Bonus for %s: GHS %.2f%n", sample.getName(), Payroll.calculateBonus(sample));
        System.out.printf("Custom 15%% Bonus for %s: GHS %.2f%n%n", sample.getName(), Payroll.calculateBonus(sample, 15.0));

        // describe() for every employee
        System.out.println("Staff Descriptions:");
        for (Employee e : staff) {
            System.out.println("- " + Payroll.describe(e));
        }
    }
}
