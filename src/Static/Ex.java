package Static;


class Static {

    static int a;

    static {
        a = 10;
        System.out.println("static block executed " + a);
    }

    {
        System.out.println("instance block");
    }

    int show(){
        int b = 11;
        System.out.println("instance method");
        return b;
    }

    static void test(){
        System.out.println("static method");
    }

}

public class Ex {
    public static void main(String[] args) {

        Static.test();

        Static obj = new Static();
        obj.show();



    }
}
