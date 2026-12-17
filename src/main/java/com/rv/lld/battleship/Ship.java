package com.rv.lld.battleship;

import lombok.Data;

@Data
public class Ship {
    private final int size;
    private final boolean horizontal;
    private final int startXCoordinate;
    private final int startYCoordinate;

    public int getStartXCoordinate() {
        return startXCoordinate;
    }

    public int getStartYCoordinate() {
        return startYCoordinate;
    }

    public Ship(int size, boolean isHorizontal, int startXCoordinate, int startYCoordinate) {
        this.size = size;
        this.horizontal = isHorizontal;
        this.startXCoordinate = startXCoordinate;
        this.startYCoordinate = startYCoordinate;
    }

    public boolean isHorizontal() {
        return horizontal;
    }

    public int getSize() {
        return size;
    }
}
