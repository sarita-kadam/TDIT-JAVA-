package Static;

//In Java, an instance block (also called instance initializer block)
// is a block of code written inside a class but outside any method, constructor, or static block.
// Java Instance block depends on the object creation but does not depend on the constructor execution.
//Instance block is used to write that logic which has to be executed during object creation before the execution of constructor.
//It is used to initialize the value to a variable.

public class InstanceBlocks {

    static void show(){
        System.out.println("static block");
    }

    {
        System.out.println("instance initializer block");
    }

    InstanceBlocks(){
        System.out.println("constructer call");
    }

    {
        System.out.println("hey this instance block");
    }

    InstanceBlocks(int a){
        System.out.println("1-parameterized constructor");

    }

    InstanceBlocks(int a,int b){
        System.out.println("2-parameterized constructor");
    }


    public static void main(String[] args) {
        InstanceBlocks obj = new InstanceBlocks();

        InstanceBlocks obj1 = new InstanceBlocks(10);

        InstanceBlocks obj2 = new InstanceBlocks(20,30);

        InstanceBlocks.show();
    }
}
