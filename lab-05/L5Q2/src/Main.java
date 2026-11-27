//Write a program that generates 10 non-duplicate random integers within the range
//from 0 to 20

import java.util.Random;
public class Main {
    public static void main(String[] args) {
        int num = 0;
        int[] Numbers = new int[10];
        Random random = new Random();

        boolean duplicate;

        for (int i = 0; i < Numbers.length; i++) {
            do {

                Numbers[i] = random.nextInt(21);

                duplicate = false;

                for (int j = 0; j < i; j++) {
                    if (Numbers[i] == Numbers[j]) {
                        duplicate = true;
                    }
                }

            } while (duplicate);

            System.out.println(i + ": " + Numbers[i]);

        }


    }
}