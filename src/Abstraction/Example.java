package Abstraction;

// abstract class,Constructor,abstract method,interface,concreate class,Polymorphism


abstract class Animal {                                      // abstract class

    String name;                                            // variable declaration

    Animal(String name)                                    // parent constructor
    {
        this.name = name;                                 // parent variable initialization
    }

    abstract void sound();                               // abstract method

    void eat()                                          // non-abstract method /concreate method
    {
        System.out.println(name + "is eating");
    }
}

interface pet                                         // interface declaration
{
    void play();
}



class Dog extends Animal implements pet {

    Dog(String name)                                   // child constructor
    {
        super(name);                                   // parent constructor initialization
    }

    @Override                                           // implementation of abstract method
    void sound()
    {
        System.out.println(name + "say: Bark");
    }

    @Override                                        // implementation of non-abstract method / concreate method
    void eat() {
        System.out.println(name + "is eating biscuit");
    }

    @Override                                       // interface implementation
    public void play() {
        System.out.println(name + " is playing fetch");
    }
}

class Cat extends Animal implements pet{

    Cat(String name){
        super(name);
    }

    @Override
    void sound() {
        System.out.println(name + "say: meow");
    }

    @Override
    void eat() {
        System.out.println(name + "is drinking milk");
    }

    @Override
    public void play() {
        System.out.println(name + "is plaing with yarn");
    }
}

public class Example {
    public static void main(String[] args) {                  // main method

        Animal obj = new Dog("Buddy");                 // object creation of abstract class
        obj.sound();                                        // call abstract " sound(); " method
        obj.eat();                                         // call concreate " eat(); " method / abstract method

        Animal obj1 = new Cat("Whisker");
        obj1.sound();
        obj1.eat();

        pet obj2 = new Dog("Tommy");                    // call interface " play(); " method after implementation
        obj2.play();

        pet obj3 = new Cat("sweety");
        obj3.play();
    }
}
