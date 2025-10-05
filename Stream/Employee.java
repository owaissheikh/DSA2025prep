package Stream;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                '}';
    }

    public static void main(String[] args) {
        Employee[] employees = new Employee[10];
        
        employees[0] = new Employee(1, "Alice", "HR", 50000);
        employees[1] = new Employee(2, "Bob", "IT", 60000);
        employees[2] = new Employee(3, "Charlie", "Finance", 55000);
        employees[3] = new Employee(4, "David", "IT", 65000);
        employees[4] = new Employee(5, "Eve", "HR", 52000);
        employees[5] = new Employee(6, "Frank", "Finance", 58000);
        employees[6] = new Employee(7, "Grace", "IT", 62000);
        employees[7] = new Employee(8, "Hannah", "HR", 51000);
        employees[8] = new Employee(9, "Isaac", "Finance", 56000);
        employees[9] = new Employee(10, "Jack", "IT", 63000);

        List<String> employeeNamesStartingWithA = Arrays.stream(employees)
                .filter(e -> e.getDepartment().equals("IT"))
                .map(Employee::getName)
                .collect(Collectors.toList());

        System.out.println("Employees whose names start with 'A': " + employeeNamesStartingWithA);
    //    Employee e =  Arrays.stream(employees).sorted((a,b)-> (Double.compare(b.getSalary(), a.getSalary()))).skip(1).findFirst().get();
    //    System.out.println("sec highest is" +  e);

    //    Employee e2 = Arrays.stream(employees)
    //             .sorted((a, b) -> Double.compare(b.getSalary(), a.getSalary()))
    //             .findFirst()
    //             .orElse(null);

    //             System.out.println(e2);
       
    }
    

}
