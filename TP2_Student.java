public class Person {

    // Attributes
    private String name;
    private int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // toString
    public String toString() {
        return "Name: " + name + "\nAge: " + age;
    }
}

public class Student extends Person {

    // Attribute
    private double grade;

    // Constructor
    public Student(String name, int age, double grade) {
        super(name, age);
        this.grade = grade;
    }

    // Method isPassed
    public boolean isPassed() {
        return grade >= 10;
    }

    // toString
    @Override
    public String toString() {
        return super.toString() + "\nGrade: " + grade;
    }
}

public class TestStudent {

    public static void main(String[] args) {

        // Create student
        Student s1 = new Student("Ali", 20, 14.5);

        // Display info
        System.out.println(s1);

        // Check pass
        if (s1.isPassed()) {
            System.out.println("Student Passed");
        } else {
            System.out.println("Student Failed");
        }
    }
}
