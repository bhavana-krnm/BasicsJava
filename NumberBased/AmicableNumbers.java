package NumberBased;

import java.util.Scanner;

public class AmicableNumbers{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a=sc.nextInt();

        System.out.print("Enter second number: ");
        int b=sc.nextInt();

        int sum1=0;
        int sum2=0;

        for(int i=1;i<a;i++){
            if(a%i==0){
                sum1=sum1+i;
            }
        }

        for(int i=1;i<b;i++){
            if(b%i==0){
                sum2=sum2+i;
            }
        }

        if(sum1==b&&sum2==a&&a!=b){
            System.out.println("Amicable Numbers");
        }
        else{
            System.out.println("Not Amicable Numbers");
        }
    }
}