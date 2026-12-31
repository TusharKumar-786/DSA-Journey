package Kunal_Youtube.LeetCode_Problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Find_All_Duplicates_Array442 {

    public static List<Integer> FindAllDuplicates(int[] arr){
        int i = 0;
        while(i<arr.length){
            int corrIdx = arr[i] -1;
            if(arr[i] != arr[corrIdx]){
                int temp = arr[i];
                arr[i] = arr[corrIdx];
                arr[corrIdx] = temp;
            }
            else{
                i++;
            }
        }
        List<Integer> ans = new ArrayList<>();
        for(int idx=0; idx<arr.length; idx++){
            if(arr[idx] != idx+1){
                ans.add(arr[idx]);
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] arr= {4,3,2,7,8,2,3,1};
        int[] ans = null;
        System.out.println(FindAllDuplicates(ans));
    }
}
