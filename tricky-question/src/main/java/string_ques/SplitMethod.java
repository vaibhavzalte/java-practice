package string_ques;

import java.util.Arrays;

public class SplitMethod {
    public static void main(String[] args) {
       String str ="ac";
        String[] arr = str.split(",");
        System.out.println(Arrays.toString(arr));

        String str2 ="a,c";
        String[] arr2 = str2.split(",");
        System.out.println(Arrays.toString(arr2));

        String str3 ="ac";
        String[] arr3 = str3.split(".");
        System.out.println(Arrays.toString(arr3));

        String str4 ="a.b.c";
        String[] arr4 = str4.split(".");
        System.out.println(Arrays.toString(arr4));

        String str5 ="a.b.c";
        String[] arr5 = str5.split("\\.");
        System.out.println(Arrays.toString(arr5));

    }
}
