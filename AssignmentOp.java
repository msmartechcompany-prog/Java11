//  **Assignment Operators:** Declare an integer variable with an initial value of 20. Perform the following operations and display the result after each operation:
//     - `+= 5`
//     - `-= 3`
//     - `*= 2`
//     - `/= 4`
//     - `%= 3`

public class AssignmentOp {

    public static void assignmentop() {
        int num1 = 20;
        num1 += 5;
        System.out.println("After adding 5, result is:" + num1);
        num1 -= 3;
        System.out.println("After subtractiong 3, result is:" + num1);
        num1 *= 2;
        System.out.println("After mutliplying by 2, result is:" + num1);
        num1 /= 4;
        System.out.println("After dividing by 4 , result is:" + num1);
        num1 %= 3;
        System.out.println("After modulus of 3 , result is:" + num1);
    }

}
