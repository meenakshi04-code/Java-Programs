
public class ControlStatements {
    public static void main(String[] args) {

        int a = 10;
        int b = 20;

        // 1. if statement
        if (a < b) {
            System.out.println("1. If: a is smaller than b");
        }

        // 2. if-else statement
        if (a > b) {
            System.out.println("2. If-Else: a is greater");
        } else {
            System.out.println("2. If-Else: b is greater");
        }

        // 3. Nested if
        if (a < b) {
            if (a > 0) {
                System.out.println("3. Nested If: a is positive");
            }
        }

        // 4. Else-if ladder
        int mark = 85;

        if (mark >= 90) {
            System.out.println("4. Grade A");
        } else if (mark >= 80) {
            System.out.println("4. Grade B");
        } else if (mark >= 70) {
            System.out.println("4. Grade C");
        } else {
            System.out.println("4. Grade D");
        }

        // 5. Switch statement
        int day = 2;

        switch (day) {
            case 1:
                System.out.println("5. Monday");
                break;
            case 2:
                System.out.println("5. Tuesday");
                break;
            case 3:
                System.out.println("5. Wednesday");
                break;
            default:
                System.out.println("5. Invalid day");
        }

        // 6. For loop
        System.out.println("6. For Loop:");
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }

        // 7. While loop
        System.out.println("7. While Loop:");
        int i = 1;

        while (i <= 5) {
            System.out.println(i);
            i++;
        }

        // 8. Do-while loop
        System.out.println("8. Do-While Loop:");
        int j = 1;

        do {
            System.out.println(j);
            j++;
        } while (j <= 5);

        // 9. Nested loops
        System.out.println("9. Nested Loops:");

        for (int x = 1; x <= 3; x++) {
            for (int y = 1; y <= 3; y++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // 10. Break statement
        System.out.println("10. Break:");

        for (int k = 1; k <= 5; k++) {
            if (k == 3) {
                break;
            }
            System.out.println(k);
        }

        // 11. Continue statement
        System.out.println("11. Continue:");

        for (int m = 1; m <= 5; m++) {
            if (m == 3) {
                continue;
            }
            System.out.println(m);
        }

        // 12. Return statement
        System.out.println("12. Return:");

        int result = add(10, 20);
        System.out.println("Sum = " + result);
    }

    // Method using return statement
    static int add(int x, int y) {
        return x + y;
    }
}
