import java.util.Scanner;

void main (){

    //input
    Scanner input = new Scanner (System.in);

    System.out.print("Enter a score: ");
    int score = input.nextInt();

    //declare variables
    int min = score;
    int max = score;
    int sum = 0;
    int count = 0;
    double ave = 0.0;
    double sum2 = 0.0;
    double sd = 0.0;

    while (score >= 0){

        //min max
        if (score > max){
            max = score;
        }
        if (score < min){
            min = score;
        }


        //sum
        sum += score;
        //count
        count++;

        //average
        ave = (double) sum/count;

        //sum2
        sum2 += score * score;

        //return loop
        System.out.print("Enter a score: ");
        score = input.nextInt();
    }

    //sd calculation
    if (count > 1){
        sd = Math.sqrt(
                (sum2 - (double) sum * sum / count) / (count - 1));
    }

    //outputs
    System.out.println("Minimum Score: " + min);
    System.out.println("Maximum Score: " + max);
    System.out.printf("Average: %.2f%n", ave);
    System.out.printf("Standard Deviation: %.2f", sd);
}

