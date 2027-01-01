package Kunal_Youtube.Recursion;

public class Binary_Search_Recursion {
    public static void main(String[] args) {
        int[] arr = {2,4,7,9,87,345,509};
        int target = 509;
        int s = 0;
        int e = arr.length - 1;

        System.out.println(Binary_Search(arr, target, s, e));
    }
     static int Binary_Search(int[] arr, int target, int s, int e){
        if(s > e){
            return -1;
        }
        int mid = s+ (e - s) / 2;
        if(arr[mid] == target){
            return mid;
        }
        if(target < arr[mid]){
            return Binary_Search(arr, target, s, mid - 1);
        }
        return Binary_Search(arr, target, mid + 1, e);
     }
}

