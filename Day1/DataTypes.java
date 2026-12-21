package Day1;

// Topic 4: user input and data types in java

import java.util.Scanner;
public class DataTypes {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        //primitive data types in java

        //byte
        /* bits - 1 
        range is (-128 to 127)*/


        System.out.println("Byte:");
        byte a= scan.nextByte();

        //short
        /* bits - 2
        range is (-32768 to 32767) */


        System.out.println("Short:");
        short b= scan.nextShort();

        //int
        /* bits - 32
        range is (-2,147,483,648 to 2,147,483,647) */


        System.out.println("int:");
        int c= scan.nextInt();

        //long
        /* bits - 64
         */


        System.out.println("long:");
        long d= scan.nextLong();

        //float
        /* bits - 32
        range is 6 to 7 decimals */


        System.out.println("float:");
        float e= scan.nextFloat();

        //double
        /* bits - 64
        range is 15 to 16 decimals */


        System.out.println("double :");
        double f= scan.nextDouble();

        //char
        /* bits - 16 */


        System.out.println("char:");
        char g= scan.next().charAt(0);

        //boolean


        System.out.println("boolean:");
        boolean h= scan.nextBoolean();


        //non primitive datatype


        //string

        System.out.println("string:");
        String i= scan.next();

        System.out.println("\n--- OUTPUT ---");
        System.out.println("Byte: " + a);
        System.out.println("Short: " + b);
        System.out.println("int: " + c);
        System.out.println("long: " + d);
        System.out.println("float: " + e);
        System.out.println("double: " + f);
        System.out.println("char: " + g);
        System.out.println("boolean: " + h);
        System.out.println("String: " + i);

        scan.close();

    }
}
