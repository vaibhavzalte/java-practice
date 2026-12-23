package uv;

public class Prg1 {

    public static  <T> T getData(T data){
        return data;
    }

    public static  <T,U> void printMultipleType(T data, U u){
        System.out.println(data);
        System.out.println(u);
    }

    public static  <T> void getList(T[] data){
        for(T t:data)
            System.out.println(t);
    }

    public static void main(String[] args) {
        System.out.println(getData("Hello"));
        System.out.println(getData(100));

        Prg1.<String,Integer>printMultipleType("Hello", 100);

        getList(new String[]{"Hello", "World"});
    }
}
