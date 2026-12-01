// **Gross and Net Salary**

//     Accept basic salary. Calculate:
//     - HRA = 20% of basic salary
//     - DA = 15% of basic salary
//     - Tax = 10% of basic salary
//     - Gross salary
//     - Net salary
import java.util.Scanner;
public  class SalaryCalc{
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        System.out.println("Enter your basic Salary:");
        double basicSalary=input.nextDouble();
        double hRA=(20/100)*basicSalary;
        double dA=(15/100)*basicSalary;
        double tax=(10/100)*basicSalary;
        double grossSalary=basicSalary+hRA+dA;
        System.out.println("Gross Salary is:"+grossSalary);
        double netSalary=grossSalary-tax;
        System.out.println("Net Salary is:"+netSalary);
input.close();
    }
}