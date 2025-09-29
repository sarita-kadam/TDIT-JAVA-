/*
package Abstraction;

 class Aa {

    interface V {
        void show();
    }

    interface E {
        void show(int a);
    }
}

abstract class Bb extends Aa implements  Bb.E   // Aa.V,
{

    @Override
    public void show() {
        System.out.println("interface");

    }

    @Override
    public void show(int a) {
        System.out.println("in method overriding method name & parameter name must be the same");

    }

    void test(){
        System.out.println("abstract class method");
    }
}

class Exinterface extends Bb{

    @Override
    public void show(int a) {
        System.out.println("show method with parameterized");
    }

    @Override
    public void show() {
        System.out.println("show method");
    }

    @Override
    void test() {
        System.out.println("test method");
    }
}
public class InterfaceEx1{
    public static void main(String[] args) {

        Exinterface obj = new Exinterface();
        obj.show(10);
        obj.show();
        obj.test();
    }
    }

*/
