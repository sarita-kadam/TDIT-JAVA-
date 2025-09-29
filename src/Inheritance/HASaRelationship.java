package Inheritance;

//where one class can contain a reference to another class
//Has-a (Composition/Aggregation): “A Car has an Engine” → Car contains Engine.

class Engine{

    void start(){
        System.out.println("Engine start");
    }
}

class Car{

    Engine obj = new Engine();

    void CarStart(){
        obj.start();
        System.out.println("car is moving");
    }
}

public class HASaRelationship {

    public static void main(String[] args) {

        Car obj1 = new Car();
        obj1.CarStart();
    }
}
