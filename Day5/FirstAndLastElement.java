public class FirstAndLastElement {
    static void linear(int target){
        int arr[]={2,4,2,8,9,2,3};
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                System.out.println("First position of the target "+target+" is "+i);
                break;
            }
        }
        int last=0;
        for (int i=0;i<arr.length;i++){
            if(arr[i]==target){
                last =i;

            }
        }
        System.out.println("Last position of the target "+target+" is "+last);


    }
    public static void main(String[] args) {
        
        linear(2);
    }
    
}
