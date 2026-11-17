import java.util.Scanner;

class Employee {
    protected String employeeName;

    Employee(String name) {
        employeeName = name;
    }

    double calculateBonus() {
        return 0;
    }

    double calculateBonus(double amount) {
        return amount * 3 / 100;
    }
}

class TechnicalEmployee extends Employee {
    private double basicSalary;
    private int rating;

    TechnicalEmployee(String name, double salary, int rating) {
        super(name);
        basicSalary = salary;
        this.rating = rating;
    }

    @Override
    double calculateBonus() {
        return basicSalary * rating * 2 / 100;
    }

    double calculateBonus(double salary, int employeeRating) {
        return salary * employeeRating * 2 / 100;
    }

    double getBasicSalary() {
        return basicSalary;
    }
}

class SalesEmployee extends Employee {
    private double salesAmount;

    SalesEmployee(String name, double amount) {
        super(name);
        salesAmount = amount;
    }

    @Override
    double calculateBonus() {
        return calculateBonus(salesAmount);
    }

    @Override
    double calculateBonus(double amount) {
        return amount * 3 / 100;
    }

    double getSalesAmount() {
        return salesAmount;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int type = sc.nextInt();
        String name = sc.next();
        Employee employee;
        double earnings;

        if (type == 1) {
            double salary = sc.nextDouble();
            int rating = sc.nextInt();
            employee = new TechnicalEmployee(name, salary, rating);
            earnings = salary;
        } else {
            double amount = sc.nextDouble();
            employee = new SalesEmployee(name, amount);
            earnings = amount;
        }

        double bonus = employee.calculateBonus();
        System.out.println("Employee Name: " + name);
        System.out.printf("Bonus: %.2f%n", bonus);
        System.out.printf("Total Earnings: %.2f%n", earnings + bonus);
        sc.close();
    }
}
