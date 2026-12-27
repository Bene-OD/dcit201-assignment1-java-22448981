// Oduro Benedicta Asumaa | 22448981 | Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "ST-100", 3500.0),
            new HourlyEmployee("Kojo Addo", "ST-101", 25.0, 170),
            new CommissionEmployee("Esi Quaye", "ST-102", 2000.0, 8000.0, 0.05),
            new Intern("Naa Lartey", "ST-103")
        };

        for (Employee employee : staff) {
            System.out.println(employee);
        }
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("10%% bonus for Kojo: GHS %.2f%n",
                Payroll.calculateBonus(staff[1]));
        System.out.printf("15%% bonus for Kojo: GHS %.2f%n",
                Payroll.calculateBonus(staff[1], 15));
        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
