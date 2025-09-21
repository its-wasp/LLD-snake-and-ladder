package org.example.rules;

import org.example.interfaces.rules.WinningRule;

public class RelaxedWinningRule implements WinningRule {
    @Override
    public boolean hasWon(int position, int boardSize) {
        return position >= boardSize;
    }

}
