package Static;

// static membors are accessing without creting object
// instatnce members are can not access without creating object.

public class StaticIntroduction {

    String name = "java";

    int age;  // non-static or instance variable

    static int salary = 10000;  // static variable

    void instancemathod(){
        int age = 23;
       System.out.println("age is: " + age);
   }

   static void staticmethod(){
       System.out.println("salary is: " + salary);
    }

    public static void main(String[] args) {

        StaticIntroduction obj = new StaticIntroduction();  // instance method calling using create object
        obj.instancemathod();
        //System.out.println("instance method = " +obj.age);



        StaticIntroduction.staticmethod(); // static method calling without create object but access using class name
        //System.out.println("static method = " +StaticIntroduction.salary);



    }
}


// class student{
// String Name;
// int age;
// string address;
// int id;
// string department;              instance (chengable)

// string collegename;             static  (non-chengable)
// }


// class BankAccount{
// accountholdername;         instance
// accountnumber;
// accounttype;
// isfccode;
// address;
// balance;
// BankName;                    static   SBH(state bank of hedrabad) => SBI(state bank of india)
// }





