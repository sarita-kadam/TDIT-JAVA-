package ClassesAndObject;

// static class

// static is keyword that applied variables , methods, inner class & blocks.
// belongs to the class not instance
// We cannot declare a class with static keyword but inner class can be declared as static.


public class StaticClass {

    static class A{

        public void show(){
            System.out.println("static nested class method");
        }
    }

    public static void main(String[] args) {

        A obj = new A ();  //outer class object is not required.// You can directly create an object of static nested class like this.
        obj.show();
    }

}

//      public class SaticTest
//      {
//      private int a = 10; // Instance field.
//      public static void main(String[] args)
//      {
//      int b = a; // Error: Cannot access non-static variable 'a' from a static context.
//      }
//      }