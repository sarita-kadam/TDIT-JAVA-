
package Constructors;

//import javax.xml.namespace.QName;

public class ConstructerType {

     ConstructerType() {
        System.out.println("no-argument constructer");  // Default Constructer / no-argument constructer type
    }

    private ConstructerType(int age,String name){
        System.out.println("2 parameterized constructer"); // parameterized constructer tyep

    }

    protected ConstructerType(int a, int b){
        System.out.println("constructer declred with protected access modifer");
    }


    public ConstructerType(String a, String b, long c ){
        System.out.println("3 parameterized constructer ");

    }

    public static void main(String[] args) {

        ConstructerType obj = new ConstructerType();

        ConstructerType obj1 = new ConstructerType(10,"java");

        ConstructerType obj2 = new ConstructerType("java","c++",10);
    }

}
