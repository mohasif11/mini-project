import java.util.ArrayList;
import java.util.List;

abstract class Employee {
    private String name;
    private int id;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() { return name; }
    public int getId() { return id; }

    public abstract double calculateSalary();
}

class FullTimeEmployee extends Employee {
    private double monthlySalary;

    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    public PartTimeEmployee(String name, int id, int hoursWorked, double hourlyRate) {
        super(name, id);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double calculateSalary() {
        return hoursWorked * hourlyRate;
    }
}

class Payroll {
    private List<Employee> employeeList;

    public Payroll() {
        employeeList = new ArrayList<>();
    }

    public void addEmployee(Employee emp) {
        employeeList.add(emp);
    }

    public void displayPayroll() {
        System.out.println("\n--- Payroll Details ---");
        for (Employee emp : employeeList) {
            System.out.println("Employee ID: " + emp.getId() + " | Name: " + emp.getName() + " | Salary: $" + emp.calculateSalary());
        }
    }
}

public class PayrollSystem {
    public static void main(String[] args) {
        Payroll payroll = new Payroll();
        
        FullTimeEmployee emp1 = new FullTimeEmployee("Alice", 101, 5000.0);
        PartTimeEmployee emp2 = new PartTimeEmployee("Bob", 102, 40, 20.0);
        
        payroll.addEmployee(emp1);
        payroll.addEmployee(emp2);
        
        payroll.displayPayroll();
    }
}
