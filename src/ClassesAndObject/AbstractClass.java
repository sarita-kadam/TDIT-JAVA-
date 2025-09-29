package ClassesAndObject;

// abstract class is a class which is declared with abstract keyword.
// We cannot create an object of this class.Only objects of its non-abstract (or concrete) sub-classes can be created.
// It can have zero or more abstract methods that are not allowed in a non-abstract class (concrete class).


abstract class Concreateclass  {

    public void show(){
        System.out.println("instance method");
    }

    abstract void display();
}


public class AbstractClass  extends Concreateclass  {

    @Override
    void display() {
        System.out.println("abstract method override");
    }

    public static void main(String[] args) {

        AbstractClass obj = new AbstractClass();
        obj.show();
        obj.display();
    }
}
