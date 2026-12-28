package Kunal_Youtube.Arrays.Binary_Search;

public class OrderAgnosticBS {
    public static void main(String[] args) {

        //int arr[] = {1,3,4,5,67,89,567,2134}; // Ascending Order
        int arr[] = {2134,576,89,67,5,4,3,2,1}; //Descending Order
        int target = 4;
        int ans = orderAgnosticBS(arr, target);
        System.out.println(ans);
    }
    static int orderAgnosticBS(int[] arr, int target){
        int start = 0;
        int end = arr.length - 1;

        boolean isAsc = arr[start]< arr[end];

        while(start<=end){
            int mid = start+(end-start)/2;

            if(arr[mid]== target){
                return mid;
            }

            if(isAsc){
                 if(target <arr[mid]){
                end = mid-1;
            }
                else{
                    start = mid+1;
                }
            }
           else{
             if(target >arr[mid]){
                end = mid-1;
            }
            else{
                start = mid+1;
            }
           }
        }
        return -1;
    }
}
