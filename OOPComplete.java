
// ============================================
// COMPLETE JAVA OOP PROGRAM
// Covers all major OOP concepts
// ============================================

// 1. CLASS AND OBJECT
class Student {

    String name;
    int age;

    // 2. DEFAULT CONSTRUCTOR
    Student() {
        name = "Unknown";
        age = 0;
    }

    // 3. PARAMETERIZED CONSTRUCTOR
    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // 4. METHOD
    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    // 5. METHOD OVERLOADING
    void display(String message) {
        System.out.println(message + " " + name);
    }
}


// 6. CONSTRUCTOR OVERLOADING
class Employees {

    String name;
    int salary;

    Employees() {
        name = "Not Assigned";
        salary = 0;
    }

    Employees(String name) {
        this.name = name;
        salary = 10000;
    }

    Employees(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    void show() {
        System.out.println(name + " " + salary);
    }
}


// 7. STATIC KEYWORD
class Counter {

    static int count = 0;

    Counter() {
        count++;
    }

    static void showCount() {
        System.out.println("Objects created: " + count);
    }
}


// 8. FINAL KEYWORD
class FinalExample {

    final int MAX = 100;

    final void display() {
        System.out.println("Final method");
        System.out.println("MAX = " + MAX);
    }
}


// 9. ENCAPSULATION
class BankAccount {

    private double balance;

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        }
    }

    public double getBalance() {
        return balance;
    }
}


// 10. INHERITANCE
class Animal {

    void eat() {
        System.out.println("Animal is eating");
    }
}


// Single inheritance
class Dog extends Animal {

    void bark() {
        System.out.println("Dog is barking");
    }
}


// 11. MULTILEVEL INHERITANCE
class Puppy extends Dog {

    void weep() {
        System.out.println("Puppy is weeping");
    }
}


// Hierarchical inheritance
class Cat extends Animal {

    void meow() {
        System.out.println("Cat is meowing");
    }
}


// 12. SUPER KEYWORD
class Parent {

    String name = "Parent";

    Parent() {
        System.out.println("Parent constructor");
    }

    void display() {
        System.out.println("Parent method");
    }
}

class Child extends Parent {

    String name = "Child";

    Child() {
        super();
        System.out.println("Child constructor");
    }

    void show() {
        System.out.println("Parent name: " + super.name);
        System.out.println("Child name: " + this.name);

        super.display();
    }
}


// 13. METHOD OVERRIDING
class Vehicle {

    void start() {
        System.out.println("Vehicle starts");
    }
}

class Car extends Vehicle {

    @Override
    void start() {
        System.out.println("Car starts with a key");
    }
}


// 14. RUNTIME POLYMORPHISM
class Shape {

    void draw() {
        System.out.println("Drawing shape");
    }
}

class Circle extends Shape {

    @Override
    void draw() {
        System.out.println("Drawing circle");
    }
}

class Rectangle extends Shape {

    @Override
    void draw() {
        System.out.println("Drawing rectangle");
    }
}


// 15. ABSTRACTION
abstract class Bank {

    abstract void interestRate();

    void bankName() {
        System.out.println("ABC Bank");
    }
}

class SBI extends Bank {

    @Override
    void interestRate() {
        System.out.println("SBI interest rate: 7%");
    }
}


// 16. INTERFACE
interface Printable {

    void print();
}

class Document implements Printable {

    public void print() {
        System.out.println("Printing document");
    }
}


// 17. MULTIPLE INHERITANCE USING INTERFACES
interface Camera {

    void takePhoto();
}

interface MusicPlayer {

    void playMusic();
}

class SmartPhone implements Camera, MusicPlayer {

    public void takePhoto() {
        System.out.println("Taking photo");
    }

    public void playMusic() {
        System.out.println("Playing music");
    }
}


// 18. ASSOCIATION
class Teacher {

    String name = "John";
}

class Classroom {

    void assignTeacher(Teacher teacher) {
        System.out.println("Teacher: " + teacher.name);
    }
}


// 19. AGGREGATION
class Department {

    String departmentName;

    Department(String departmentName) {
        this.departmentName = departmentName;
    }
}

class College {

    Department department;

    College(Department department) {
        this.department = department;
    }

    void show() {
        System.out.println("Department: " +
                           department.departmentName);
    }
}


