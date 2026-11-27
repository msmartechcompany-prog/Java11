//  **Increment and Decrement:** Accept an integer and demonstrate the results of:
//     - `a++`
//     - `++a`
//     - `a--`
//     - `--a`

import java.util.Scanner;

public class Increment {

    public static void incrementDecrement() {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the integer number:");
        int a = input.nextInt();
        a++;
        System.out.println("After post increment , value of a is:" + a);
        ++a;
        System.out.println("Value of a becomes:" + a);
        a--;
        System.out.println("Value of a becomes:" + a);
        --a;
        System.out.println("Value of a becomes:" + a);

    }
}
