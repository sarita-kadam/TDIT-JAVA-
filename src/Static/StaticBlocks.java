package Static;

//A static block in Java is a block of code enclosed inside { } with the static keyword.
//It is used for static initialization of a class.
//It runs only once when the class is loaded into memory (before main method execution and before any object is created).
//It is mainly used to initialize static variables.

//A class can have multiple static blocks, and they execute in the order they are defined.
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
