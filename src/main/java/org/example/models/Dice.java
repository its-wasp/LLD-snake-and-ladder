package org.example.models;

import java.util.concurrent.ThreadLocalRandom;

public class Dice {
    private final int numFaces;

    public Dice(int numFaces) {
        this.numFaces = numFaces;
    }

    public int roll() {
        return ThreadLocalRandom.current().nextInt(1, numFaces + 1);
    }
}
