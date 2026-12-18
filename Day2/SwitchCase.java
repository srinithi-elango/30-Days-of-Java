import java.util.Scanner;   

class SwitchCase{
    public static void main(String[] args) {
        // Topic 6: swicth case
        
        

        System.out.println("enter two numbers");
        Scanner scan = new Scanner(System.in);
        int num1= scan.nextInt();
        int num2= scan.nextInt();
        System.out.println("enter operator");

        String operator=scan.nextLine();
        switch(operator){
            case "+":
                System.out.println(num1+num2);
                break;

            
            case "-":
                System.out.println(num1-num2);
                break;
            
            case "*":
                System.out.println(num1*num2);
                break;

            case "/":
                System.out.println(num1/num2);
                break;

            default:
                System.out.println("invalid operrator");
                break;
        }

        }
    }
