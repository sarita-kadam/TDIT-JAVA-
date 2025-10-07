package Static;

class Parentclass{
    static {
        System.out.println(" Parent class static block");
    }

    {
        System.out.println(" Parent class instance block");
    }

    Parentclass(){
        System.out.println("Parent class constructor");
    }

    void show(){
        System.out.println("Parent class instance method");
    }

}

class Childclass extends Parentclass {

    static {
        System.out.println("Child class static block ");
    }
    {
        System.out.println("Child class instance block");
    }

    Childclass(){
        System.out.println("Child class constructor");
    }

    void test(){
        System.out.println("Child class instance method");
    }

    @Override
    void show() {
        System.out.println("parent overridden method");
    }
}

public class ExecutionFlowofStatic {

    public static void main(String[] args) {

//        Childclass obj = new Childclass();
//        obj.show();
//        obj.test();

        Parentclass obj = new Childclass();  //(using parent class reference)
        obj.show(); //(only call can parent overridden method)

    }
}
