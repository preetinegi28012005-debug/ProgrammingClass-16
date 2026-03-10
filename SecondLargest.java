class SecondLargest {

    public static void main(String[] args) {
        int arr[] ={-1,-2,-4,-2,-6};
        int max=arr[0];
        int smax=Integer.MIN_VALUE;
        
        for(int i=0; i<arr.length; i++){
            if(arr[i]>max){
                smax=max;
                max=arr[i];
            }
            else if(arr[i]>smax && arr[i]<max){
                smax=arr[i];
            }
            else if(arr.length==1 || smax==max){
                System.out.println("-1");
            }
        }
        System.out.println(smax);
    }
    
}