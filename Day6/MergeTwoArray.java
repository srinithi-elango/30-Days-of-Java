public class MergeTwoArray {
    public static void main(String[] args) {
        int arr1[]={1,3,5};
        int arr2[]={2,4,6};
        int n=arr1.length;
        int m=arr2.length;
        int result[]= new int[n+m];
        for (int i=0,i<arr1.length;i++){
            result+=arr1[i];
        }
        for(int i=arr1.length-1;i<arr2.length;i++){
            result+=arr2[i];
        }

    }
}
