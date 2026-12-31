package Kunal_Youtube.Strings;

public class Performance {
    static void simple_approach(){
        String series = "";
        for(int i=0; i<26; i++){
            char ch = (char) ('a'+i);
            series += ch;
        }

        System.out.println("It's a Simple Approach: "+series);
    }

    static void StrBuilder(){
        StringBuilder builder = new StringBuilder();
        for(int i=0; i<26; i++){
            char ch = (char)('a'+i);
            builder.append(ch);
        }
        System.out.println("String Builder Approach: "+ builder.toString());
    }
    public static void main(String[] args) {
        simple_approach();
        StrBuilder();
    }
}
