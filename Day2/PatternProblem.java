
import java.util.Scanner;

  

public class PatternProblem {
    public static void main(String[] args) {
        Scanner scan= new Scanner(System.in);
        System.out.println("Enter a number for square pattern");
        
        int n=scan.nextInt();
        for (int i=1;i<=n;i++){
            for(int j=1;j<=n;j++){
                System.out.print("*");

            }
            System.out.println();
        }
        System.out.println("Enter a number for square pattern where each row represents a row number");
        System.out.println("Enter row: ");
        int o=scan.nextInt();
        System.out.println("Enter col: ");
        int p=scan.nextInt();
        for (int i=1;i<=o;i++){
            for(int j=1;j<=p;j++){
                System.out.print(i);

            }
            System.out.println();
        }
        System.out.println("Enter a number for square pattern where each represents a number");
        System.out.println("Enter row: ");
        int e=scan.nextInt();
        System.out.println("Enter col: ");
        int d=scan.nextInt();
        int s=1;
        for (int i=1;i<=e;i++){
            for(int j=1;j<=d;j++){
                System.out.print(s+" ");
                s++;

            }
            System.out.println();
        }
        
        for (int i=1;i<=4;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*"+" ");
                

            }
            System.out.println();
        }
        int w=1;
        for (int i=1;i<=4;i++){
            for(int j=1;j<=i;j++){
                System.out.print(w+" ");
                w++;              

            }
            System.out.println();
        }
        
        for (int i=1;i<=4;i++){
            for(int j=1;j<=i;j++){
                System.out.print(i+" ");
                              

            }
            System.out.println();
        }
         for (int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);

            }
            System.out.println();
        }
        for(int i=1;i<=4;i++){
            for(int j=1;j<=i;j++){
                int k=i+j;
                if(k%2==0){
                    System.out.print("1"+" ");
                }
                else{
                    System.err.print("0"+" ");
                }
            }
            System.out.println();
        }
        for (int i = 1; i <= 10; i++) {
            for(int j=1; j<=10;j++){
                if(i==1||i==10||j==1||j==10){
                    System.out.print("*"+" ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        int fact=1;
        for(int i=1;i<=n;i++){
            fact*=i;
            for(int j=1;j<=i;j++){
                
                System.out.print(fact+" ");

            }
            System.out.println();
        }
        

        
    }
    
}
