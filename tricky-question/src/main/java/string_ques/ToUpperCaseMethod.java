package string_ques;

public class ToUpperCaseMethod {
    public static void main(String[] args) {
        String str = "abc";
        str.toUpperCase();
        System.out.println(str); // bcz string is immutable

        String str2 ="abc";
        System.out.println(str2.toUpperCase());
    }
}
