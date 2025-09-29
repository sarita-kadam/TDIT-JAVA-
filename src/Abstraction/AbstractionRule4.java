package Abstraction;

//Rule.4 If one abstract class “extends” another abstract class,
// then it’s not mandatory for that child class to provide method implementation of abstract method.

abstract class AA{

    abstract void show();

}

abstract class BB extends AA {

    abstract  void show();  //it’s not mandatory for that child class to provide method implementation of abstract method

    abstract void display();
}

public class AbstractionRule4 extends BB {

    @Override
    void show() {
        System.out.println("provide method implementation of abstract method.");
    }

    @Override
    void display() {
        System.out.println("provide method implementation of abstract method.");

    }
}