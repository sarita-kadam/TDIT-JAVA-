package Static;

class Student {

    // static variable -> stored in method area
    static String college = "DCCL college";

    // Instance variable -> stored in heap
    String studentName;

    //Constructor
    Student(String name){
        this.studentName = name;
    }

    //static method
    static void showcollege() {
        System.out.println("College: " + college);
    }

    //Instance method
    void showstudent(){
        System.out.println("student Name: " + studentName + " college: " + college);
    }
}

public class StaticExample {

    public static void main(String[] args) {

        // Accessing static method without creating object
        Student.showcollege();

        //create object
        Student obj = new Student("sara");
        obj.showstudent();

        Student obj1 = new Student ("riya");
        obj1.showstudent();

        Student.college = "modern collge";
        obj.showstudent();
        obj1.showstudent();

    }
}
