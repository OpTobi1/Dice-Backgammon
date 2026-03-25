package Dice;

public class Backgammon {
    public static void main(String[] args) {
        Die die1 = new Die();
        Die die2 = new Die();

        for (int i = 0; i < 5; i++) {
            die1.roll();
            die2.roll();

            System.out.println("Die-1 is " + die1 + ", Die-2 is " + die2);

            if (die1.getFaceValue() != die2.getFaceValue()) {
                System.out.println("Please advance once by " + die1.getFaceValue() + " and then by " + die2.getFaceValue());
            } else {
                System.out.println("You got DOUBLE. Please advance 4 times " + die1.getFaceValue());
            }
            System.out.println("****************************");
        }
    }
}