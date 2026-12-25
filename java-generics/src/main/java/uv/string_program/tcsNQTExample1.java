package uv.string_program;



public class tcsNQTExample1 {
    public static void main(String[] args) {
        String ans="i javac loveee";
//        output =>
//        javac => 5
//        i=>1 love 4, javac => 5

        String[] s = ans.split(" ");

        int maxLen=0;
        String maxString="";

        for(int i=0;i<s.length;i++){
            if(s[i].length()>maxLen)
            {
                maxLen=s[i].length();
                maxString=s[i];
            }
        }

        System.out.println("Maximum length of word is = "+ maxString +" "+maxLen);
        for(String a:s){
            System.out.println(a+" "+a.length());
        }
    }
}
