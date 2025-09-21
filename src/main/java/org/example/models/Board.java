package org.example.models;

import org.example.interfaces.BoardEntity;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class Board {
    private final int size;
    private final Map<Integer, BoardEntity> entities;

    public Board(int size) {
        this.size = size;
        this.entities = new HashMap<>();
    }

    public int getSize() {
        return size;
    }

    public void addEntity(BoardEntity entity) {
        entities.put(entity.getStartPosition(), entity);
    }

    public Optional<BoardEntity> getEntityAt(int position) {
        return Optional.ofNullable(entities.get(position));
    }
}
