package org.example.interfaces.rules;

import org.example.interfaces.Player;
import org.example.models.Board;

public interface WinningRule {
    boolean hasWon(int position, int boardSize);
}
