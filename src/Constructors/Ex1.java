package Constructors;

class Constructor1 {

    String name;
    int age;
    int RollNumber;
    int ID;

    Constructor1(){
        this.name = "sara";
        this.age = 10;
        this.RollNumber =121;
        this.ID = 223421;
    }



    }


public class Ex1 {

    public static void main(String[] args) {

        Constructor1 obj = new Constructor1();
        System.out.println(obj.name);
        System.out.println(obj.age);
        System.out.println(obj.RollNumber);
        System.out.println(obj.ID);

    }
}
