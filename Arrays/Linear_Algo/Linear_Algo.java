package Kunal_Youtube.Arrays.Linear_Algo;

public class Linear_Algo {
    public static void main(String[] args) {
        int arr[] = {23,3,1,3,5};
        boolean found = false;
        int key = 5;
        for(int i=0; i<arr.length; i++){
            if(arr[i]== key){
                System.out.println("Element Found at "+ i +" index");
                found = true;
                break;
            }
        }
        if(!found){
            System.out.println("Element Doesn't Exist in Array");
        }
}
}
