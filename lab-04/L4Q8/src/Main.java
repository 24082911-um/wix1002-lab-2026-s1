//Write a program that generates the first n prime number. n is an random integer
//within 0 to 100.

import java.util.Random;
void main() {

    Random random = new Random();
    int n = random.nextInt(101);
    System.out.println("Number of prime numbers: " + n);
    System.out.println("First " + n + " prime numbers:");

    int count = 0;
    int num = 2;

    while (count < n) {

        boolean Prime = true;

        for (int i = 2; i < num; i++) {

            if (num % i == 0) {
                Prime = false;
                break;
            }
        }

        if (Prime) {
            System.out.println(num);
            count++;
        }

        num++;
    }
}


