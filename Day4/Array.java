class Array{
    public static void main(String []args){
        // int arr[]={1,2,3,4,5,0};
        // int val=11;
        // for(int i=arr.length-1;i>0;i--){
        //     arr[i]=arr[i-1];

        // }
        // arr[0]=val;
        int arr[]={1,2,3,4,6,0};
        int pos=2;
        int arr1[]=new int[arr.length+1];

        for (int j=0;j<arr.length;j++){
            if(j<2){
                arr1[j]=arr[j];
            }
            else if(j==2){
                
                
                arr1[j]=27;
            }
            else{
                arr1[j]=arr[j+1];
            }
        }
        for (int i=0; i<arr1.length;i++){
            System.out.println(arr1[i]);
        }
    }
}