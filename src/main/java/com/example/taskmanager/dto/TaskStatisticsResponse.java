package com.example.taskmanager.dto;

public class TaskStatisticsResponse {

    private long total;
    private long completed;
    private long pending;
    private long lowPriority;
    private long mediumPriority;
    private long highPriority;
    private long overdue;
    private long upcoming;

    public TaskStatisticsResponse() {
    }

    public long getTotal() {
        return total;
    }

    public void setTotal(long total) {
        this.total = total;
    }

    public long getCompleted() {
        return completed;
    }

    public void setCompleted(long completed) {
        this.completed = completed;
    }

    public long getPending() {
        return pending;
    }

    public void setPending(long pending) {
        this.pending = pending;
    }

    public long getLowPriority() {
        return lowPriority;
    }

    public void setLowPriority(long lowPriority) {
        this.lowPriority = lowPriority;
    }

    public long getMediumPriority() {
        return mediumPriority;
    }

    public void setMediumPriority(long mediumPriority) {
        this.mediumPriority = mediumPriority;
    }

    public long getHighPriority() {
        return highPriority;
    }

    public void setHighPriority(long highPriority) {
        this.highPriority = highPriority;
    }
    public long getOverdue() {
        return overdue;
    }

    public void setOverdue(long overdue) {
        this.overdue = overdue;
    }

    public long getUpcoming() {
        return upcoming;
    }

    public void setUpcoming(long upcoming) {
        this.upcoming = upcoming;
    }
}