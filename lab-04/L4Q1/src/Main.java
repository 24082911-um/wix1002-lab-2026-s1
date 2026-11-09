import java.util.Scanner;

void main() {

    Scanner input = new Scanner(System.in);

    System.out.print("Enter an integer: ");
    int num = input.nextInt();

    System.out.print("The factors are: ");

    for (int i = 1; i <= num; i++){
        if (num % i == 0){
            System.out.print(i);
            if (i < num){
                System.out.print(", ");
            }

        }


    }


}
