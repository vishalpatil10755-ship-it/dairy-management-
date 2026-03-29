 import java.util.Scanner;

public class frontend {

    public static void main(String[] args) {

        // 1. Variables & Data Types
        String name = "Riya";
        int age = 20;
        double marks = 92.5;
        boolean isPassed = true;

        System.out.println("=== Student Info ===");
        System.out.println("Name   : " + name);
        System.out.println("Age    : " + age);
        System.out.println("Marks  : " + marks);
        System.out.println("Passed : " + isPassed);

        // 2. If-Else Condition
        System.out.println("\n=== Grade ===");
        if (marks >= 90) {
            System.out.println("Grade: A");
        } else if (marks >= 75) {
            System.out.println("Grade: B");
        } else {
            System.out.println("Grade: C");
        }

        // 3. For Loop
        System.out.println("\n=== Counting 1 to 5 ===");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Count: " + i);
        }

        // 4. Array
        System.out.println("\n=== Subjects ===");
        String[] subjects = {"Maths", "Science", "English"};
        for (String sub : subjects) {
            System.out.println("- " + sub);
        }

        // 5. Method Call
        System.out.println("\n=== Addition ===");
        int result = add(10, 20);
        System.out.println("10 + 20 = " + result);

        // 6. User Input
        Scanner sc = new Scanner(System.in);
        System.out.println("\nEnter your name: ");
        String userName = sc.nextLine();
        System.out.println("Hello, " + userName + "!");
        sc.close();
    }

    // Method Definition
    public static int add(int a, int b) {
        return a + b;
    }
}