package string_ques;

public class TrimMethod {
    public static void main(String[] args) {

        String s1 ="   hello";
        String s2 ="hello   ";
        String s3 ="   hello   ";
        String s4 = "he  llo";
        System.out.println(s1.trim());
        System.out.println(s2.trim());
        System.out.println(s3.trim());
        System.out.println(s4.trim());
/*
trim0 removes the leading and
trailing spaces but it does not
remove the space in between.
 */

    }
}
