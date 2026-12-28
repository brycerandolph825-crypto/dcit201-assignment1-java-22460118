//Agyeman Randolph Kwesi
//22460118
//question 4
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Ama Mensah", "S001", 4000),
                new HourlyEmployee("Kofi Boateng", "H002", 20, 170),
                new CommissionEmployee("Esi Owusu", "C003", 2000, 15000, 0.05),
                new Intern("Yaw Darko", "I004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("Total payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));
        System.out.println("Bonus (10%): GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0])));
        System.out.println("Bonus (15%): GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0], 15)));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}