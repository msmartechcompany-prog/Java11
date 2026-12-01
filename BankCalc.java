// 25. **Bank Account Calculator**

//     Accept the initial bank balance, deposited amount, and withdrawn amount. Calculate and display the final balance.
import java.util.Scanner;

public class BankCalc {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your initial Amount:");
        double initialAmount = input.nextDouble();
        double totalAmount = 0;
        System.out.println("ENter your choice what do you wanna do your main purpose:(deposit, withdraw or exit):");
        String choice = input.next();
        switch (choice) {
            case "deposit":
                System.out.println("Enter your deposit amount:");
                double deposit = input.nextDouble();
                totalAmount = initialAmount + deposit;
                System.out.println("Deposit amount is:Rs." + totalAmount);
                break;
            case "withdraw":
                System.out.println("ENter your withdrawal amount: Rs.");
                double withDraw = input.nextDouble();
                if (withDraw > initialAmount) {
                    System.out.println("Insufficient amount:");
                } else {
                    totalAmount = initialAmount - withDraw;
                    System.out.println("Remaining amount is: Rs." + totalAmount);
                }
                break;
            case "exit":
                System.out.println("Bye! Good to do your work!!!");
                break;
            default:
                System.out.println("Invalid");
        }
        input.close();
    }
}
