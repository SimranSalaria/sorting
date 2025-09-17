//given an array of names of the fruits:you have to rearrange them in the order of lexicographical order(selection sort)
public class practiceQues2 {
    static void sortFruits(String arr[]){
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            int minValue=i;
            for(int j=i+1;j<n;j++){
                if(arr[j].compareTo(arr[minValue])<0){
                    minValue=j;
                }
            }
            //swap
            String temp=arr[i];
            arr[i]=arr[minValue];
            arr[minValue]=temp;
        }

    }
    public static void main(String[] args) {
        String arr[]={"papaya","lime","watermelon","apple","mango","kiwi"};
        sortFruits(arr);
        for(String ans:arr){
            System.out.print(ans+" ");
        }
    }

}
