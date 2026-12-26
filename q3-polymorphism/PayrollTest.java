// Okantey Naa Okailey 22488471 Question 3: Polymorphism
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[] {
            new Employee("Naa Okailey", "EMP-001", 4500.0),
            new HourlyEmployee("Kofi Mensah", "EMP-002", 35.0, 175.0),
            new CommissionEmployee("Ama Serwaa", "EMP-003", 0.05, 18000.0),
            new Intern("Kwesi Boateng", "EMP-004")
        };

        System.out.println("--- Staff Payroll ---");
        for (Employee e : staff) {
            System.out.println(e);
        }

        double total = Payroll.totalPayroll(staff);
        System.out.printf("%nTotal Payroll: GHS %.2f%n", total);

        Employee sample = staff[0];
        System.out.printf("Bonus (default 10%%) for %s: GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample));
        System.out.printf("Bonus (15%%) for %s: GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample, 15.0));

        System.out.println("\n--- Descriptions ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
