package Kunal_Youtube.LeetCode_Problems;

public class Count_Primes204 {
    static int countPrimes(int n) {
        if(n <=1){
            return 0;
        }
        int count = 0;
        for(int i=2; i<n; i++){
            boolean isPrime = true;
            for(int j=2; j <= Math.sqrt(i); j++){
                if(i%j==0){
                    isPrime = false;
                    break;
                }
            }
            if(isPrime == true){
                count++;
            }
        }
        return count;        
    }
    public static void main(String[] args) {
        int n = 1;
        System.out.println(countPrimes(n));
    }
}
