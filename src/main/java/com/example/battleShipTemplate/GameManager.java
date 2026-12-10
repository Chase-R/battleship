package com.example.battleShipTemplate;

import java.util.ArrayList;
import java.util.Objects;

public class GameManager {
    private boolean shipsviewed = false;

    private Tile[][] myData = new Tile[10][10];
    private Tile[][] computerData = new Tile[10][10];
    private int Myshipsplaced = 5;
    private String win = "q";
    private boolean pos = true;
    boolean[] meleft = {false, false, false, false, false};
    boolean[] comleft = {false, false, false, false, false};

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
            int shipsplaced = 5;
            while (shipsplaced > 0){
                String name="";
                int temp = shipsplaced;
                if (shipsplaced == 2){
                    temp = 3;
                }else if (shipsplaced == 1){
                    temp = 2;
                }
                if(shipsplaced==5){
                    name="Carrier";
                } else if (shipsplaced == 4) {
                    name="Battleship";
                }else if (shipsplaced == 3) {
                    name="Cruiser";
                }else if (shipsplaced == 2) {
                    name="Submarine";
                }else if (shipsplaced == 1) {
                    name="Destroyer";
                }
                int x = randnum(0,9);
                int y = randnum(0,9);
                int hor =randnum(0,1);
                if(oppcheckHit(x,y,temp,hor)){
                    if (hor == 0){
                        for (int i = 0; i<temp; i++){
                            computerData[x][y+i].setOwner(1);
                            computerData[x][y+i].setShip(name);

                            computerData[x][y+i].setTileColor("-fx-background-color: #00FF00 ");
                        }
                    }else {
                        for (int i = 0; i<temp; i++){
                            computerData[x+i][y].setOwner(1);
                            computerData[x+i][y].setTileColor("-fx-background-color: #00FF00 ");
                            computerData[x+i][y].setShip(name);

                        }
                    }



                    shipsplaced--;
                    computerData[x][y].setTileColor("-fx-background-color: #00FF00 ");
                }



            }
        }
        int total = 0;

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (computerData[i][j].getOwner() == 1) {
                    total++;
                }
            }
        }

        System.out.println("Computer ship squares: " + total);

    }

    public void placeship(int x, int y, int hor) {
        int temp = Myshipsplaced;
        String name="";
        if (Myshipsplaced == 2){
            temp = 3;
        }else if (Myshipsplaced == 1){
            temp = 2;
        }
        if(Myshipsplaced==5){
            name="Carrier";
        } else if (Myshipsplaced == 4) {
            name="Battleship";
        }else if (Myshipsplaced == 3) {
            name="Cruiser";
        }else if (Myshipsplaced == 2) {
            name="Submarine";
        }else if (Myshipsplaced == 1) {
            name="Destroyer";
        }
        if (Myshipsplaced > 0 && Myshipsplaced <= 5) {

            if (checkHit(x, y, temp, hor)) {

                if (hor == 0) {
                    for (int i = 0; i < temp; i++) {
                        myData[x][y+i].setOwner(1);
                        myData[x][y+i].setShip(name);
                        myData[x][y+i].setTileColor("-fx-background-color: #00FF00");
                    }
                } else {
                    for (int i = 0; i < temp; i++) {
                        myData[x+i][y].setOwner(1);
                        myData[x+i][y].setShip(name);
                        myData[x+i][y].setTileColor("-fx-background-color: #00FF00");
                    }
                }

                Myshipsplaced--;
            }
        }
        int total = 0;

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (myData[i][j].getOwner() == 1) {
                    total++;
                }
            }
        }

        System.out.println("Total ship squares: " + total);
    }



    public int randnum(int min, int max){
        int randomInt = (int)(Math.random() * (max - min + 1)) + min;
        return randomInt;
    }

    public String comboardtouch(int x, int y){
        if(Myshipsplaced==0){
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
                    String k = comcheckkIfSunl();
                    return Objects.requireNonNullElse(k, "hit");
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
        if(Myshipsplaced==0) {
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
                        String k = mecheckkIfSunl();
                        return Objects.requireNonNullElse(k, "hit");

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
    public String mecheckkIfSunl(){
        boolean[] left = {false, false, false, false, false};

        String sunk = null;

        for (int i = 0 ; i< 10; i++){
            for (int j = 0 ; j< 10; j++){
                if(myData[i][j].getOwner()==1){
                    if(myData[i][j].getShip().equals("Carrier")){
                        left[0] = true;
                    } else if (myData[i][j].getShip().equals("Battleship")) {
                        left[1] = true;
                    }else if (myData[i][j].getShip().equals("Cruiser")) {
                        left[2] = true;
                    }else if (myData[i][j].getShip().equals("Submarine")) {
                        left[3] = true;
                    }else if (myData[i][j].getShip().equals("Destroyer")) {
                        left[4] = true;
                    }
                }

            }
        }
        if(!left[0]&& !meleft[0]){
            meleft[0] = true;
            return "You sunk a Carrier";
        } else if(!left[1] && !meleft[1]){
            meleft[1] = true;
            return "You sunk a Battleship";
        }else if(!left[2] && !meleft[2]){
            meleft[2] = true;
            return "You sunk a Cruiser";
        }
        else if(!left[3] && !meleft[3]){
            meleft[3] = true;
            return "You sunk a Submarine";
        }
        else if(!left[4] && !meleft[4]){
            meleft[4] = true;
            return "You sunk a Destroyer";
        }



        return sunk;
    }
    public String comcheckkIfSunl(){
        boolean[] left = {false, false, false, false, false};

        String sunk = null;

        for (int i = 0 ; i< 10; i++){
            for (int j = 0 ; j< 10; j++){
                if(computerData[i][j].getOwner()==1){
                    if(computerData[i][j].getShip().equals("Carrier")){
                        left[0] = true;
                    } else if (computerData[i][j].getShip().equals("Battleship")) {
                        left[1] = true;
                    }else if (computerData[i][j].getShip().equals("Cruiser")) {
                        left[2] = true;
                    }else if (computerData[i][j].getShip().equals("Submarine")) {
                        left[3] = true;
                    }else if (computerData[i][j].getShip().equals("Destroyer")) {
                        left[4] = true;
                    }
                }

            }
        }
        if(!left[0]&& !comleft[0]){
            comleft[0] = true;
            return "You sunk a Carrier";
        } else if(!left[1] && !comleft[1]){
            comleft[1] = true;
            return "You sunk a Battleship";
        }else if(!left[2] && !comleft[2]){
            comleft[2] = true;
            return "You sunk a Cruiser";
        }
        else if(!left[3] && !comleft[3]){
            comleft[3] = true;
            return "You sunk a Submarine";
        }
        else if(!left[4] && !comleft[4]){
            comleft[4] = true;
            return "You sunk a Destroyer";
        }



        return sunk;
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
        for (int j = 0 ; j< 5; j++){
            meleft[j]=false;

            comleft[j]=false;
        }
       
        Myshipsplaced = 5;
         win = "q";
         pos = true;
    }


    public boolean checkHit(int x, int y, int length, int hor) {
        if (hor == 0) {
            if (y + length > myData[0].length) {
                return false;
            }

            for (int i = 0; i < length; i++) {
                if (myData[x][y+i].getOwner() == 1) {
                    return false;
                }
            }
        } else {
            if (x + length > myData.length) {
                return false;
            }

            for (int i = 0; i < length; i++) {
                if (myData[x+i][y].getOwner() == 1) {
                    return false;
                }
            }
        }

        return true;
    }


    public boolean oppcheckHit(int x, int y, int length, int hor) {
        if (hor == 0) {
            if (y + length > computerData[0].length) {
                return false;
            }

            for (int i = 0; i < length; i++) {
                if (computerData[x][y+i].getOwner() == 1) {
                    return false;
                }
            }
        } else {
            if (x + length > computerData.length) {
                return false;
            }

            for (int i = 0; i < length; i++) {
                if (computerData[x+i][y].getOwner() == 1) {
                    return false;
                }
            }
        }

        return true;
    }


}
