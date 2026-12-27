//Student Name - Faith Haruna
//Student ID - 22445110
//Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee salaried = new Employee("Faith", "0000", 4000);
        HourlyEmployee hourly = new HourlyEmployee("John", "0001", 15, 150);
        CommissionEmployee commission = new CommissionEmployee("Valerie", "0002", 2000, 30000, 0.05);
        Intern intern = new Intern("Isaiah", "0003");

        Employee[] staff = {salaried, hourly, commission, intern};

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("Total payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));
        System.out.println("Bonus (10%): GHS " + String.format("%.2f", Payroll.calculateBonus(hourly)));
        System.out.println("Bonus (15%): GHS " + String.format("%.2f", Payroll.calculateBonus(hourly, 15)));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}