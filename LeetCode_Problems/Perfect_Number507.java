package Kunal_Youtube.LeetCode_Problems;

public class Perfect_Number507 {
    public static boolean main(String[] args) {
        
        int num = 7;
        if(num <=1) return false;
        int ans = 0;
        for(int i=1; i<num; i++){
            if(num% i ==0){
                ans += i;
            }
        }
        return ans == num;
    }

}
