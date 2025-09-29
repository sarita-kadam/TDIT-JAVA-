package Constructors;

class Construter {

    int age;
    String name;

    Construter(){
        System.out.println("constructer");
        this.age = 10;
        this.name = "java";

    }

    private Construter(int a){
        System.out.println("Private construtor");
    }

    protected Construter(int a, int b){
        System.out.println("protected construtor");
    }

    public Construter(int a, int b,int c){
        System.out.println("public constructer");

    }
}

public class  Ex3 {

    public static void main(String[]args){

        Construter obj = new Construter();
        System.out.println(obj.age);
        System.out.println(obj.name);

       // Construter obj1 = new Construter(100);  private access modifer can not access other class

        Construter obj2 = new Construter(100,200);

        Construter obj3 = new Construter(300,400,500);





    }
}