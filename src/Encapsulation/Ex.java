package Encapsulation;

 class Encapsulation
{

    private int y; // variable as private.


    public int get() {  //  Create a public getter method for the private variable.
        return y;
    }

    public void set(int y) {    //Create a public setter method for the private variable and declare the parameter.
        this.y = y;
    }
}

public class Ex
{
    public static void main(String[] args)
    {

        Encapsulation obj = new Encapsulation();
        obj.set(6);          // call setter method and set value of the variable.

        int result = obj.get();  // Call getter method to read the value of variable.

        System.out.println(result);
    }
}