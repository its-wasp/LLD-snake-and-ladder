package org.example.game;

import org.example.interfaces.Player;

public class GameDisplay {

    public void showGameStart() {
        System.out.println("--- Game is Starting! ---");
    }

    public void showTurnStart(Player player) {
        System.out.println("\nIt's " + player.getName() + "'s turn. Current position: " + player.getCurrentPosition());
    }

    public void showDiceRoll(String playerName, int roll) {
        System.out.println(playerName + " rolled a " + roll);
    }

    public void showMove(String playerName, int newPosition) {
        System.out.println(playerName + " moved to position " + newPosition);
    }

    public void showEntityEncounter(String message) {
        System.out.println(message);
    }

    public void showBoundaryMessage(int boardSize) {
        System.out.println("Oops, that's too high! You need to land exactly on " + boardSize);
    }

    public void showStartRuleMessage(String requiredRoll) {
        System.out.println("You need to roll a " + requiredRoll + " to start. Try again next turn!");
    }

    public void showSuccessfulStart() {
        System.out.println("Congratulations! You can start moving.");
    }

    public void showWinner(Player player) {
        System.out.println("\n--- " + player.getName() + " has won the game! ---");
    }
}