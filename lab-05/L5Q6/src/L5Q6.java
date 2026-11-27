import java.util.*;

public class L5Q6 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of rows of Pascal Triangle to generate: ");
        int N = input.nextInt();

        int[][] triangle = new int[N][N];

        // Generate Pascal Triangle
        for (int i = 0; i < N; i++) {

            for (int j = 0; j <= i; j++) {

                if (j == 0 || j == i) {
                    triangle[i][j] = 1;
                } else {
                    triangle[i][j] = triangle[i - 1][j - 1]
                            + triangle[i - 1][j];
                }
            }
        }

        // Display Pascal Triangle
        System.out.println("The Pascal Triangle with " + N + " row(s)");
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(triangle[i][j] + " ");
            }
            System.out.println();
        }
    }
}
