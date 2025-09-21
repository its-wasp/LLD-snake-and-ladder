package org.example.interfaces.rules;

import org.example.utils.Pair;

public interface StartingRule {
    boolean canStart(int currentPosition, int startingRollValue);
    Pair getStartingRollValue();
}
