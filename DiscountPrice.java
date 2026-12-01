// 30. **Product Discount Calculator**

//     Accept the original price and discount percentage. Calculate the discount amount and final selling price.
import java.util.Scanner;

public class DiscountPrice {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the original price of product:");
        double originalPrice = input.nextDouble();
        System.out.println("Enter the discount percent:");
        double discountPercent = input.nextDouble();
        double discountAmount = (discountPercent * originalPrice) / 100;
        double sP = originalPrice - discountAmount;
        System.out.println("Discount amount is Rs." + discountAmount);
        System.out.println("Final Selling price is Rs." + sP);
        input.close();
    }
}
