package Inheritance;

// Where one class is a type of another class. It indicates a hierarchical relationship
// If class B extends class A, then B is-a A
// Example: A Dog is an Animal.
//Is-a (Inheritance): “Dog is an Animal” → Dog extends Animal

// subclass extends superclass

// we can overload methods in diffrent class only in IS-a relationship

class ParentClass {

    void show(int a){
        System.out.println("parent class");
    }

}

public class ISArelationship extends ParentClass{

    void show(String name) {
        System.out.println("child class extends parent: IS-A Relationship");
    }

    public static void main(String[] args) {

//        ParentClass obj1 = new ParentClass();
//        obj1.show();

        ISArelationship obj = new ISArelationship();
        obj.show(10);
        obj.show("Sarita");
    }
}
