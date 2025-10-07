package Static;

class Parent1 {

    static{
        System.out.println("parent static block");
    }
    {
        System.out.println("parent instance block");
    }
     static void show(){
         System.out.println("parent static method");
     }
}

class Chil1 extends Parent1 {

    static{
        System.out.println("child static block");
    }
    {
        System.out.println("child instance block");
    }
    static void show(){
        System.out.println("child static method");
    }

}

public class FlowOFExecution {
    public static void main(String[] args) {

        Parent1 obj = new Chil1(); // using parent refrence call parent method
        obj.show();
        obj.show();

    }
}
