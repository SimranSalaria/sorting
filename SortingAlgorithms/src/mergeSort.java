public class mergeSort {
    static void merge(int arr[],int start,int mid,int end){
        int merge[]=new int[end-start+1];
        int idx1=start;
        int idx2=mid+1;
        int j=0;
        while(idx1<=mid && idx2<=end){
            if(arr[idx1]<=arr[idx2]){
                merge[j++]=arr[idx1++];
            }else{
                merge[j++]=arr[idx2++];
            }
        }
        while(idx1<=mid){
            merge[j++]=arr[idx1++];
        }
        while(idx2<=end){
            merge[j++]=arr[idx2++];
        }
        for(int i=0; x=start;i<merge.length;i++,j++){
            arr[x]=merge[i];
        }
    }
    static void mergeSortArr(int arr[],int start,int end){
        if(start>=end) return;
        int mid=start+((end-start)/2);
        mergeSortArr(arr,start,mid);
        mergeSortArr(arr,mid+1,end);
        merge(arr,start,mid,end);
    }
    public static void main(String[] args) {
        int arr[]={2,7,3,10,34,8,1};
        mergeSortArr(arr,0,arr.length-1);
    }
}
