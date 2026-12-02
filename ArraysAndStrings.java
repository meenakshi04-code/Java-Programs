
import java.util.Arrays;

public class ArraysAndStrings {

    public static void main(String[] args) {

        // =====================================
        // 1. ONE-DIMENSIONAL ARRAY
        // =====================================

        System.out.println("1. ONE-DIMENSIONAL ARRAY");

        int[] numbers = {10, 20, 30, 40, 50};

        System.out.println("Array elements:");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

        System.out.println("\n");


        // =====================================
        // 2. ARRAY INITIALIZATION
        // =====================================

        System.out.println("2. ARRAY INITIALIZATION");

        int[] marks = new int[5];

        marks[0] = 85;
        marks[1] = 90;
        marks[2] = 75;
        marks[3] = 95;
        marks[4] = 80;

        System.out.println(Arrays.toString(marks));
        System.out.println();


        // =====================================
        // 3. TWO-DIMENSIONAL ARRAY
        // =====================================

        System.out.println("3. TWO-DIMENSIONAL ARRAY");

        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println();


        // =====================================
        // 4. MULTIDIMENSIONAL ARRAY
        // =====================================

        System.out.println("4. MULTIDIMENSIONAL ARRAY");

        int[][][] data = {
            {
                {1, 2},
                {3, 4}
            },
            {
                {5, 6},
                {7, 8}
            }
        };

        for (int i = 0; i < data.length; i++) {
            for (int j = 0; j < data[i].length; j++) {
                for (int k = 0; k < data[i][j].length; k++) {
                    System.out.print(data[i][j][k] + " ");
                }
                System.out.println();
            }
        }

        System.out.println();


        // =====================================
        // 5. JAGGED ARRAY
        // =====================================

        System.out.println("5. JAGGED ARRAY");

        int[][] jagged = new int[3][];

        jagged[0] = new int[]{10, 20};
        jagged[1] = new int[]{30, 40, 50};
        jagged[2] = new int[]{60};

        for (int i = 0; i < jagged.length; i++) {
            System.out.println(Arrays.toString(jagged[i]));
        }

        System.out.println();


        // =====================================
        // 6. ARRAY TRAVERSAL
        // =====================================

        System.out.println("6. ARRAY TRAVERSAL");

        int[] arr = {5, 10, 15, 20, 25};

        for (int value : arr) {
            System.out.print(value + " ");
        }

        System.out.println("\n");


        // =====================================
        // 7. SEARCHING AN ARRAY
        // =====================================

        System.out.println("7. ARRAY SEARCHING");

        int search = 30;
        boolean found = false;

        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == search) {
                System.out.println("Element found at index: " + i);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Element not found");
        }

        System.out.println();


        // =====================================
        // 8. SORTING AN ARRAY
        // =====================================

        System.out.println("8. ARRAY SORTING");

        int[] sortArray = {50, 20, 40, 10, 30};

        Arrays.sort(sortArray);

        System.out.println("Sorted array: "
                + Arrays.toString(sortArray));

        System.out.println();


        // =====================================
        // 9. ARRAY COPYING
        // =====================================

        System.out.println("9. ARRAY COPYING");

        int[] original = {10, 20, 30, 40};

        int[] copied = Arrays.copyOf(original, original.length);

        System.out.println("Original: "
                + Arrays.toString(original));

        System.out.println("Copied: "
                + Arrays.toString(copied));

        System.out.println();


        // =====================================
        // 10. STRING CLASS
        // =====================================

        System.out.println("10. STRING CLASS");

        String name = "Java Programming";

        System.out.println("String: " + name);
        System.out.println("Length: " + name.length());
        System.out.println("Character: " + name.charAt(0));

        System.out.println();


        // =====================================
        // 11. STRING IMMUTABILITY
        // =====================================

        System.out.println("11. STRING IMMUTABILITY");

        String s1 = "Hello";

        s1.concat(" World");

        System.out.println("Original String: " + s1);

        s1 = s1.concat(" World");

        System.out.println("Modified String: " + s1);

        System.out.println();


        // =====================================
        // 12. STRING POOL
        // =====================================

        System.out.println("12. STRING POOL");

        String a = "Java";
        String b = "Java";

