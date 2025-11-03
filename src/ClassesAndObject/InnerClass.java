package ClassesAndObject;

// A class declared inside another class is known as nested class or inner class.
// When a member class is declared with static, it is known as static nested class.
// The member class which is non-static is known as inner class in Java.
// An inner class cannot have any kind of static member. So, the members of an inner class can be:
// - Instance variables
// - Instance methods
// - Constructors
// - Initializer block
// - Inner class



public class InnerClass {   // outer class

    int a = 10;            // instance variable

   static void show(){           // static method
        System.out.println("static method");
    }

    InnerClass(){          // constructor
        System.out.println("constructor:object created");
    }

    {
        System.out.println("initializer block call before constructor");
    }

    class Innerclasses{    // inner class

        void display(){
            System.out.println(" inner class method: Accessing outer variable " + a );
        }

    }

    public static void main(String[] args) {

        InnerClass.show();

        InnerClass obj = new InnerClass();

        InnerClass.Innerclasses obj1 = obj.new Innerclasses();  //Creating inner class object (not needs outer object)
        obj1.display();


    }
}


//The relationship between outer class and inner class represents Has-A relationship.
// A Has-A relationship establishes the relationship between two classes.
// It is also known as composition or aggregation & association in Java.