package Kunal_Youtube.Arrays.Binary_Search;

public class Binary_search {
    public static void main(String[] args) {
        int arr[] = {1,3,4,5,67,89,567,2134};
        int start = 0;
        int end = arr.length - 1;
        int target = 234;
        boolean found = false;

        while(start<=end){
            int mid = start+(end-start)/2;
            if(target <arr[mid]){
                end = mid-1;
            }
            else if(target> arr[mid]){
                start = mid+1;
            }
            else{
                System.out.println("Element found at index: "+mid);
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println(-1);
        }
    }
}
