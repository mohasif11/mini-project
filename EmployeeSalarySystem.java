import java.util.Scanner;

public class EmployeeSalarySystem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter Employee Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Basic Salary: ");
        double basicSalary = scanner.nextDouble();
        
        double hra = 0.20 * basicSalary;
        double da = 0.50 * basicSalary;
        double grossSalary = basicSalary + hra + da;
        
        System.out.println("\n--- Salary Slip ---");
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: $" + basicSalary);
        System.out.println("HRA (20%): $" + hra);
        System.out.println("DA (50%): $" + da);
        System.out.println("Gross Salary: $" + grossSalary);
        
        scanner.close();
    }
}
