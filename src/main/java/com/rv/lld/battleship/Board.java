package com.rv.lld.battleship;

import java.util.List;

public class Board {
    private final int size;
    private final List<Ship> ships;

    public boolean[][] getSea() {
        return sea;
    }

    private final boolean[][] sea; // 0 represent water 1 represent sea
    public Board(int size, List<Ship> ships) {
        this.size = size;
        this.ships = ships;
        this.sea = new boolean[size][size];
        populateShipOnBoard();
    }

    private void populateShipOnBoard() {
        for (Ship s: ships) {
            if (s.isHorizontal()) {
                for(int start = 0; start < s.getSize(); start++) {
                    sea[s.getStartXCoordinate()][s.getStartYCoordinate()+start] = true;
                }
            } else {
                for(int start = 0; start < s.getSize(); start++) {
                    sea[s.getStartXCoordinate()+ start][s.getStartYCoordinate()] = true;
                }
            }
        }
    }
}
