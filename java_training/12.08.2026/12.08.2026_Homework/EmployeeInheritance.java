package day4;

class Person {

    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Employee extends Person {

    int employeeId;

    Employee(String name, int age, int employeeId) {
        super(name, age);
        this.employeeId = employeeId;
    }

    void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
    }
}

public class EmployeeInheritance {

    public static void main(String[] args) {

        Employee employee =
                new Employee("Dharanish", 21, 101);

        employee.displayPerson();
        employee.displayEmployee();
    }
}
