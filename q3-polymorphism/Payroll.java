// David Ackom Hayford | 22483130 | Question 3

public class Payroll {
    // Run-time polymorphism: calls each object's overridden calculatePay()
    public static double totalPayroll(Employee[] staff) {
        double total = 0.0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    // Compile-time polymorphism (Overload 1: default 10% bonus)
    public static double calculateBonus(Employee e) {
        return e.calculatePay() * 0.10;
    }

    // Compile-time polymorphism (Overload 2: custom percentage bonus)
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100.0);
    }

    // Pattern matching with instanceof (Java 16+)
    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + h.getHoursWorked() + " hours.";
        } else if (e instanceof CommissionEmployee c) {
            return String.format("%s made GHS %.2f in sales.", c.getName(), c.getSalesTotal());
        } else {
            return e.getName() + " is on a fixed amount.";
        }
    }
}
