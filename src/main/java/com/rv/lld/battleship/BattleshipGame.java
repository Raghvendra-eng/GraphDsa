package com.rv.lld.battleship;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class BattleshipGame {

    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        Ship s1 = new Ship(2, true, 2, 2);
        Ship s2 = new Ship(2, true, 2, 2);

        Board b1 = new Board(5, new ArrayList<>(Arrays.asList(s1)));
        Board b2 = new Board(5, new ArrayList<>(Arrays.asList(s2)));

        Player a = new Player("A", b1);
        Player b = new Player("B", b2);

        GameManager manager = new GameManager(a, b);

        while(!manager.isGameOver()) {

            Player playerTurn = manager.getPlayerTurn();
            Player secondPlayer = manager.getSecondPlayer();
            System.out.println(playerTurn.getName() + ": Please provide x and y coordinates to be hit");
            int xCoordinate = sc.nextInt();
            int yCoordinate = sc.nextInt();
            manager.play(xCoordinate, yCoordinate, playerTurn, secondPlayer);
            manager.setPlayerTurn(secondPlayer);
            manager.setSecondPlayer(playerTurn);
        }
        System.out.println(manager.getWinner().getName() + ": Wins !!!!!!");
    }
}
