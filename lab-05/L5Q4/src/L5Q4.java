public class L5Q4 {
    public static void main(String[] args) {
        int[][] matrix = {
                {1, 5, 7},
                {3, 6, 9},
                {5, 3, 8},
        };

        int[][] rotated = new int[3][3];

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                rotated[j][2 - i] = matrix[i][j];

            }
        }
        // Display rotated matrix
        for(int i = 0;i< 3;i++){
            for (int j = 0; j < 3; j++) {
                System.out.print(rotated[i][j] + " ");
            }
            System.out.println();
        }

    }

}