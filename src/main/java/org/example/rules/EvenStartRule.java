package org.example.rules;

import org.example.interfaces.rules.StartingRule;
import org.example.utils.Pair;

public class EvenStartRule implements StartingRule {

    @Override
    public boolean canStart(int currentPosition, int startingRollValue) {
        return currentPosition == 0 && startingRollValue % 2 == 0;
    }

    @Override
    public Pair getStartingRollValue() {
        Pair p = new Pair("Even", 2);
        return p;
    }
}
