package ConditionalStatements;

import java.util.Scanner;

public class MiddleValue {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter num1:");
        int a=sc.nextInt();
        System.out.println("Enter num2:");
        int b=sc.nextInt();
        System.out.println("Enter num3:");
        int c=sc.nextInt();
        if(a>b&&a>c||a<b&&a<c){
            System.out.println("Middle num = "+a);
        }
        else if(b>a&&b>c||b<a&&b<c){
            System.out.println("Middle num = "+b);
        }
        else{
            System.out.println("Middle num = "+c);
        }
    }
}
