//Write a program that generates a non-negative random integer. Display the number of
//digits in the integer

import java.util.Random;
void main (){

    Random random = new Random ();

    int randomnumber = random.nextInt (100000);
    System.out.println("Random number generated is: " + randomnumber);

    int count = 0;
    int number = randomnumber;

    while (number > 0) {
        number = number / 10;
        count++;
    }

    System.out.println("Number of digit is: " + count);

}
