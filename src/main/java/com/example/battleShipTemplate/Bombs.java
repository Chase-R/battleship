package com.example.battleShipTemplate;

public class Bombs {
    public int radius;
    public String name;
    public int cost;

    public Bombs(int rad, String name){

        this.radius=rad;
        this.name=name;

    }

    public String getName() {
        return name;
    }

    public int getRadius() {
        return radius;
    }
}
