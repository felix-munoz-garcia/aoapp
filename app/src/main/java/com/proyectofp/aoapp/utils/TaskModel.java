package com.proyectofp.aoapp.utils;

public class TaskModel {
    private String time;
    private String score;
    private String date;

    public TaskModel() {}

    public TaskModel(String time, String score, String date) {
        this.time = time;
        this.score = score;
        this.date = date;
    }

    public String getTime() { return time; }
    public String getScore() { return score; }
    public String getDate() { return date; }

    public void setTime(String time) { this.time = time; }
    public void setScore(String score) { this.score = score; }
    public void setDate(String date) { this.date = date; }

    @Override
    public String toString() {
        return "TaskModel{" +
                "time='" + time + '\'' +
                ", score='" + score + '\'' +
                ", date='" + date + '\'' +
                '}';
    }
}
