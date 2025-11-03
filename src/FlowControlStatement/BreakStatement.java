package FlowControlStatement;

public class BreakStatement {

    public static void main(String[] args) {

        for (int i = 1; i <= 5 ; i++) {

            if( i == 3){ // exit loop when i = 3

                break;
            }
            System.out.println(i);
        }
    }
}



