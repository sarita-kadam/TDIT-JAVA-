package Static;

//Static blocks are executed only once per class loader, no matter how many objects you create.

public class StaticBlocks {

    static int a;
    static int b;

    static           // static block
    {
        a = 20;
        b = 10;
    }

    public static void main(String[] args) {

        System.out.println("static block = " + a);
        System.out.println("static block = " + b);
    }
}
