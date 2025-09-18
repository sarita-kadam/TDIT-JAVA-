package Encapsulation;

class Car{

    String brand;
    int  speed;

    void setDetails(String b,int s){

        brand = b;
        speed = s;
    }

    void printDeatils(){

        System.out.println("brand" + brand);
        System.out.println("speed" + speed);
    }

}


public class IntroductionEncapsulation {

    public static void main(String[] args) {

        Car obj = new Car();
        obj.setDetails("Tata" , 100);
        obj.printDeatils();

    }
}
