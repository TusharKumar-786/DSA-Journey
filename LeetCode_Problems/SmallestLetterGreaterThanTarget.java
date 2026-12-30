package Kunal_Youtube.LeetCode_Problems;

public class SmallestLetterGreaterThanTarget {
    public static void main(String[] args) {
        char[] letters = {'c', 'f', 'j'};
        char target = 'a';
        int start = 0;
        int end = letters.length - 1;
        boolean found = false;

        while(start<=end){
            int mid = start+(end-start)/2;
            if(letters[mid]> target){
                end = mid-1;
            }
            else{
                start = mid+1;
            }
        }
        System.out.println(letters[start % letters.length]);
    }
}
