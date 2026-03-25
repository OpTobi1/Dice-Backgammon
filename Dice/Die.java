package Dice;

public class Die {
    private int faceValue;

    public Die() {
        this.faceValue = 1;
    }

    public int roll() {
        this.faceValue = (int)(Math.random() * 6) + 1;
        return this.faceValue;
    }

    public void setFaceValue(int faceValue) {
        if (faceValue >= 1 && faceValue <= 6) {
            this.faceValue = faceValue;
        } else {
            roll();
        }
    }

    public int getFaceValue() {
        return faceValue;
    }

    @Override
    public String toString() {
        return String.valueOf(faceValue);
    }
}