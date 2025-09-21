package org.example.rules;

import org.example.interfaces.rules.StartingRule;
import org.example.utils.Pair;

public class StandardStartingRule implements StartingRule {
    @Override
    public boolean canStart(int currentPosition, int rollValue) {
        return currentPosition == 0 && rollValue == 1;
    }
    @Override
    public Pair getStartingRollValue() {
        Pair p = new Pair("6", 6);
        return p; // Standard rule: player must roll a 6 to start
    }
}
