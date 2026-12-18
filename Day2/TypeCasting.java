import java.util.Scanner;  


class TypeCasting{
    public static void main(String[] args) {
        //Topic 7: type casting

        //type casting -implicit (small to big)
        Scanner scan = new Scanner("System.in");
        System.out.println("type casting -implicit (small to big)");
        System.out.println("Enter marks of 3 subjects :\n");
        int a= scan.nextInt();
        int b= scan.nextInt();
        int c= scan.nextInt();
        double tot= a+b+c;
        System.out.println("total: "+tot);
        
        System.out.println("average: "+(tot/3));



        //type casting -explicit (big to small)

        System.out.println("type casting -explicit (big to small)");
        System.out.println("Enter marks of 3 subjects :\n");
        int d= scan.nextInt();
        int e= scan.nextInt();
        int f= scan.nextInt();
        int t=d+e+f;
        int av=t/3;
        double aver=(double) av;
        System.out.println("total: "+t);
        System.out.println("average: "+aver);





        



    }
}