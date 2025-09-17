public class practiceQues1 {
    //move all the zeroes at end without changing the order of the nonzero elements
    static void moveAllZeroesToEnd(int arr[]){
        int n= arr.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                if( arr[j]==0 && arr[j+1]!=0){
                    //swap
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
    }
    public static void main(String[] args) {
        int arr[]={2,0,4,0,8,0,3,5};
        moveAllZeroesToEnd(arr);
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
