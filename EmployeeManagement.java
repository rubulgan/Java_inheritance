class Employee {
    String name;
    int employeeId;
    double salary;

    Employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("Name       : " + name);
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Base Salary: " + salary);
    }

    double calculateSalary() {
        return salary;
    }
}

class FullTimeEmployee extends Employee {
    double bonus;

    FullTimeEmployee(String name, int employeeId, double salary, double bonus) {
        super(name, employeeId, salary);
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return salary + bonus;
    }

    @Override
    void displayDetails() {
        System.out.println("\nFull-Time Employee");
        super.displayDetails();
        System.out.println("Bonus      : " + bonus);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

class PartTimeEmployee extends Employee {
    int hoursWorked;
    double hourlyRate;

    PartTimeEmployee(String name, int employeeId, double salary, int hoursWorked, double hourlyRate) {
        super(name, employeeId, salary);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    double calculateSalary() {
        return hoursWorked * hourlyRate;
    }

    @Override
    void displayDetails() {
        System.out.println("\nPart-Time Employee");
        super.displayDetails();
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Hourly Rate : " + hourlyRate);
        System.out.println("Total Salary: " + calculateSalary());
    }
}

public class EmployeeManagement {
    public static void main(String[] args) {
        FullTimeEmployee emp1 = new FullTimeEmployee("Rajdeep", 121, 59000, 10000);
        PartTimeEmployee emp2 = new PartTimeEmployee("Debasish", 142, 0, 80, 200);

        emp1.displayDetails();
        emp2.displayDetails();
    }
}