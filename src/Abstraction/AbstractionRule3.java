package Abstraction;



// Rule3.We can not create an object of abstract class. but we can create constructor of that abstract class

abstract class Rule3 {

    int age;
    String name;

    public Rule3(int age, String name) {    // constructor used when variable parsent in abstract class (for initialize instance variables)
        this.age = age;
        this.name = name;

    }

    abstract void test();


    void display(){
        System.out.println("non-abstract class");
    }
}
    class ConcreteClass extends Rule3 {

        ConcreteClass(int age,String name) {
            super(10, "java");

        }

        @Override
        void test() {
            System.out.println("implementation of abstract class");
        }

        @Override
        void display() {
            System.out.println("implementation of non-abstract class");
        }
    }

    public class AbstractionRule3 {


        public static void main(String[] args) {

            Rule3 obj = new ConcreteClass(10,"java");
            obj.test();
            obj.display();


        }
    }




 // Q.1 can create object in abstract class ? = No bcz abstract method are incomplete(unimplemented)
//  Q.2 can abstract class have constructer in java ? = Yes
// Q.3  Why we need constructer in abstract class ? = when variable parsent in abstract class will get default value