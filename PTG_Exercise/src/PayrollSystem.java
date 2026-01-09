import java.util.ArrayList;

public class PayrollSystem {
    public static void main(String[] args) {
        // Create employees
        Employee e1 = new FullTimeEmployee("Aly", 'A'); // Full-time
        Employee e2 = new Contractor("Jim", 100); // Contractor
        Employee e3 = new PartTimeEmployee("Bob", 8); // Part-time

        // Store in ArrayList<Employee>
        ArrayList<Employee> employees = new ArrayList<>();
        employees.add(e1);
        employees.add(e2);
        employees.add(e3);

        // Process all salaries polymorphically
        for (int i = 0; i < employees.size(); i++) {
            Employee emp = employees.get(i);   // get employee at index i
            emp.display();                     // polymorphic call
            System.out.println("------------------------");
        }
    }
}

// Base class
abstract class Employee {
    protected String name;

    public Employee(String name) {
        this.name = name;
    }

    public abstract double calculateSalary();

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Salary: $" + calculateSalary());
    }
}

// Full-time employee
class FullTimeEmployee extends Employee {
    private char category;

    public FullTimeEmployee(String name, char category) {
        super(name);
        this.category = category;
    }

    @Override
    public double calculateSalary() {
        switch (category) {
            case 'A': return 4000;
            case 'B': return 3000;
            case 'C': return 2000;
            default: return 0;
        }
    }

    @Override
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Type: Full-Time Employee, Category: " + category);
        System.out.println("Salary: $" + calculateSalary());
    }
}

// Part-time employee
class PartTimeEmployee extends Employee {
    private int workHour;

    public PartTimeEmployee(String name, int workHour) {
        super(name);
        this.workHour = workHour;
    }

    @Override
    public double calculateSalary() {
        return 15 * workHour;
    }

    @Override
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Type: Part-Time Employee");
        System.out.println("Salary: $" + calculateSalary());
    }
}

// Contractor
class Contractor extends Employee {
    private int totalSales;

    public Contractor(String name, int totalSales) {
        super(name);
        this.totalSales = totalSales;
    }

    @Override
    public double calculateSalary() {
        return 500 + 0.5 * totalSales;
    }

    @Override
    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Type: Contractor");
        System.out.println("Salary: $" + calculateSalary());
    }
}