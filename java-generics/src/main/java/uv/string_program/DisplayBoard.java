package uv.string_program;

import java.util.Arrays;

public class DisplayBoard {
    public static void main(String[] args) {
        int arr [] = new int[]{1,2,3,4,5};
        int ans[] = new int[arr.length];
        int r=2;

        for(int i=0;i< arr.length;i++)
        {
            int k=i+r;
            if(k>=arr.length)
            {
               k= k%arr.length;
            }
            ans[k]=arr[i];
        }
        System.out.println(Arrays.toString(ans));
    }
}
