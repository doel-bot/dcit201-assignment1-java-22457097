// Name: Elizabeth Dogbey | Student ID: 22457097 | Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Ama Owusu", "S001", 3000),
                new HourlyEmployee("Kofi Asante", "H002", 20, 170),
                new CommissionEmployee("Esi Boakye", "C003", 1500, 10000, 0.05),
                new Intern("Yaw Darko", "I004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus: GHS %.2f%n", Payroll.calculateBonus(staff[1]));
        System.out.printf("15%% bonus: GHS %.2f%n", Payroll.calculateBonus(staff[1], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}