import java.util.Scanner; 


class ReverseSubarray{
    static void display(int arr[]){
        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        
    }
    static void swap(int arr[],int left,int right){
        while(left<right){
            int temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;
            left++;
            right--;
        }


    }
    
    public static void main(String[] args) {
        int arr[]={3,5,9,1,4,6};
        Scanner scan=new Scanner(System.in);
        int left=scan.nextInt();
        int right=scan.nextInt();
        display(arr);
        swap(arr,left,right);
        display(arr);
        scan.close();



    }
}