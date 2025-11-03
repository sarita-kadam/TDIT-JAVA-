package Polymorphism;

public class MainMethodOverloaded {

    public static void main(String[] args) {

        System.out.println("Main method with String[] args");

        main(10);
        main("java");


    }

    public static void main(int a) {

        System.out.println("overloaded main with int : " + a);

    }

    public static void main(String str) {

        System.out.println("overloaded main with string : " + str);

    }
}
