package Kunal_Youtube.Strings;

public class Basics {
    public static void main(String[] args) {
        String a = "Ram";
        String b ="Ram";
        System.out.println(a==b);

        // * Its Comparator
        String name1 = new String("Tushar");
        String name2 = new String("Tushar");
        System.out.println(name1 == name2);

        // ? Its Method
        System.out.println(name1.equals(name2));

        // ! PrettyPrinting
        float digit = 453.44343f;
        //System.out.printf("Formatted number is %.2f", digit);
        System.out.printf("Hello my Name is %s and I am %s", "Tushar", "Software Developer");
    }
}
