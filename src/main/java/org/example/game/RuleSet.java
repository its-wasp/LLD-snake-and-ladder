package org.example.game;

import org.example.interfaces.rules.MovingRule;
import org.example.interfaces.rules.OccupiedCellRule;
import org.example.interfaces.rules.StartingRule;
import org.example.interfaces.rules.WinningRule;
import org.example.rules.ExactLandingWinRule;
import org.example.rules.StandardMovingRule;
import org.example.rules.StandardOccupiedCellRule;
import org.example.rules.StandardStartingRule;

public class RuleSet {
    private final WinningRule winningRule;
    private final MovingRule movingRule;
    private final StartingRule startingRule;
    private final OccupiedCellRule occupiedCellRule;
    private RuleSet(Builder builder) {
        this.winningRule = builder.winningRule;
        this.movingRule = builder.movingRule;
        this.startingRule = builder.startingRule;
        this.occupiedCellRule = builder.occupiedCellRule;
    }

    public WinningRule getWinningRule() {
        return winningRule;
    }
    public MovingRule getMovingRule() {
        return movingRule;
    }
    public StartingRule getStartingRule() {
        return startingRule;
    }
    public OccupiedCellRule getOccupiedCellRule() {
        return occupiedCellRule;
    }



    // builder class
    public static class Builder {
        // defaults for a standard game
        private WinningRule winningRule = new ExactLandingWinRule();
        private StartingRule startingRule = new StandardStartingRule();
        private MovingRule movingRule = new StandardMovingRule();
        private OccupiedCellRule occupiedCellRule = new StandardOccupiedCellRule();

        public Builder withWinningRule(WinningRule winningRule) {
            this.winningRule = winningRule;
            return this;
        }

        public Builder withStartingRule(StartingRule startingRule) {
            this.startingRule = startingRule;
            return this;
        }

        public Builder withMovingRule(MovingRule movingRule) {
            this.movingRule = movingRule;
            return this;
        }

        public Builder withOccupiedCellRule(OccupiedCellRule occupiedCellRule) {
            this.occupiedCellRule = occupiedCellRule;
            return this;
        }


        public RuleSet build() {
            return new RuleSet(this);
        }
    }
}
