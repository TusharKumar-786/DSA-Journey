package Kunal_Youtube.LeetCode_Problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Find_Disappeared_No_inArr448 {

    static List<Integer> findDisappearedNumbers(int[] arr){
        int i=0;
        while(i<arr.length){
            int correct  =arr[i] -1;
            if(arr[i] != arr[correct]){
                int temp = arr[i];
                arr[i] = arr[correct];
                arr[correct] = temp;
            }
            else{
                i++;
            }
        }
        List<Integer> missing = new ArrayList<>();
        for(int j=0; j<arr.length; j++){
            if(arr[j] != j+1){
                missing.add(j+1);
            }
        }
        return missing;
    }

    public static void main(String[] args) {
        int[] arr = {4,3,2,7,8,2,3,1};
        System.out.println(findDisappearedNumbers(arr));
    }
}
