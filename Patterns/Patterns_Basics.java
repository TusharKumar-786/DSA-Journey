package Kunal_Youtube.Patterns;

public class Patterns_Basics {

    static void Square_Pattern(int n){
        for(int row=1; row <= n; row++){
            for(int col=1; col <= n; col++){
                System.out.print("# ");
            }
            System.out.println();
        }        
    }

    static void Triangle_Pattern(int n){
        for(int row=1; row <= n; row++){
            for(int col=1; col <= row; col++){
                System.out.print("# ");
            }
            System.out.println();
        }        
    }
    
    static void Reverse_Triangle_Pattern(int n){
        for(int row=1; row <= n; row++){
            for(int col=1; col <= n-row+1; col++){
                System.out.print("# ");
            }
            System.out.println();
        }        
    }
    
    static void Number_Triangle_Pattern(int n){
        for(int row=1; row <= n; row++){
            for(int col=1; col <= row; col++){
                System.out.print(col+" ");
            }
            System.out.println();
        }        
    }
    public static void main(String[] args) {
        Triangle_Pattern(4);
        System.out.println();
        Square_Pattern(5);
        System.out.println();
        Reverse_Triangle_Pattern(4);
        System.out.println();
        Number_Triangle_Pattern(5);
    }
}