// 20. COMPOSITION
class Engine {

    void start() {
        System.out.println("Engine started");
    }
}

class Bike {

    private final Engine engine;

    Bike() {
        engine = new Engine();
    }

    void startBike() {
        engine.start();
        System.out.println("Bike started");
    }
}


// 21. COUPLING AND COHESION
interface Notification {

    void send();
}

class EmailNotification implements Notification {

    public void send() {
        System.out.println("Email notification sent");
    }
}

class NotificationService {

    private final Notification notification;

    NotificationService(Notification notification) {
        this.notification = notification;
    }

    void notifyUser() {
        notification.send();
    }
}


// 22. OBJECT CLASS METHODS
class Person {

    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // toString()
    @Override
    public String toString() {
        return name + " " + age;
    }

    // equals()
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Person)) {
            return false;
        }

        Person p = (Person) obj;

        return age == p.age && name.equals(p.name);
    }

    // hashCode()
    @Override
    public int hashCode() {
        return java.util.Objects.hash(name, age);
    }
}


// ============================================
// MAIN CLASS
// ============================================

public class OOPComplete {

    public static void main(String[] args) {

        System.out.println("\n1. CLASS AND OBJECT");

        Student s1 = new Student();
        s1.display();

        Student s2 = new Student("Arun", 21);
        s2.display();

        System.out.println("\n2. METHOD OVERLOADING");

        s2.display("Welcome");

        System.out.println("\n3. CONSTRUCTOR OVERLOADING");

        Employees e1 = new Employees();
        Employees e2 = new Employees("Ravi");
        Employees e3 = new Employees("Kumar", 25000);

        e1.show();
        e2.show();
        e3.show();

        System.out.println("\n4. STATIC KEYWORD");

        new Counter();
        new Counter();
        new Counter();

        Counter.showCount();

        System.out.println("\n5. FINAL KEYWORD");

        FinalExample f = new FinalExample();
        f.display();

        System.out.println("\n6. ENCAPSULATION");

        BankAccount account = new BankAccount();

        account.setBalance(5000);

        System.out.println("Balance: " +
                           account.getBalance());

        System.out.println("\n7. INHERITANCE");

        Dog dog = new Dog();

        dog.eat();
        dog.bark();

        System.out.println("\n8. MULTILEVEL INHERITANCE");

        Puppy puppy = new Puppy();

        puppy.eat();
        puppy.bark();
        puppy.weep();

        System.out.println("\n9. HIERARCHICAL INHERITANCE");

        Cat cat = new Cat();

        cat.eat();
        cat.meow();

        System.out.println("\n10. SUPER KEYWORD");

        Child child = new Child();
        child.show();

        System.out.println("\n11. METHOD OVERRIDING");

        Car car = new Car();
        car.start();

        System.out.println("\n12. RUNTIME POLYMORPHISM");

        Shape shape;

        shape = new Circle();
        shape.draw();

        shape = new Rectangle();
        shape.draw();

        System.out.println("\n13. ABSTRACTION");

        Bank bank = new SBI();

        bank.bankName();
        bank.interestRate();

        System.out.println("\n14. INTERFACE");

        Document doc = new Document();
        doc.print();

        System.out.println("\n15. MULTIPLE INHERITANCE");

        SmartPhone phone = new SmartPhone();

        phone.takePhoto();
        phone.playMusic();

        System.out.println("\n16. ASSOCIATION");

        Teacher teacher = new Teacher();
        Classroom classroom = new Classroom();

        classroom.assignTeacher(teacher);

        System.out.println("\n17. AGGREGATION");

        Department dept = new Department("Computer Science");
        College college = new College(dept);

        college.show();

        System.out.println("\n18. COMPOSITION");

        Bike bike = new Bike();
        bike.startBike();

        System.out.println("\n19. COUPLING AND COHESION");

        NotificationService service =
                new NotificationService(new EmailNotification());

        service.notifyUser();

        System.out.println("\n20. OBJECT CLASS METHODS");

        Person p1 = new Person("Arun", 21);
        Person p2 = new Person("Arun", 21);

        System.out.println("toString(): " + p1);

        System.out.println("equals(): " +
                           p1.equals(p2));

        System.out.println("hashCode(): " +
                           p1.hashCode());

        System.out.println("\nOOP PROGRAM COMPLETED");
    }
}
