package org.example.rules;

import org.example.interfaces.Player;
import org.example.interfaces.rules.MovingRule;
import org.example.models.Board;

public class StandardMovingRule implements MovingRule {

    @Override
    public int calculateNewPosition(Player player, int roll){
        int finalPosition = player.getCurrentPosition() + roll;
        player.setCurrentPosition(finalPosition);
        return finalPosition;
    }
}
