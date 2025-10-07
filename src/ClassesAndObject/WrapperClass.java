package ClassesAndObject;

import com.sun.jdi.IntegerValue;

public class WrapperClass {

    public static <Interger> void main(String[] args) {

        // primitive
        int a = 10;

        //Boxing (converting primitive to object)
        Interger obj = (Interger) Integer.valueOf(a);

        //Unboxing (Converting primitive to object)
       // int b = obj.intvalue();

        System.out.println("primitive a " + a);
        System.out.println("Wrapper object " +obj);
       // System.out.println("Unboxed value " +b);
    }
}
