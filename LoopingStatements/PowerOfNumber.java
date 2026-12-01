package LoopingStatements;

import java.util.Scanner;

public class PowerOfNumber{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter base: ");
        int base=sc.nextInt();

        System.out.print("Enter exponent: ");
        int exp=sc.nextInt();

        int power=1;

        for(int i=1;i<=exp;i++){
            power=power*base;
        }

        System.out.println("Power: "+power);
    }
}