// Name: Bess Kuukua Aseda Bassaw | ID: 22485193 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Deji Olatunji", "S001", 3500),
                new HourlyEmployee("Mary Lemaire", "S002", 20, 170),
                new CommissionEmployee("Elise Aljundi", "S003", 2000, 10000, 0.05),
                new Intern("Malco", "S004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Bonus (10%%): GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Bonus (15%%): GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
