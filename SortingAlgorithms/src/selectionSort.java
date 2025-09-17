public class selectionSort {
    static void selectionSortTheArray(int arr[]) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) { //outer loop for number of passes
            int minValue = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minValue]) {
                    minValue = j;
                }
            }
            //swap
            int temp = arr[i];
            arr[i] = arr[minValue];
            arr[minValue] = temp;
        }
    }
    public static void main(String[] args) {
        int arr[]={3,8,4,9,10,6};
        selectionSortTheArray(arr);
        for(int value:arr){
            System.out.print(value+" ");
        }
    }
}
