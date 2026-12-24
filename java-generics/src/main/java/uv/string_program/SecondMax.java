package uv.string_program;

public class SecondMax {
    public static void main(String[] args) {
        int [] arr=new int[]{-5,-4,-2};
        System.out.println(secondMax(arr));
    }

    private static int secondMax(int[] arr) {
        int max2=Integer.MIN_VALUE;
        int max1=Integer.MIN_VALUE;
        for(int i:arr)
        {
            if(i>=max1)
            {
               int t=max1;
               max1=i;
               if(t>max2)
               {
                   max2=t;
               }
            }
            else if(i>max2)
            {
                max2=i;
            }
        }
        return max2;
    }
}
