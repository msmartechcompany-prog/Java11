// . **Exam Result Calculator**

//     Accept marks in three subjects. Calculate total and average marks. Also display whether the student has scored above 40 in every subject using logical operators.
import java.util.Scanner;

public class ExamCalc {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int i;
        double total = 0;
        for (i = 0; i < 3; i++) {
            System.out.println("Enter the name of three Subjects:");
            String subjectName = input.next();
            System.out.println("Subject name is:" + subjectName);
            System.out.println("ENter the marks obtained in three subject also:");
            double marks = input.nextDouble();
            System.out.println("Marks is each subject is:" + marks);

            if (marks > 40) {
                System.out.println("\nMarks is above 40 in" + subjectName);
            } else {
                System.out.println("\nMarks is less than 40 in" + subjectName);
            }
            total += marks;

        }
        System.out.println("Total marks is:" + total);
        double avgMarks = total / 3;
        System.out.println("Avg marks is:" + avgMarks);
    }
}
