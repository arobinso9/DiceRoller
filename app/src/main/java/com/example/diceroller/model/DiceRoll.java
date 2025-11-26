package com.example.diceroller.model;

import java.util.Random;

public class DiceRoll {

    private int numberOfDice;
    private final Random random;

    public DiceRoll() {
        this.numberOfDice = 1;
        this.random = new Random();
    }

    public void setNumberOfDice(int count) {
        if (count == 1 || count == 2) {
            this.numberOfDice = count;
        } else {
            throw new IllegalArgumentException("Only 1 or 2 dice are supported.");
        }
    }

    public int rollDice() {
        int result = random.nextInt(6) + 1;
        if (numberOfDice == 2) {
            result += random.nextInt(6) + 1;
        }
        return result;
    }

    public int getNumberOfDice() {
        return numberOfDice;
    }
}