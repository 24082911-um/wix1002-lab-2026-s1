//5. Write a simple two players dice game. Each player will take turns to roll a dice. The
//first players that reach more than 100 points win the game. If the player rolls a 6, the
//player will score 6 points and has the chance to roll again.


import java.util.Random;
void main () {

    Random dice = new Random();
    int player1 = 0;
    int player2 = 0;
    int score1 = 0;
    int score2 = 0;


    while (score1 <= 100 && score2 <= 100) {

        player1 = dice.nextInt(6) + 1;
        score1 += player1;
        System.out.println("Player 1 scores: " + player1);
        System.out.println("total scores: " + score1);
        System.out.println();

        while (player1 == 6 && score1 <= 100) {
            player1 = dice.nextInt(6) + 1;
            score1 += player1;
            System.out.println("Player 1 scores: " + player1);
            System.out.println("total scores: " + score1);
            System.out.println();
        }

        if (score1 > 100) {
            System.out.println("Player 1 wins!");
        }

        else {
            player2 = dice.nextInt(6) + 1;
            score2 += player2;
            System.out.println("Player 2 scores: " + player2);
            System.out.println("total scores: " + score2);
            System.out.println();

            while (player2 == 6 && score2 <= 100) {
                player2 = dice.nextInt(6) + 1;
                score2 += player2;
                System.out.println("Player 2 scores: " + player2);
                System.out.println("total scores: " + score2);
                System.out.println();
            }
            if (score2 > 100) {
                System.out.println("Player 2 wins! ");


            }
        }

    }

}