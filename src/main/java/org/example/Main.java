package org.example;

import org.example.game.Game;
import org.example.game.RuleSet;
import org.example.interfaces.Player;
import org.example.models.*;
import org.example.rules.EvenStartRule;
import org.example.rules.RelaxedWinningRule;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        Board board = new Board(36);
        board.addEntity(new Snake(17, 7));
        board.addEntity(new Snake(12, 1));
        board.addEntity(new Ladder(4, 14));
        board.addEntity(new Ladder(28, 35));

        // players
        Player player1 = new HumanPlayer("Alice");
        Player player2 = new HumanPlayer("Bob");
        Player player3 = new HumanPlayer("Carl");

        // ruleset builder
        RuleSet someRule = new RuleSet.Builder().withStartingRule(new EvenStartRule()).withWinningRule(new RelaxedWinningRule()).build();
        RuleSet defaultRule = new RuleSet.Builder().build();
        Game game = new Game.Builder()
                .onBoard(board)
                .withPlayers(List.of(player1, player2, player3))
                .usingDice(new Dice(6))
                .withRuleSet(someRule)
                .build();

        game.start();
    }
}
