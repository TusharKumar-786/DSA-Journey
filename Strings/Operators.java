package Kunal_Youtube.Strings;

import java.util.ArrayList;

public class Operators {
    public static void main(String[] args) {
        System.out.println('a' + 'b');
        System.out.println("a"+ "b");
        System.out.println((char) ('a'+3));

        System.out.println("a" + 1);

        // Integer will be converted to Integer that will call toString()

        System.out.println("Ram" +new ArrayList<>());
        System.out.println("Tushar" + new Integer(56));
        String ans = new Integer(56) + ""+ new ArrayList<>();
        System.out.println(ans);
    }
}
