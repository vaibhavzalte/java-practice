package uv;
// generic with static

public class StaticPrg<T> {
//    static T a; // static variable cannot be generic type

    // it Override T
    static <T> void display(T a){
        System.out.println(a);
    }

    static <U> void display2(U b){
        System.out.println(b);
    }

    public static void main(String[] args) {
        StaticPrg<String> obj = new StaticPrg<>();
        StaticPrg.display("Hello");
    }
}
// Your display and display2 methods work because they are not using the class's <T>—they are declaring their own separate type parameter right before the return type:
