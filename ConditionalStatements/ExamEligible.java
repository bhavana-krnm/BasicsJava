package ConditionalStatements;

import java.util.Scanner;

public class ExamEligible {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter attendance:");
        int attendance=sc.nextInt();
        if(attendance>=75){
            System.out.println("Eligible for an exam");
        }
        else{
            System.out.println("Not eligible for an exam");
        }
    }
}
