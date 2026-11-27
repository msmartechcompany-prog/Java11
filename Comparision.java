//  **Comparison:** Accept two numbers and display the results of the following comparisons:
//     - First number greater than second
//     - First number less than second
//     - Both numbers equal
//     - Both numbers not equal

import java.util.Scanner;

public class Comparision {

    public static void comparisons() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the two numbers:");
        int num1 = input.nextInt();
        int num2 = input.nextInt();
        if (num1 > num2) {
            System.out.println(+num1 + " is greater than " + num2);
        } else if (num1 < num2) {
            System.out.println(+num1 + " is less than " + num2);
        } else if (num1 == num2) {
            System.out.println(+num1 + " is equal to" + num2);

        } else if (num1 != num2) {
            System.out.println(+num1 + " isnot equal to " + num2);
        } else {
            System.out.println(+num1 + " " + num2);
        }

    }
}
