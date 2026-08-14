package day3;

//Custom Exception
class InvalidSalaryException extends Exception {

 public InvalidSalaryException(String message) {
     super(message);
 }
}

//Abstract Parent Class
abstract class Employee {

 // Encapsulation
 private String employeeId;
 private String employeeName;
 private double basicSalary;

 // Constructor
 public Employee(String employeeId, String employeeName,
                 double basicSalary)
         throws InvalidSalaryException {

     if (basicSalary <= 0) {
         throw new InvalidSalaryException(
                 "Salary must be greater than zero."
         );
     }

     this.employeeId = employeeId;
     this.employeeName = employeeName;
     this.basicSalary = basicSalary;
 }

 // Getters
 public String getEmployeeId() {
     return employeeId;
 }

 public String getEmployeeName() {
     return employeeName;
 }

 public double getBasicSalary() {
     return basicSalary;
 }

 // Abstract methods
 public abstract double calculateAllowance();

 public abstract double calculateSalary();
}

//Full-Time Employee
class FullTimeEmployee extends Employee {

 public FullTimeEmployee(String employeeId, String employeeName,
                         double basicSalary)
         throws InvalidSalaryException {

     super(employeeId, employeeName, basicSalary);
 }

 @Override
 public double calculateAllowance() {
     return getBasicSalary() * 0.20;
 }

 @Override
 public double calculateSalary() {
     return getBasicSalary() + calculateAllowance();
 }
}

//Part-Time Employee
class PartTimeEmployee extends Employee {

 public PartTimeEmployee(String employeeId, String employeeName,
                         double basicSalary)
         throws InvalidSalaryException {

     super(employeeId, employeeName, basicSalary);
 }

 @Override
 public double calculateAllowance() {
     return getBasicSalary() * 0.10;
 }

 @Override
 public double calculateSalary() {
     return getBasicSalary() + calculateAllowance();
 }
}

//Contract Employee
class ContractEmployee extends Employee {

 public ContractEmployee(String employeeId, String employeeName,
                         double basicSalary)
         throws InvalidSalaryException {

     super(employeeId, employeeName, basicSalary);
 }

 @Override
 public double calculateAllowance() {
     return getBasicSalary() * 0.05;
 }

 @Override
 public double calculateSalary() {
     return getBasicSalary() + calculateAllowance();
 }
}

//Main Class
public class EmployeePayrollSystem {

 public static void main(String[] args) {

     try {

         Employee employee1 =
                 new FullTimeEmployee(
                         "E101",
                         "Dharanish",
                         50000
                 );

         Employee employee2 =
                 new PartTimeEmployee(
                         "E102",
                         "Arun",
                         30000
                 );

         Employee employee3 =
                 new ContractEmployee(
                         "E103",
                         "Kumar",
                         40000
                 );

         displayEmployee(employee1);
         displayEmployee(employee2);
         displayEmployee(employee3);

         // Invalid salary test
         try {

             Employee invalidEmployee =
                     new FullTimeEmployee(
                             "E999",
                             "Test Employee",
                             -10000
                     );

         } catch (InvalidSalaryException e) {

             System.out.println("\nInvalid Salary Error: "
                     + e.getMessage());
         }

     } catch (InvalidSalaryException e) {

         System.out.println("Employee Error: "
                 + e.getMessage());

     } finally {

         System.out.println("\nPayroll processing completed.");
     }
 }

 // Display employee details
 public static void displayEmployee(Employee employee) {

     System.out.println("\n==============================");

     System.out.println("Employee ID: "
             + employee.getEmployeeId());

     System.out.println("Employee Name: "
             + employee.getEmployeeName());

     System.out.println("Basic Salary: Rs."
             + employee.getBasicSalary());

     System.out.println("Allowance: Rs."
             + employee.calculateAllowance());

     System.out.println("Final Salary: Rs."
             + employee.calculateSalary());

     System.out.println("==============================");
 }
}