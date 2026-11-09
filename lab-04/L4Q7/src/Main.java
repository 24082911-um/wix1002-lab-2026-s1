//Write a program that used to calculate mortgage loan. The program will create the
//amortization table with equal total payment plan. The following are the formula and
//the sample output.

import java.util.Scanner;

void main (){
    Scanner input = new Scanner (System.in);


    // variables
    double M = 0.00; // Monthly payment
    double P = 0.00; // Principal
    double i = 0.00; // yearly interest rate in %
    int N = 0; // total number of months
    double C = 0.00; // Principal portion due
    int n = 0; // month under consideration
    double L = 0.00; // interest due
    double R = 0.00; // remaining principle balance due
    double T = 0.00;


    //input
    System.out.print("Enter principal amount: ");
    P = input.nextDouble();

    System.out.print("Enter interest in %: ");
    i = input.nextDouble();

    System.out.print("Enter total number of month: ");
    N = input.nextInt();
    System.out.println();
    System.out.println();

//  System.out.println("Month     Monthly Payment     Principal     Interest     Unpaid Balance     Total Interest");
    System.out.printf("%-5s %20s %14s %13s %19s %19s %n", "Month", "Monthly Payment", "Principal", "Interest", "Unpaid Balance", "Total Interest");
    int j;
    for ( j = 1; j <= N; j++){
        n = j;

        //monthly payment calculation
        M = ((P * (i/1200))/(1- Math.pow((1+(i/1200)),(-N))));

        //principal portion calculation
        C = M * (Math.pow(1 + i/1200,(-(1+N-n))));

        //interest due calculation
        L = M -C;

        //remaining principal balance due
        R = L / (i/1200) - C;

        //total interest
        T += L;

        System.out.printf("%-5d %20.2f %14.2f %13.2f %19.2f %19.2f %n", j, M, C, L, R, T);


    }


}