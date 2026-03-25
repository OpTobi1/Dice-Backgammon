package Dice;

public class RollingDie {
    public static void main(String[] args) {
        Die die1 = new Die();
        Die die2 = new Die();
        int sum;

        die1.roll();
        die2.roll();
        System.out.println("Die-1 is " + die1 + ", Die-2 is " + die2);

        die1.roll();
        die2.setFaceValue(6);
        System.out.println("Die-1 is " + die1 + ", Die-2 is " + die2);

        sum = die1.getFaceValue() + die2.getFaceValue();
        System.out.println("sum of two dice = " + sum);

        sum = die1.roll() + die2.roll();
        System.out.println("Die-1 is " + die1 + ", Die-2 is " + die2);
        System.out.println("New sum of two dice = " + sum);
    }
}