        String c = new String("Java");

        System.out.println(a == b);
        System.out.println(a == c);
        System.out.println(a.equals(c));

        System.out.println();


        // =====================================
        // 13. STRING METHODS
        // =====================================

        System.out.println("13. STRING METHODS");

        String str = "Java Programming";

        System.out.println("Length: " + str.length());
        System.out.println("Uppercase: " + str.toUpperCase());
        System.out.println("Lowercase: " + str.toLowerCase());
        System.out.println("Substring: " + str.substring(5));
        System.out.println("Replace: " + str.replace("Java", "Python"));
        System.out.println("Contains: " + str.contains("Java"));
        System.out.println("Starts with: " + str.startsWith("Java"));
        System.out.println("Ends with: " + str.endsWith("ing"));
        System.out.println("Index: " + str.indexOf('P'));
        System.out.println("Trim: " + " Hello ".trim());

        System.out.println();


        // =====================================
        // 14. STRING COMPARISON
        // =====================================

        System.out.println("14. STRING COMPARISON");

        String x = "Java";
        String y = "Java";
        String z = "Python";

        System.out.println(x.equals(y));
        System.out.println(x.equals(z));
        System.out.println(x.equalsIgnoreCase("JAVA"));
        System.out.println(x.compareTo(y));

        System.out.println();


        // =====================================
        // 15. STRING CONCATENATION
        // =====================================

        System.out.println("15. STRING CONCATENATION");

        String first = "Hello";
        String second = "World";

        String result = first + " " + second;

        System.out.println(result);

        System.out.println();


        // =====================================
        // 16. STRINGBUFFER
        // =====================================

        System.out.println("16. STRINGBUFFER");

        StringBuffer sb = new StringBuffer("Hello");

        sb.append(" World");
        System.out.println("Append: " + sb);

        sb.insert(5, " Java");
        System.out.println("Insert: " + sb);

        sb.replace(0, 5, "Hi");
        System.out.println("Replace: " + sb);

        sb.delete(0, 3);
        System.out.println("Delete: " + sb);

        sb.reverse();
        System.out.println("Reverse: " + sb);

        System.out.println();


        // =====================================
        // 17. STRINGBUILDER
        // =====================================

        System.out.println("17. STRINGBUILDER");

        StringBuilder builder = new StringBuilder("Java");

        builder.append(" Programming");
        System.out.println(builder);

        builder.insert(4, " Language");
        System.out.println(builder);

        builder.reverse();
        System.out.println(builder);

        System.out.println();


        // =====================================
        // 18. STRING VS STRINGBUFFER VS STRINGBUILDER
        // =====================================

        System.out.println("18. STRING COMPARISON");

        String str1 = "Hello";
        str1 = str1 + " Java";

        StringBuffer buffer = new StringBuffer("Hello");
        buffer.append(" Java");

        StringBuilder build = new StringBuilder("Hello");
        build.append(" Java");

        System.out.println("String: " + str1);
        System.out.println("StringBuffer: " + buffer);
        System.out.println("StringBuilder: " + build);

        System.out.println();


        // =====================================
        // 19. STRING HANDLING PROGRAMS
        // =====================================

        System.out.println("19. STRING HANDLING");

        String word = "MADAM";

        // Reverse a string
        String reverse = "";

        for (int i = word.length() - 1; i >= 0; i--) {
            reverse += word.charAt(i);
        }

        System.out.println("Reverse: " + reverse);

        // Palindrome checking
        if (word.equals(reverse)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not Palindrome");
        }

        // Count vowels
        String text = "Hello Java";
        int vowels = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = Character.toLowerCase(text.charAt(i));

            if (ch == 'a' || ch == 'e' || ch == 'i'
                    || ch == 'o' || ch == 'u') {
                vowels++;
            }
        }

        System.out.println("Vowel count: " + vowels);

        // Count characters
        System.out.println("Character count: " + text.length());

        // Convert to character array
        char[] characters = text.toCharArray();

        System.out.println("Character Array: "
                + Arrays.toString(characters));

        // Remove spaces
        System.out.println("Without spaces: "
                + text.replace(" ", ""));

        System.out.println("\nPROGRAM COMPLETED");
    }
}
