package ClassesAndObject;

//outer class (top-level class) cannot be declared with a private access modifier,
// but an inner class can be declared as private. An inner class is a member of outer class.
//By mistake, if you will try to use any other modifiers with top-level class,
// you will get a compile-time error: “ Modifier private not allowed here “



public class PrivateClass {          // outer class

private class innerclass{             // inner class

  }
 }
