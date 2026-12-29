package Kunal_Youtube.Sorting;
import java.util.Arrays;

public class Bubble_Sort {
    static void bubble_sort(int[] arr){
        boolean swapped;
        int len = arr.length;
        for(int i=0; i<len; i++){
            swapped = false;
            for(int j=1; j<len-i; j++ ){
                if(arr[j-1]>arr[j]){
                    int temp =arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1]= temp;
                    swapped = true;
                }
            }
            if(!swapped){
                break;
            }
        }
        }
    public static void main(String[] args) {
        int arr[] = {3,1,2,5,4};
        bubble_sort(arr);
        System.out.println(Arrays.toString(arr));
    }
}
