package ClassesAndObject;

// 1] Concrete Class

//  Concrete Class whose can be created object who's  all method have body it's called cocreate method.
//  Concrete class have both static and non-static members.
// not allowed abstract method
//  It can extend its superclass,abstract class,or implement an interface if it implements all their methods.
//  It has no abstract methods.

 public class ConcreateClass {

    int a;
    int b;

    ConcreateClass(){
        this.a=10;
        this.b=20;
    }

    void show(){
        int sum = a+b;
        System.out.println(sum);
    }

    public static void main(String[] args) {

        ConcreateClass obj = new ConcreateClass();
        obj.show();
    }
}
