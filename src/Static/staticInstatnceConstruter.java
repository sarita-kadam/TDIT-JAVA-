package Static;


class Aa{

    static{
        System.out.println("static block");
    }

    {
        System.out.println("insatnce block");
    }

    Aa(){
        System.out.println("constructor");
    }

}

class Bb extends Aa {

    static{
        System.out.println("static block");
    }

    {
        System.out.println("insatnce block");
    }

    Bb(){
        System.out.println("constructor");
    }
}
public class staticInstatnceConstruter {

    public static void main(String[] args) {

        Bb obj = new Bb();
    }
}