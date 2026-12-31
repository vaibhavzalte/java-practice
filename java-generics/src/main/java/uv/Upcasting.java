package uv;
class Super {
    int a=1;
    int b=2;
    protected int c=3;
    private int d=4;

    public void sayhello(){
        System.out.println("hi form Super");
    }
    public void memo(){
        System.out.println("memo Super");
    }
    private void aprivate(){
        System.out.println("aprivate");
    }
}
class Sub extends Super {
    int a=11;
    int c=22;
//    protected int c=33; Variable 'c' is already defined in the scope

//    Notes1: we can not reduce visibility by changing access modifier but we can increase it (protected -> public) and its because it will clashes upcasting
//    @Override
//    protected void sayhello(){
//        System.out.println("hi form A");
//    }

    @Override
    public void sayhello(){
        System.out.println("hi form Sub");
    }

    private void aprivate(){
        System.out.println("aprivate sub");
    }
    public void myName(){
        System.out.println("my name sub");
    }
}

public class Upcasting {
    public static void main(String[] args) {
        Super o =new Sub();
        System.out.println(o.a);  // Object reference decides data member (Super)
        System.out.println(o.b);
        System.out.println(o.c);
        o.sayhello();  // override stuff of sub
        o.memo(); // accessible

    }
}


