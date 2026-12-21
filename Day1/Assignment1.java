package Day1;

import java.util.Scanner;

public class Assignment1 {
    public static void main(String[] args) {

        //A program to take two user input as long data type find the sum and average
        System.out.println("A program to take two user input as long data type find the sum and average");

        Scanner scan = new Scanner(System.in);

        System.out.println("Enter first number:");
        long num1 = scan.nextLong();

        System.out.println("Enter second number:");
        long num2 = scan.nextLong();

        long tot = num1 + num2;
        double avg = tot / 2.0;

        System.out.println("total: " + tot);
        System.out.println("average: " + avg);


        //Program to swap two values using temporary variable
        System.out.println("\n\nProgram to swap two values using temporary variable\n\n");

        int A = 5;
        int B = 10;

        System.out.println("before swapping : \nA: " + A + "\nB: " + B);

        int temp = A;
        A = B;
        B = temp;

        System.out.println("after swapping : \nA: " + A + "\nB: " + B);


        //Program to swap two values without using temporary variable
        System.out.println("Program to swap two values without using temporary variable\n\n");

        int X = 3;
        int Y = 9;

        System.out.println("before swapping : \nX: " + X + "\nY: " + Y);

        X = X + Y;
        Y = X - Y;
        X = X - Y;

        System.out.println("after swapping : \nX: " + X + "\nY: " + Y);


        //Write a program to take three user input integer and check for valid triangle or not
        System.out.println("program to take three user input integer and check for valid triangle or not\n\n");

        System.out.println("Enter three sides of the triangle:");
        int a = scan.nextInt();
        int b = scan.nextInt();
        int c = scan.nextInt();

        if (a > 0 && b > 0 && c > 0 && a + b > c && b + c > a && a + c > b) {
            System.out.println("It is a triangle");
        }
        else {
            System.out.println("It is not a triangle");
        }


        //Program to find the sum of digits and the number of digits
        System.out.println("Program to find the sum of digits and the number of digits");

        System.out.println("Enter an integer:");
        int e = scan.nextInt();

        String str = String.valueOf(Math.abs((long)e));

        int p = 0;

        for (int i = 0; i < str.length(); i++) {
            p += 1;
        }

        System.out.println("count of the digits: " + p);

        int l = 0;

        for (int k = 0; k < str.length(); k++) {
            int u = str.charAt(k) - '0';
            l += u;
        }

        System.out.println("sum of the digits: " + l);


        //Take user input as integer and convert it into Fahrenheit
        System.out.println("Take user input as integer and convert it into Fahrenheit");

        System.out.println("Enter temperature in Celsius:");
        int s = scan.nextInt();

        double f = ((9.0 / 5.0) * s) + 32;

        System.out.println("Fahrenheit: " + f);


        //Program to build a time converter  seconds are given. We need to convert it into hours and minutes
        System.out.println("Program to build a time converter  seconds are given. We need to convert it into hours and minutes");

        System.out.println("Enter time in seconds:");
        int timeinsec = scan.nextInt();

        int hour = timeinsec / 3600;
        int min = (timeinsec - (hour * 3600)) / 60;

        System.out.println("hours: " + hour + "\nminutes: " + min);

        scan.close();
    }
}
