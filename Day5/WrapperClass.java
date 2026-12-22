
import java.util.Scanner;

class WrapperClass{
    public static void main(String[] args) {
        // create arraylist and print it in three ways

        //take user input and print the array
        int arr[]=new int[6];
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the elements of the array");
        for (int i=0;i<arr.length;i++){
            arr[i]=scan.nextInt();

        }
        System.out.println("Elements of the array\n");
        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println("\nElements of the array at even index\n");
        for (int i=0;i<arr.length;i+=2){
            System.out.print(arr[i]+" ");
        }
        System.out.println("\nElements of the array at odd index\n");
        for (int i=1;i<arr.length;i+=2){
            System.out.print(arr[i]+" ");
        }
        System.out.println("\nElements of the array in reverse\n");
        for (int i=arr.length-1;i>=0;i--){
            System.out.print(arr[i]+" ");
        }
        int sum=0;
        for (int i=0;i<arr.length;i++){
            sum+=arr[i];
        }
        System.out.println("\nSum of the array: "+sum);
    }
}