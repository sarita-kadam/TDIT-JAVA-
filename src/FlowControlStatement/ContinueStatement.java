package FlowControlStatement;

public class ContinueStatement {

    public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {

            if(i == 3){   // skip 3 and then print continue
                continue;
            }
            System.out.println(i);
        }
    }
}

