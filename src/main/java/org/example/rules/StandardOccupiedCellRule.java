package org.example.rules;

import org.example.interfaces.Player;
import org.example.interfaces.rules.OccupiedCellRule;
import org.example.models.Board;

public class StandardOccupiedCellRule implements OccupiedCellRule {

    @Override
    // if new position is occupied, then no worries another player will also be at the new position (standard rule)
    public void resolveOccupiedCell(Board board, Player mover, int newPosition){
        mover.setCurrentPosition(newPosition);
    }
}
