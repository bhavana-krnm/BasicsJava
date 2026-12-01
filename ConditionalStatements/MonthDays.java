package ConditionalStatements;

import java.util.Scanner;

class MonthDays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Month Number: ");
        int month = sc.nextInt();

        if (month == 2)
            System.out.println("28/29 Days");
        else if (month == 4 || month == 6 || month == 9 || month == 11)
            System.out.println("30 Days");
        else if (month == 1 || month == 3 || month == 5 || month == 7 || month == 8 || month == 10 || month == 12)
            System.out.println("31 Days");
        else
            System.out.println("Invalid Month");
    }
}

