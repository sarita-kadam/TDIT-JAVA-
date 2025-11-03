package Array;

public class Assending {

    public static void main(String[] args) {

        int[] array = {2,9,3,5};

        for (int i = 0; i < array.length; i++) {

            for (int j = 0; j < array.length; j++) {

                if (array[i] < array[j]){

                    int temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }

            }

            }

        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);

        }
        }

    }

