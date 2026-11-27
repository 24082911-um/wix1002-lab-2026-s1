//3. Write a program that randomly generate the seven day work hours (1-8 hours) for N
//employee. Then, display the work hours in seven days and the total hours for each
//employee.


import java.util.*;

public class L5Q3{
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        Random random = new Random();

        int N = 0;
        int total = 0;

        System.out.print("Enter no. of employee: ");
        N = input.nextInt();
        System.out.printf("%-10s %5s %5s %5s %5s %5s %5s %5s %6s%n", "Employee", "MON", "TUE", "WED", "THU", "FRI", "SAT", "SUN", "Total");

        int[][] table = new int[N][7];

        for (int i = 0; i < N; i++){

            total = 0;

            for (int j = 0; j < 7; j++){
                table[i][j] = random.nextInt(8) + 1;

                total += table[i][j];
            }

            System.out.printf("%-10d %5d %5d %5d %5d %5d %5d %5d %6d%n", (i + 1), table[i][0], table[i][1], table[i][2], table[i][3], table[i][4], table[i][5], table[i][6], total );
        }


    }
}