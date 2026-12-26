// Okantey Naa Okailey 22488471 Question 3: Polymorphism
public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        if (staff == null) {
            return 0.0;
        }
        double total = 0.0;
        for (Employee e : staff) {
            if (e != null) {
                total += e.calculatePay();
            }
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10.0);
    }

    public static double calculateBonus(Employee e, double percent) {
        if (e == null) {
            return 0.0;
        }
        return e.calculatePay() * (percent / 100.0);
    }

    public static String describe(Employee e) {
        if (e == null) {
            return "No employee provided.";
        }
        if (e instanceof HourlyEmployee h) {
            return String.format("%s worked %.1f hours this period.", h.getName(), h.getHoursWorked());
        }
        if (e instanceof CommissionEmployee c) {
            return String.format("%s sold GHS %.2f this period.", c.getName(), c.getSalesAmount());
        }
        return String.format("%s is on a fixed amount (GHS %.2f).", e.getName(), e.calculatePay());
    }
}
