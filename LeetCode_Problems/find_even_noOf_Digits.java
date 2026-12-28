package Kunal_Youtube.LeetCode_Problems;

public class find_even_noOf_Digits {
    public static void main(String[] args) {
        int arr[] = {12,3,45,654,689,1};
        int count = 0;

        
        for(int i=0; i<arr.length; i++ ){
            int digit = 0;
            while(arr[i]>0){
                digit += 1;
                arr[i] /= 10;
            }
            if(digit %2 ==0){
                count += 1;
            }
        }
         System.out.println("Even Digits are "+ count);
    }
}
