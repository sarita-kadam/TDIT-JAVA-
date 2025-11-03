package FlowControlStatement;

public class ReturnStatement {

    static int add (int a , int b)
    {
        return a+b;
    }

    public static void main(String[] args) {

        int result = add (2,4);
        System.out.println(result);
    }
}
