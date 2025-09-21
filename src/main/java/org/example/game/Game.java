package org.example.game;

import org.example.interfaces.BoardEntity;
import org.example.interfaces.Player;
import org.example.models.Board;
import org.example.models.Dice;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.Queue;

public class Game {
    private final Board board;
    private final Queue<Player> players;
    private final Dice dice;
    private final RuleSet ruleSet;
    private final GameDisplay display;

    private Game(Builder builder) {
        this.board = builder.board;
        this.players = builder.players;
        this.dice = builder.dice;
        this.ruleSet = builder.ruleSet;
        this.display = new GameDisplay();
    }

    public void start() {
        display.showGameStart();
        while (true) {
            Player currentPlayer = players.poll();
            playTurn(currentPlayer);

            if (isGameWon(currentPlayer)) {
                display.showWinner(currentPlayer);
                break;
            }
            if(currentPlayer.getCurrentPosition() >= board.getSize()){
                display.showBoundaryMessage(board.getSize());
            }
            players.add(currentPlayer);
        }
    }

    // single turn logic
    private void playTurn(Player player) {
        display.showTurnStart(player);
        int diceRoll = dice.roll();
        display.showDiceRoll(player.getName(), diceRoll);

        // Handle starting rule
        if (!player.hasStarted()) {
            if (!ruleSet.getStartingRule().canStart(player.getCurrentPosition(), diceRoll)) {
                display.showStartRuleMessage(ruleSet.getStartingRule().getStartingRollValue().getFirst());
                return;
            } else {
                display.showSuccessfulStart();
            }
        }

        int nextPosition = calculateNextPosition(player, diceRoll);
        player.setCurrentPosition(nextPosition);
        display.showMove(player.getName(), nextPosition);
    }

    // next position logic
    private int calculateNextPosition(Player player , int diceRoll) {
        int nextPosition = ruleSet.getMovingRule().calculateNewPosition(player, diceRoll);

        if (nextPosition >= board.getSize()) {
            return nextPosition;
        }

        Optional<BoardEntity> entity = board.getEntityAt(nextPosition);
        if (entity.isPresent()) {
            display.showEntityEncounter(entity.get().getEncounterMessage());
            return entity.get().getEndPosition();
        }

        return nextPosition;
    }

    // winning logic
    private boolean isGameWon(Player player) {
        return ruleSet.getWinningRule().hasWon(player.getCurrentPosition(), board.getSize());
    }

    // builder class for Game
    public static class Builder {

        private Board board;
        private final Queue<Player> players = new LinkedList<>();
        private Dice dice;
        private RuleSet ruleSet;

        public Builder onBoard(Board board) {
            this.board = board;
            return this;
        }

        public Builder withPlayer(Player player) {
            this.players.add(player);
            return this;
        }

        public Builder withPlayers(List<Player> playerList) {
            this.players.addAll(playerList);
            return this;
        }

        public Builder usingDice(Dice dice) {
            this.dice = dice;
            return this;
        }

        public Builder withRuleSet(RuleSet ruleSet) {
            this.ruleSet = ruleSet;
            return this;
        }

        public Game build() {
            return new Game(this);
        }
    }
}