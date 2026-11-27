//Write a program to randomly generate N student scores (0-100). The program will
//prompt the user to enter N students and store the score in an array. Then, the program
//will display a list of score, the highest score, the lowest score and the average score.

import java.util.Random;
import java.util.Scanner;
public class L5Q1 {
    public static void main(String[]args){
        Random random = new Random();
        Scanner input = new Scanner(System.in);

        double average;
        int total = 0;
        int count = 0;

        System.out.print("Enter no. of students: ");//N
        int N = input.nextInt();
        System.out.println();

        int[] score = new int[N];
        int min = score[0];
        int max = score[0];

        //generate random number for score
        for (int i = 0; i < score.length; i++){
            score[i] = random.nextInt(101);

            if (i == 0){
                min = score[i];
                max = score[i];
            }

            if (score[i] > max){
                max = score[i];
            }

            if (score[i] < min){
                min = score[i];
            }

            total += score[i];
        }

        average = (double)total / score.length;

        for (int i = 0; i < score.length; i++){
            System.out.println(i + ": " + score[i]);
        }

        System.out.println("The highest score is: " + max);
        System.out.println("The lowest score is: " + min);
        System.out.printf("The average score is: %.2f", average );
    }
}

