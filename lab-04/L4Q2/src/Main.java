import java.util.Scanner;

void main() {
    int total = 0;

    Scanner input = new Scanner(System.in);

    System.out.print("Enter an integer: ");
    int n = input.nextInt();

    for (int i = 1; i <= n; i ++){

        int sum = 0;

        for (int j = 1; j <= i; j++){
            sum += j;
        }

        total += sum;
    }

    System.out.println(total);

}
