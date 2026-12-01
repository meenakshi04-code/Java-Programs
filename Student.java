class Student {

    String name;
    int age;
    String department;

    // Constructor
    Student(String n, int a, String d) {

        name = n;
        age = a;
        department = d;

    }

    // Method to display student details
    void display() {

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Department: " + department);

    }

    public static void main(String[] args) {

        // Creating first student
        Student s1 = new Student("Arun", 20, "Computer Science");

        // Creating second student
        Student s2 = new Student("Priya", 19, "Commerce");

        System.out.println("First Student Details:");
        s1.display();

        System.out.println("\nSecond Student Details:");
        s2.display();

    }
}