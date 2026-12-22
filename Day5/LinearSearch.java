

class LinearSearch{
    static void Linear(int target){
    int arr[]={5,3,8,9,7,1,3};
    int p=1;
    for (int i=0;i<arr.length;i++){
        if(arr[i]==target){
            System.out.println("Element found ");
            p=0;
            break;
            
        }
        
    }
    if (p==1){
        System.out.println("Element not found");

    }
    
    
        


}
    public static void main(String[] args) {
        
        Linear(7);
        
    }
}