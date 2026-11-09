//4. Write a program that ask user to enter the year and the first day of the year (0 for
//Sunday, 1 for Monday, … , 6 for Saturday). Display the calendar for May and
//August.

import java.util.Scanner;
void main() {

    Scanner input = new Scanner(System.in);

    //inputs
    System.out.print("Enter year: ");
    int year = input.nextInt();

    System.out.print("Enter first day of the year (0 for Sunday, 1 for Monday, etc.): ");
    int firstday = input.nextInt();

    System.out.println();

    int firstdayMay;
    int firstdayAug;

    if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
        firstdayMay = (firstday + 121) % 7;
        firstdayAug = (firstday +213) % 7;
    }
    else {
        firstdayMay = (firstday + 120) % 7;
        firstdayAug = (firstday + 212)% 7;
    }

    //outputs
    System.out.println("May: ");
    System.out.println(" Sun  Mon  Tue  Wed  Thu  Fri  Sat ");
    for (int i = 0; i < firstdayMay; i++ ){
        System.out.print("     ");
    }
    for (int day = 1; day <= 31; day++){
        System.out.printf("%5d", day);
        if ((day + firstdayMay) % 7 == 0){
            System.out.println();
        }
    }

    System.out.println();
    System.out.println();

    System.out.println("August: ");
    System.out.println(" Sun  Mon  Tue  Wed  Thu  Fri  Sat ");
    for (int i = 0; i < firstdayAug; i++ ){
        System.out.print("     ");
    }
    for (int day = 1; day <= 31; day++){
        System.out.printf("%5d", day);
        if ((day + firstdayAug) % 7 == 0){
            System.out.println();
        }
    }
    System.out.println();

}
