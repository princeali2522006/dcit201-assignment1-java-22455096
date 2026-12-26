
/*
 * Name: Ahmed Sabit Ali
 * Student ID: 22455096
 * Question: 3 - Polymorphism
 */

public class Payroll {

    // Calculate total payroll for all employees
    public static double totalPayroll(Employee[] staff) {
        double total = 0;

        for (Employee employee : staff) {
            total += employee.calculatePay();
        }

        return total;
    }

    // Calculate bonus using the default 10%
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    // Calculate bonus using a specified percentage
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * (percent / 100);
    }

    // Describe an employee based on their actual type
    public static String describe(Employee e) {

        if (e instanceof HourlyEmployee hourly) {
            return "Hourly employee: " + hourly.getHoursWorked()
                    + " hours worked.";

        } else if (e instanceof CommissionEmployee commission) {
            return "Commission employee: GHS "
                    + String.format("%.2f", commission.getSales())
                    + " in sales.";

        } else {
            return "Employee receives a fixed amount of GHS "
                    + String.format("%.2f", e.calculatePay()) + ".";
        }
    }
}
