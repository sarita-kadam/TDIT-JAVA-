package Inheritance;

// Option 1: Provide your own implementation
// Option 2: Call specific parent interface method(InterfaceName.super.methodName()) (using default)

interface Apple {
     default void fruit(){
         System.out.println("Apple is fav");

     }
}

interface Banana {
  default void fruit(){
      System.out.println("Banana is my fav");

    }
}

class Strawberry implements Apple,Banana
{

    @Override
    public void fruit() {
        System.out.println("This is my fav fruit");

        Apple.super.fruit();
        Banana.super.fruit();

    }
}
public class DiamondAmbiguityProblems {

    public static void main(String[] args) {

        Strawberry obj = new Strawberry();
        obj.fruit();
    }
}
