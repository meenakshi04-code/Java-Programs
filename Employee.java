class Employee{

    String name;
    int age;
    String designation;
    int salary;
    int experience;

    Employee(String d, int s, String a, int e, int f){

        name = d;
        age = s;
        designation = a;
        salary = e;
        experience = f;
    }

    void display(){

        System.out.println("Name: " + name);
        System.out.println("Age:" + age);
        System.out.println("Designation: " + designation);
        System.out.println("Salary: " + salary);
        System.out.println("Experience: " + experience);

    }

    public static void main(String args[]) {

        Employee emp1 = new Employee("Meenakshi", 22, "Software Engineer", 50000, 2);
        Employee emp2 = new Employee("Rohit", 25, "Senior Developer", 80000, 5);
        Employee emp3 = new Employee("Anjali", 28, "Project Manager", 100000, 8);
        Employee emp4 = new Employee("Rahul", 30, "Team Lead", 90000, 6);
        Employee emp5 = new Employee("Priya", 27, "UI/UX Designer", 60000, 4);
        Employee emp6 = new Employee("Amit", 24, "Quality Analyst", 55000, 3);
        Employee emp7 = new Employee("Sneha", 26, "Business Analyst", 70000, 5);
        Employee emp8 = new Employee("Vikram", 29, "DevOps Engineer", 85000, 7);
        Employee emp9 = new Employee("Riya", 23, "Data Scientist", 95000, 4);
        Employee emp10 = new Employee("Karan", 31, "Product Manager", 110000, 9);

        System.out.println(" First Employee Details: ");
        emp1.display();     

        System.out.println(" Second Employee Details: ");
        emp2.display();

        System.out.println(" Third Employee Details: ");
        emp3.display();

        System.out.println(" Fourth Employee Details: ");
        emp4.display();

        System.out.println(" Fifth Employee Details: ");    
        emp5.display(); 

        System.out.println(" Sixth Employee Details: ");
        emp6.display();

        System.out.println(" Seventh Employee Details: ");
        emp7.display();

        System.out.println(" Eighth Employee Details: ");
        emp8.display();

        System.out.println(" Ninth Employee Details: ");
        emp9.display();

        System.out.println(" Tenth Employee Details: ");
        emp10.display();


    }

}