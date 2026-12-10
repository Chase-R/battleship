package com.example.battleShipTemplate;

public class Tile {
    private int owner;
    private String tileColor = "-fx-background-color: #0000FF";
    private boolean hit = false;
    private String ship;

    public Tile(){
        owner = 0;
    }


    public int getOwner() {
        return owner;
    }
    public void setOwner(int owner){

        this.owner = owner;

    }

    public String getTileColor() {
        return tileColor;
    }

    public void setTileColor(String tileColor) {
        this.tileColor = tileColor;
    }


    public boolean isHit() {
        return hit;
    }

    public void setHit(boolean hit) {
        this.hit = hit;
    }


    public String getShip() {
        return ship;
    }

    public void setShip(String ship) {
        this.ship = ship;
    }
}
