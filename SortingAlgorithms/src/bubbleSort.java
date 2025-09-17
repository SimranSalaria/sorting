public class bubbleSort {
    static void bubbleSortTheArr(int []arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {  // number of passes
            boolean flag=false;//to reduce the number of swaps more optimized code
            for (int j = 0; j < n - i - 1; j++) {  // to traverse the inner elements
                if (arr[j] > arr[j + 1]) {
                    //swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    flag=true;
                }
            }
            if(!flag) return;
        }
    }
    public static void main(String[] args) {
        int arr[]={8,3,6,2,7,11};
        System.out.println("Array before sorting");
        for(int value:arr){
            System.out.print(value+" ");
        }
        bubbleSortTheArr(arr);
        System.out.println();
        System.out.println("Array after sorting :");
        for(int value:arr){
            System.out.print(value+" ");
        }
    }
}
