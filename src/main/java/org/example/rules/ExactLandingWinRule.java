package org.example.rules;

import org.example.interfaces.Player;
import org.example.interfaces.rules.WinningRule;
import org.example.models.Board;

public class ExactLandingWinRule implements WinningRule {
    @Override
    public boolean hasWon(int position, int boardSize) {
        return position == boardSize;
    }
}
