
import java.util.Scanner;

public class Fibonacci_series {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms: ");
        int number = sc.nextInt();

        int first = 0, second = 1, next;

        System.out.print("Fibonacci series is: ");

        for (int i = 0; i < number; i++) {
            System.out.print(first + " ");

            next = first + second;
            first = second;
            second = next;
        }

        sc.close();
    }
}
