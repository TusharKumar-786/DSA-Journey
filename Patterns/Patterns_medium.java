package Kunal_Youtube.Patterns;

public class Patterns_medium {
    static void Invertible_Pattern(int n){
        for(int row=1; row < 2*n; row++){
            int totalCols = row > n? 2 * n - row : row;
            for(int col=1; col <= totalCols; col++){
                System.out.print(col + " ");
            }
            System.out.println();
        }        
    }

    static void Pyramid_Pattern(int n){
        for(int row=1; row <= n; row++){
            for(int space = 0; space< n-row; space++){
                System.out.print(" ");
            }
            for(int col=row; col >= 1; col--){
                System.out.print(col+"");
            }
            for(int col=2; col<=row; col++){
                System.out.print(col +"");
            }
            System.out.println();
        }        
    }

    static void Pattern(int n){
        for(int row=0; row < 2*n; row++){
            int totalCols = row > n? 2 * n - row : row;

            int noOfSpaces = n- totalCols;
            for(int s=0; s< noOfSpaces; s++){
                System.out.print(" ");
            }
            for(int col=0; col < totalCols; col++){
                System.out.print("* ");
            }
            System.out.println();
        }        
    }

    public static void main(String[] args) {
        int n = 5;
        Invertible_Pattern(n);
        System.out.println();
        Pyramid_Pattern(n);
        System.out.println();
        Pattern(n);
    }
    }
