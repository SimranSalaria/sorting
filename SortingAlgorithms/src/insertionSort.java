public class insertionSort {
    static void insertionSortTheArray(int arr[]){
        int n= arr.length;
        for(int i=1;i<n;i++){
            int j=i;
            while(j>0 && arr[j]<arr[j-1] ){
                //swap
                int temp=arr[j-1];
                arr[j-1]=arr[j];
                arr[j]=temp;
                j--;
            }
        }
    }
    public static void main(String[] args) {
        int arr[]={9,6,1,8,2,14};
        insertionSortTheArray(arr);
        for(int ans:arr){
            System.out.print(ans+" ");
        }
    }
}
