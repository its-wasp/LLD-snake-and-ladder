package org.example.interfaces;

public interface Player {
    String getId();
    String getName();
    int getCurrentPosition();
    void setCurrentPosition(int position);
    boolean hasStarted();
}
