
/*
 * Name: Ahmed Sabit Ali
 * Student ID: 22455096
 * Question: 3 - Polymorphism
 */

public class PayrollTest {

    public static void main(String[] args) {

        // Create different employee types
        Employee employee1 = new Employee(
                "Ama", "EMP001", 3000);

        HourlyEmployee employee2 = new HourlyEmployee(
                "Kojo", "EMP002", 20, 180);

        CommissionEmployee employee3 = new CommissionEmployee(
                "Akosua", "EMP003", 2000, 10000, 0.05);

        Intern employee4 = new Intern(
                "Kwame", "EMP004");

        // Store all employees in one Employee array
        Employee[] staff = {
                employee1, employee2, employee3, employee4
        };

        // Display employee information
        System.out.println("EMPLOYEE PAYROLL");
        System.out.println("================");

        for (Employee employee : staff) {
            System.out.println(employee);
        }

        // Display total payroll
        System.out.printf("%nTotal Payroll: GHS %.2f%n",
                Payroll.totalPayroll(staff));

        // Test both bonus methods
        System.out.printf("%nDefault Bonus (10%%): GHS %.2f%n",
                Payroll.calculateBonus(employee1));

        System.out.printf("Custom Bonus (20%%): GHS %.2f%n",
                Payroll.calculateBonus(employee1, 20));

        // Describe each employee
        System.out.println("\nEMPLOYEE DESCRIPTIONS");

        for (Employee employee : staff) {
            System.out.println(Payroll.describe(employee));
        }
    }
}
