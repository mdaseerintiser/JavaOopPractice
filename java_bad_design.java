import java.util.ArrayList;

// ============================================================
// BASE ABSTRACT CLASS
// ============================================================

abstract class Employee {

    private String name;
    private int performanceRating;

    public Employee(String name, int performanceRating) {
        this.name = name;
        this.performanceRating = performanceRating;
    }

    public String getName() {
        return name;
    }

    public int getPerformanceRating() {
        return performanceRating;
    }

    // Different employee types calculate salary differently
    public abstract double calculateMonthlySalary();

    // Each employee type has its own tax rule
    public abstract double calculateTax();

    // Each employee type has its own bonus rule
    public abstract double calculateBonus();

    // Common method for every employee
    public double calculateNetPay() {
        return calculateMonthlySalary()
                - calculateTax()
                + calculateBonus();
    }
}

// ============================================================
// FULLTIME EMPLOYEE
// ============================================================

class FullTimeEmployee extends Employee {

    private double annualSalary;

    private static final double HIGH_TAX = 0.20;
    private static final double LOW_TAX = 0.10;
    private static final double BONUS_RATE = 0.10;

    public FullTimeEmployee(String name, double annualSalary,
            int rating) {

        super(name, rating);
        this.annualSalary = annualSalary;
    }

    @Override
    public double calculateMonthlySalary() {
        return annualSalary / 12.0;
    }

    @Override
    public double calculateTax() {

        double salary = calculateMonthlySalary();

        if (salary > 4000) {
            return salary * HIGH_TAX;
        }

        return salary * LOW_TAX;
    }

    @Override
    public double calculateBonus() {

        double salary = calculateMonthlySalary();

        double bonus = salary * BONUS_RATE;

        return bonus * (getPerformanceRating() / 3.0);
    }
}

// ============================================================
// PARTTIME EMPLOYEE
// ============================================================

class PartTimeEmployee extends Employee {

    private double hourlyRate;
    private int hoursWorked;

    private static final double TAX_RATE = 0.05;
    private static final double BONUS_RATE = 0.05;

    public PartTimeEmployee(String name, double hourlyRate,
            int hoursWorked, int rating) {

        super(name, rating);

        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateMonthlySalary() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public double calculateTax() {
        return calculateMonthlySalary() * TAX_RATE;
    }

    @Override
    public double calculateBonus() {

        double bonus = calculateMonthlySalary() * BONUS_RATE;

        return bonus * (getPerformanceRating() / 3.0);
    }
}

// ============================================================
// CONTRACTOR EMPLOYEE
// ============================================================

class ContractorEmployee extends Employee {

    private double dailyRate;
    private int daysWorked;

    private static final double TAX_RATE = 0.08;

    public ContractorEmployee(String name, double dailyRate,
            int daysWorked, int rating) {

        super(name, rating);

        this.dailyRate = dailyRate;
        this.daysWorked = daysWorked;
    }

    @Override
    public double calculateMonthlySalary() {
        return dailyRate * daysWorked;
    }

    @Override
    public double calculateTax() {
        return calculateMonthlySalary() * TAX_RATE;
    }

    @Override
    public double calculateBonus() {
        return 0.0;
    }
}

// ============================================================
// PAYROLL PROCESSOR
// Responsible for printing payroll reports
// ============================================================

class PayrollProcessor {

    public void printReport(ArrayList<Employee> employees) {

        System.out.println("========================================");
        System.out.println("          MONTHLY PAYROLL REPORT        ");
        System.out.println("========================================");

        double totalCost = 0;

        for (Employee employee : employees) {

            System.out.println("Name   : " + employee.getName());

            System.out.printf("Salary : %.2f%n",
                    employee.calculateMonthlySalary());

            System.out.printf("Tax    : %.2f%n",
                    employee.calculateTax());

            System.out.printf("Bonus  : %.2f%n",
                    employee.calculateBonus());

            System.out.printf("Net Pay: %.2f%n",
                    employee.calculateNetPay());

            System.out.println("----------------------------------------");

            totalCost += employee.calculateNetPay();
        }

        System.out.printf("Total Monthly Payroll Cost: %.2f%n",
                totalCost);

        System.out.println("========================================");
    }
}

// ============================================================
// MAIN CLASS
// ============================================================

public class java_bad_design {

    public static void main(String[] args) {

        // One ArrayList stores every type of employee
        ArrayList<Employee> employees = new ArrayList<>();

        // Ratings: 1 to 5

        employees.add(
                new FullTimeEmployee(
                        "Alice Johnson", 72000, 3));

        employees.add(
                new FullTimeEmployee(
                        "Carol White", 54000, 3));

        employees.add(
                new PartTimeEmployee(
                        "Bob Smith", 25.0, 80, 3));

        employees.add(
                new PartTimeEmployee(
                        "David Lee", 18.0, 60, 3));

        employees.add(
                new ContractorEmployee(
                        "Eve Torres", 350.0, 20, 3));

        // Create payroll processor
        PayrollProcessor processor = new PayrollProcessor();

        // Print report
        processor.printReport(employees);
    }
}