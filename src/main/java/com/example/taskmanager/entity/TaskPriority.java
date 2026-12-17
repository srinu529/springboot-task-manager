package com.example.taskmanager.entity;
public enum TaskPriority {
    LOW(1),
    MEDIUM(2),
    HIGH(3);

    private final int level;

    TaskPriority(int level) {
        this.level = level;
    }

    public int getLevel() {
        return level;
    }
}