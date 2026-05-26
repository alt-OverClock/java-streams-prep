// Employee.java
import java.util.List;
import java.util.Arrays;

public class Employee {

    private String name;
    private int age;
    private String department;
    private double salary;

    // Constructor
    public Employee(String name, int age, String department, double salary) {
        this.name = name;
        this.age = age;
        this.department = department;
        this.salary = salary;
    }

    // Getters
    public String getName()       { return name; }
    public int getAge()           { return age; }
    public String getDepartment() { return department; }
    public double getSalary()     { return salary; }

    // Setters
    public void setName(String name)             { this.name = name; }
    public void setAge(int age)                  { this.age = age; }
    public void setDepartment(String department) { this.department = department; }
    public void setSalary(double salary)         { this.salary = salary; }

    @Override
    public String toString() {
        return String.format("Employee{name='%s', age=%d, dept='%s', salary=%.2f}",
                name, age, department, salary);
    }

    // ---- Sample Data ----
    public static List<Employee> getSampleData() {
        return Arrays.asList(
                new Employee("Rahul",   28, "Engineering",  85000),
                new Employee("Priya",   32, "Engineering",  92000),
                new Employee("Amit",    45, "HR",           60000),
                new Employee("Sneha",   29, "HR",           62000),
                new Employee("Vikram",  38, "Finance",      78000),
                new Employee("Anjali",  31, "Finance",      81000),
                new Employee("Rohit",   27, "Engineering",  76000),
                new Employee("Pooja",   35, "Marketing",    69000),
                new Employee("Karan",   42, "Marketing",    72000),
                new Employee("Deepika", 26, "Engineering",  88000)
        );
    }
}