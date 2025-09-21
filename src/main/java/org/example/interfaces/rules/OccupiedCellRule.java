package org.example.interfaces.rules;

import org.example.interfaces.Player;
import org.example.models.Board;

public interface OccupiedCellRule {
    void resolveOccupiedCell(Board board, Player mover, int newPosition);
}
