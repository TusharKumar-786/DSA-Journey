package Kunal_Youtube.Recursion;

public class Basics_Recursion {

    static void Recursion(int n){
        if (n == 5){
            return;
        }
        System.out.println(n);
        // ? It's Tail Recursion
        Recursion(n+1);
    }

    // ! Fibonacci Question Solved
    static int Fibonacci_No(int n){
        if( n== 0 || n==1){
            return n;
        }
        return Fibonacci_No(n-1) + Fibonacci_No(n-2);
    }
    public static void main(String[] args) {
        System.out.println(Fibonacci_No(6));

    }
}
