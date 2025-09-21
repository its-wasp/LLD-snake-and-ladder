package org.example.models;

import org.example.interfaces.BoardEntity;

public class Snake implements BoardEntity {
    private final int startPosition;
    private final int endPosition;

    public Snake(int startPosition, int endPosition) {
        this.startPosition = startPosition;
        this.endPosition = endPosition;
    }

    @Override
    public int getStartPosition() {
        return startPosition;
    }

    @Override
    public int getEndPosition() {
        return endPosition;
    }

    @Override
    public String getEncounterMessage() {
        return "Oh no! Bitten by a snake!";
    }
}
