package com.example.demo.Model;

public class SortRequest {
    private int id;
    private int value;

    public void NumberData() {}
    public void NumberData(int id, int value) {
        this.id = id;
        this.value = value;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getValue() { return value; }
    public void setValue(int value) { this.value = value; }
}