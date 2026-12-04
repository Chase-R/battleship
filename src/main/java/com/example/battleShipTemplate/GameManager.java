package com.example.battleShipTemplate;

import java.util.ArrayList;
import java.util.Objects;

public class GameManager {
    private boolean shipsviewed = false;

    private Tile[][] myData = new Tile[10][10];
    private Tile[][] computerData = new Tile[10][10];
    private int Myshipsplaced = 0;
    private String win = "q";
    private boolean pos = true;
    private ArrayList<Bombs> bombs = new ArrayList<>();

    public String isWin() {
        return win;
    }

    public GameManager() {
        for (int i = 0 ; i< 10; i++){
            for (int j = 0 ; j< 10; j++){
                myData[i][j] = new Tile();
                computerData[i][j] = new Tile();

            }
        }


    }
    public Tile getMyTile(int i, int j) {
        return myData[i][j];

    }
    public void setMyTileC(int i, int j) {
        myData[i][j].setTileColor("-fx-background-color: #ff7c7c");


    }
    public Tile getoppTile(int i, int j) {
        return computerData[i][j];

    }
    public void setoppTileC(int i, int j) {
        computerData[i][j].setTileColor("-fx-background-color: #ff7c7c");


    }
    public void plaeoppships(){
        if (pos){
            pos = false;
            int shipsplaced = 0;
            while (shipsplaced <10){
                int x = randnum(0,9);
                int y = randnum(0,9);
                if(computerData[x][y].getOwner() == 0){
                    computerData[x][y].setOwner(1);
                    System.out.println(x+ "+" +y);
                    shipsplaced++;
                    computerData[x][y].setTileColor("-fx-background-color: #00FF00 ");
                }



            }
        }

    }

    public void placeship(int x, int y){
        if (Myshipsplaced <10){

            if(myData[x][y].getOwner() == 0){
                myData[x][y].setOwner(1);
                Myshipsplaced++;

                myData[x][y].setTileColor("-fx-background-color: #00FF00 ");
            }



        }
    }



    public int randnum(int min, int max){
        int randomInt = (int)(Math.random() * (max - min + 1)) + min;
        return randomInt;
    }

    public String comboardtouch(int x, int y){
        if(Myshipsplaced==10){
            checkkIfWon();
            if (win.equals("You")){
                return "you Won";
            }
            if (win.equals("com")){
                return "Com Won";
            }
            if(!computerData[x][y].isHit()){
                if (computerData[x][y].getOwner() == 1){
                    computerData[x][y].setTileColor("-fx-background-color: #FF0000 ");
                    computerData[x][y].setOwner(2);
                    computerData[x][y].setHit(true);
                    checkkIfWon();
                    checkkIfWon();

                    return "hit";
                }else {
                    computerData[x][y].setTileColor("-fx-background-color: #000000  ");
                    computerData[x][y].setHit(true);
                    checkkIfWon();
                    checkkIfWon();

                    return "miss";
                }

            }
            return "already hit";
        }
        return "Need to place all 10 ship first";

    }

    public String meboardTouch(){
        System.out.println(Myshipsplaced);
        if(Myshipsplaced==10) {
            checkkIfWon();

            if (win.equals("You")){
                return "you Won";
            }
            if (win.equals("com")){
                return "Com Won";
            }
            int hit = 0;
            while (hit == 0) {
                int x = randnum(0, 9);
                int y = randnum(0, 9);
                if (!myData[x][y].isHit()) {
                    if (myData[x][y].getOwner() == 1) {
                        myData[x][y].setTileColor("-fx-background-color: #FF0000 ");
                        myData[x][y].setOwner(2);
                        myData[x][y].setHit(true);

                        hit++;
                        checkkIfWon();

                        return "hit";
                    } else {
                        myData[x][y].setTileColor("-fx-background-color: #000000  ");
                        myData[x][y].setHit(true);
                        hit++;
                        checkkIfWon();

                        return "miss";
                    }

                }
            }
        }


        return "error1";
    }


    public void checkkIfWon(){
        int mewon=0;
        int youwon=0;
        for (int i = 0 ; i< 10; i++){
            for (int j = 0 ; j< 10; j++){
                if(myData[i][j].getOwner()==1){
                 mewon++;
                }
                if(computerData[i][j].getOwner()==1){
                    youwon++;
                }
            }
        }
        if (mewon ==0 ){
            win = "com";
        }else if (youwon == 0){
            win= "You";
        }


    }
    public void reset(){
         myData = new Tile[10][10];
         computerData = new Tile[10][10];
        for (int i = 0 ; i< 10; i++){
            for (int j = 0 ; j< 10; j++){
                myData[i][j] = new Tile();
                computerData[i][j] = new Tile();

            }
        }
        Myshipsplaced = 0;
         win = "q";
         pos = true;
    }





}
