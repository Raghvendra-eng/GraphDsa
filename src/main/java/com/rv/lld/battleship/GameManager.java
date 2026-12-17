package com.rv.lld.battleship;

import java.util.*;

public class GameManager {

    private Player playerTurn;

    private Player secondPlayer;

    public Player getWinner() {
        return winner;
    }

    private Player winner;

    private boolean gameOver;

    private Map<String, Set<List<Integer>>> playersRemainingHit  = new HashMap<>();;

    public GameManager(Player a, Player b) {
        this.playerTurn = a;
        this.secondPlayer = b;
        this.gameOver = false;
        playersRemainingHit.put(a.getName(), new HashSet<>());
        playersRemainingHit.put(b.getName(), new HashSet<>());
        populateMap(playersRemainingHit, a, b);
    }

    private void populateMap(Map<String, Set<List<Integer>>> playersRemainingHit, Player a, Player b) {
        Set<List<Integer>> playerASet = playersRemainingHit.get(a.getName());
        Set<List<Integer>> playerBSet = playersRemainingHit.get(b.getName());
        for ( int i = 0; i < a.getBoard().getSea().length; i++) {
            for ( int j = 0; j < a.getBoard().getSea().length; j++) {
                if (a.getBoard().getSea()[i][j]) playerASet.add(List.of(i, j));
            }
        }

        for ( int i = 0; i < b.getBoard().getSea().length; i++) {
            for ( int j = 0; j < b.getBoard().getSea().length; j++) {
                if (b.getBoard().getSea()[i][j]) playerBSet.add(List.of(i, j));
            }
        }
    }

    public Player getPlayerTurn() {
        return playerTurn;
    }

    public void setPlayerTurn(Player playerTurn) {
        this.playerTurn = playerTurn;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public Player getSecondPlayer() {
        return secondPlayer;
    }

    public void setSecondPlayer(Player otherPlayer) {
        this.secondPlayer = otherPlayer;
    }

    public void play(int xCoordinate, int yCoordinate, Player playerTurn, Player secondPlayer) {
        Set<List<Integer>> boardtoBeUpdated = this.playersRemainingHit.get(secondPlayer.getName());
        if (boardtoBeUpdated.contains(List.of(xCoordinate, yCoordinate))) {
            boardtoBeUpdated.remove(List.of(xCoordinate, yCoordinate));
        }
        if (boardtoBeUpdated.isEmpty()) {
            this.winner = playerTurn;
            this.gameOver = true;
        }
    }
}
