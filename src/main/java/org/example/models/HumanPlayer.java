package org.example.models;
import org.example.interfaces.Player;
import java.util.UUID;

public class HumanPlayer implements Player {
    private final String id;
    private final String name;
    private int currentPosition;

    public HumanPlayer(String name) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.currentPosition = 0;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getCurrentPosition() {
        return currentPosition;
    }

    @Override
    public void setCurrentPosition(int position) {
        this.currentPosition = position;
    }

    @Override
    public boolean hasStarted() {
        return currentPosition > 0;
    }
}
