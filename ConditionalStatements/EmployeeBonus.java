package ConditionalStatements;

import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();
        System.out.print("Enter Years of Experience: ");
        int exp = sc.nextInt();
        double bonus;
        if(exp>=10){
            bonus=salary*0.20;  //20% bonus
        }
        else if(exp>=5){
            bonus=salary*0.10;  //10% bonus
        }
        else{
            bonus=salary*0.05;  //5% bonus
        }
        System.out.println("Bonus="+bonus);
    }
}
