class Add_two_Complex_Numbers {

    int real, imaginary;

    // Constructor
    Add_two_Complex_Numbers(int real, int imaginary) {
        this.real = real;
        this.imaginary = imaginary;
    }

    // Method to add two complex numbers
   Add_two_Complex_Numbers add(Add_two_Complex_Numbers other) {
        return new Add_two_Complex_Numbers(
            this.real + other.real,
            this.imaginary + other.imaginary
        );
    }

    // Method to display the complex number
    void display() {
        System.out.println(real + " + " + imaginary + "i");
    }

    public static void main(String[] args) {

        Add_two_Complex_Numbers c1 = new Add_two_Complex_Numbers(4, 5);
        Add_two_Complex_Numbers c2 = new Add_two_Complex_Numbers(10, 5);

        System.out.print("First Complex Number: ");
        c1.display();

        System.out.print("Second Complex Number: ");
        c2.display();

        Add_two_Complex_Numbers result = c1.add(c2);

        System.out.print("Sum: ");
        result.display();
    }
}