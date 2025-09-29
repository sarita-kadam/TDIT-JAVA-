package Encapsulation;
// what is Encapsulation?
// getting data in single unit
//wrapping a data in single unit which called as class

// how can archive ?
// making variables/ data members private & to access those private data members we provide public getter/setter method



public class IntroductionToEncapsulation {

    private int atmpin;

    public int getAtmpin() {
        return atmpin;
    }

    public void setAtmpin(int atmpin) {
        this.atmpin = atmpin;
    }

    public static void main(String[] args) {

        IntroductionToEncapsulation obj = new IntroductionToEncapsulation();
        obj.setAtmpin(11229);
        System.out.println("Get atm pin " + obj.getAtmpin());
    }
}
