package org.example.interfaces.rules;

import org.example.interfaces.Player;
import org.example.models.Board;

public interface MovingRule {
    int calculateNewPosition(Player player, int roll);
}
