package Kunal_Youtube.Arrays.Linear_Algo.Questions;

public class SearchInRange {
    public static void main(String[] args) {

        int arr[] = {1, 3, 55, 3, -7, 6, 78, 5};

        int target = 1;
        int start = 1;
        int end = arr.length - 1;

        boolean value = false;

        for (int i = start; i <= end; i++) {

            if (arr[i] == target) {
                System.out.println("Element at " + i + " index");
                value = true;
                break;
            }
        }

        if (!value) {
            System.out.println("Not Found");
        }
    }
}