/**
 * Recursion
 */
public class Recursion {
    //printing 1 to 5 using recursion
    
    
    
    static void count(int n){
        if(n==0){
            return;
        }
        else{
            count(n-1);
        }
        System.out.println(n+" ");
    }
    //printing 10 to 1 using recursion
    
     
     static void m(int o){
        if(o>=11){            
            return;          
        }
        else{           
            m(o+1);
        }
        System.out.println(o+" ");
    }
    //factorial using recursion

    static int rec(int x)
    {
        if(x==1){
            return x;
        }
        else{
            return x*rec(x-1);
        }
    }
    //fibonacci series
   
     static  int fibo (int e){
        if(e==0){
            return 0;

        }
        else if(e==1){
            return 1;
        }
        else{
            return fibo(e-1)+fibo(e-2);
            
        }
    }


    public static void main(String[] args) {
        System.out.println("printing 1 to 5 using recursion");
       count(5);
       System.out.println("printing 10 to 1 using recursion");
        m(1);
        System.out.println("factorial of 5 using recursion");
    System.out.println(rec(5));
    System.out.println("fibonacci series of 5 using recursion");
    int e=5;
    for(int i=0;i<=e;i++){
        System.out.print(fibo(i)+" ");
    }

        
    }
}