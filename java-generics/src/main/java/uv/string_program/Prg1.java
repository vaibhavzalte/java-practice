package uv.string_program;

public class Prg1 {
    public static void main(String[] args) {
        System.out.println(reverseWord("I Love Java"));
    }

    private static String reverseWord(String str) {
        String[] strings = str.split(" ");
        StringBuilder ans =new StringBuilder();
        for(String s:strings)
        {
            ans.append(reverseWhole(s));
            ans.append(" ");
        }
        return ans.toString();
    }

    private static String reverseWhole(String s) {

        return new StringBuilder(s).reverse().toString();
    }
}
