// Name: Yeboah Vincent | ID: 22445210 | Question: 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Kwame Mensah", "STF001", 4500.0),
            new HourlyEmployee("Akua Boateng", "STF002", 25.0, 175.0),
            new CommissionEmployee("Kofi Owusu", "STF003", 2000.0, 15000.0, 0.08),
            new Intern("Ama Serwaa", "STF004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee sample = staff[0];
        System.out.printf("Default Bonus (10%%) for %s: GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample));
        System.out.printf("Custom Bonus (15%%) for %s: GHS %.2f%n%n",
                sample.getName(), Payroll.calculateBonus(sample, 15.0));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}