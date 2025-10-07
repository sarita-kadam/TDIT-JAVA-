package ClassesAndObject;

import java.util.Scanner;

public class Scannerclass {

    public static void main(String[] args) {

        Scanner obj = new Scanner(System.in);
        int size = obj.nextInt();

        int[] number = new int[size];

        //input
        for (int i = 0; i < size; i++) {
            number[i] = obj.nextInt();

        }


        int x = obj.nextInt();
        //output
        for (int i = 0; i < number.length; i++) {
            if(number[i] == x){
                System.out.println("x found at index: " + i);

            }

        }
    }
}
