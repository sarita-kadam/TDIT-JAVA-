package Static;

// Local blocks define the inside the method,blocks or constructor is called as a Local blocks.
// It is also called inner block in Java.
// It is not similar to the instance block. It cannot be static.

public class Localblocks {


    public void show(){                        // outer blocks
        int a = 10;
        System.out.println("outer blocks");

        {                                      // inner blocks
        int b = 20;
            System.out.println("inner blocks");
        }
    }

}


//local variables will be accessed only within the block. We cannot call these variables from outside the block.

//public void add()
//{
//  int a = 30;
//  int b = 40;
//  int x = a + b;
//}
//System.out.println(x); // compile time error.