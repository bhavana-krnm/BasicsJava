package ConditionalStatements;

import java.util.Scanner;

public class NumOfDigits {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter num:");
        int n=sc.nextInt();
        if(n>=10&&n<=99){
            System.out.println(n+" is a two digit number");
        }
        else if(n>=100&&n<=999){
            System.out.println(n+" is a three digit number");
        }
        else{
            System.out.println(n+" is a more-than-three-digit number");
        }
    }
}
