//  <!-- **Logical Operators:** Accept two integer values and check whether:
//     - Both numbers are positive.
//     - At least one number is positive.
//     - Both numbers are even. -->

import java.util.Scanner;

public class Logical {

    public static void logical() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter two integer number:");
        int num1 = input.nextInt();
        int num2 = input.nextInt();
        if (num1 > 0 && num2 > 0) {
            System.out.println("Both are positive.");
        } else if (num1 > 0 || num2 > 0) {
            System.out.println("Atleast one is positive.");
        } else if (num1 % 2 == 0 && num2 % 2 == 0) {
            System.out.println("Both are even numbers");
        } else {
            System.out.println("Kaam xaina");
        }

    }
}
