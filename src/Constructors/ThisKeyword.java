package Constructors;

// The keyword “this” is used to call one constructor from another within the same class.

class ThisParent{
    ThisParent(){
        System.out.println("java");
    }

    ThisParent(int age){
        System.out.println("HTML");
    }

    ThisParent(int a,float b){
        this(10);                                 // we can use this keyword for call another constructor in same class
        System.out.println("CSS");
    }
}

public class ThisKeyword extends ThisParent {

    ThisKeyword() {
        this(10,"python"); // call same  class 2-argument
        System.out.println("jscript");
    }

    ThisKeyword(int age, String name) {
        super(100);                               // we can use super keyword for call parent class construter in child class
        System.out.println("Python");

    }

    ThisKeyword(int age, String name, boolean t) {
        this(); // call same no-argument constructer

        System.out.println("SQL");
    }


    public static void main(String[] args) {

        ThisKeyword obj = new ThisKeyword(10,"java"); //2- argument constructer

        ThisKeyword obj2 = new ThisKeyword(20,"python",true);

        ThisKeyword obj3 = new ThisKeyword();


    }

}