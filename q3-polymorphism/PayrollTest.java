// Name: Nkansah Stephen Darko | Student ID: 22462308 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Abena Owusu", "E001", 4000),
            new HourlyEmployee("Yaw Asante", "E002", 20, 170),
            new CommissionEmployee("Efua Danso", "E003", 1500, 20000, 0.05),
            new Intern("Kwame Appiah", "E004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("15%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
