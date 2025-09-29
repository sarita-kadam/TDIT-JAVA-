package Encapsulation;


class Student {

    private String name;
    private int age;
    private int RollNumber;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0) {
            System.out.println("invalid Age");
        } else {
            this.age = age;
        }
    }

    public int getRollNumber() {
        return RollNumber;
    }

    public void setRollNumber(int rollNumber) {
        this.RollNumber = rollNumber;
    }

    public String toString() {
        return " Name = " + name + " Age = " + age + " RollNumber = " + RollNumber;

    }

}
public class StudentDetails {

    public static void main(String[] args) {

        Student obj = new Student();
        obj.setName("sara");
        obj.setAge(20);
        obj.setRollNumber(101);
        System.out.println(obj);


        obj.setName("siya");
        obj.setAge(21);
        obj.setRollNumber(102);
        System.out.println(obj);


        obj.setName("Riya");
        obj.setAge(22);
        obj.setRollNumber(103);
        System.out.println(obj);


    }
}