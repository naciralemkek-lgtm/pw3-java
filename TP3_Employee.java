public class Employee {

    // Attributes
    private String name;
    private double salary;

    // Constructor
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Getters
    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // toString
    public String toString() {
        return "Name: " + name + "\nSalary: " + salary;
    }
}

public class Manager extends Employee {

    // Attribute
    private double bonus;

    // Constructor
    public Manager(String name, double salary, double bonus) {
        super(name, salary);
        this.bonus = bonus;
    }

    // Method total salary
    public double getTotalSalary() {
        return getSalary() + bonus;
    }

    // toString
    @Override
    public String toString() {
        return super.toString()
                + "\nBonus: " + bonus
                + "\nTotal Salary: " + getTotalSalary();
    }
}

public class TestEmployee {

    public static void main(String[] args) {

        // Create manager
        Manager m1 = new Manager("Karim", 80000, 20000);

        // Display info
        System.out.println(m1);
    }
}
