import java.util.Arrays;
public class LargestAndSmallestElement {
    // static void Largest(int arr[]){
    //     int large=arr[0];
    //     for (int i=0;i<arr.length;i++){
    //         if(large<arr[i]){
    //             large=arr[i];
    //         }

    //     }
    //     System.out.println("Largest element :"+large);
    // }
    // static void Smallest(int arr[]){
    //     int small=arr[0];
    //     for (int i=0;i<arr.length;i++){
    //         if(small>arr[i]){
    //             small=arr[i];
    //         }

    //     }
    //     System.out.println("Smallest element :"+small);
    // }
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8};
        Arrays.sort(arr);
        System.out.println(arr[arr.length-1]);
        System.out.println(arr[0]);
        // Largest(arr);
        // Smallest(arr);
        
        
    }
    
}
