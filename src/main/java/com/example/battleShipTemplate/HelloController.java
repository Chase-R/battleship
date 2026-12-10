package com.example.battleShipTemplate;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;

public class HelloController {

    @FXML
    public GridPane gpPlayer;

    @FXML
    public GridPane gpComputer;

    @FXML
    public Button rstrtbtt;
    public Button strbtt;
    public ListView attak;
    public Label lblPlayerStatus;
    public Label lblComputerStatus;

    // Each board has its own array of buttons.
    private Button[][] playerBtn = new Button[10][10];
    private Button[][] computerBtn = new Button[10][10];
    public GameManager manager = new GameManager();
    public boolean yes = false;
    public int ship = 1;




    public void btnStart(ActionEvent actionEvent) {
        strbtt.setVisible(false);

        // Clear the grids so clicking Start again does not stack buttons.
        gpPlayer.getChildren().clear();
        gpComputer.getChildren().clear();

        // Handle clicks on the player's board.
        EventHandler<MouseEvent> placeShip =
                new EventHandler<MouseEvent>() {

                    @Override
                    public void handle(MouseEvent event) {
                        int hor = 0;

                        if (event.getButton() != MouseButton.PRIMARY) {
                            hor = 1;
                        }

                        Button b = (Button) event.getSource();

                        int row = GridPane.getRowIndex(b);
                        int col = GridPane.getColumnIndex(b);

                        System.out.println(
                                "Place ship: " + row + ", " + col);
                        manager.placeship(row,col,hor);

                        // TODO: Code Anything Related to Clicking on Your Board (on left side)

                        update();
                    }
                };

        // Handle clicks on the computer's board.
        EventHandler<MouseEvent> dropBomb =
                new EventHandler<MouseEvent>() {

                    @Override
                    public void handle(MouseEvent event) {

                        if (event.getButton() != MouseButton.PRIMARY) {
                            return;
                        }

                        Button b = (Button) event.getSource();

                        int row = GridPane.getRowIndex(b);
                        int col = GridPane.getColumnIndex(b);

                        System.out.println(
                                "Drop bomb: " + row + ", " + col);
                        lblComputerStatus.setText(manager.comboardtouch(row,col));

                        if(!lblComputerStatus.getText().equals("already hit")){
                            if(!manager.isWin().equals("You") && !manager.isWin().equals("com")){
                                lblPlayerStatus.setText(manager.meboardTouch());
                            }
                        }

                        if(manager.isWin().equals("You") || manager.isWin().equals("com")){
                            lblPlayerStatus.setText(manager.isWin() + " won");
                            lblComputerStatus.setText(manager.isWin() + " won");
                            rstrtbtt.setVisible(true);
                        }



                        // TODO: Code Anything Related to Clicking on Computer's Board (on right side)


                        update();
                    }
                };

        // Create both boards of buttons.
        for (int i = 0; i < playerBtn.length; i++) {
            for (int j = 0; j < playerBtn[i].length; j++) {

                playerBtn[i][j] = new Button("");
                playerBtn[i][j].setMinSize(30, 30);
                playerBtn[i][j].setPrefSize(30, 30);
                playerBtn[i][j].setMaxSize(30, 30);
                playerBtn[i][j].setOnMouseClicked(placeShip);

                gpPlayer.add(playerBtn[i][j], j, i);

                computerBtn[i][j] = new Button("");
                computerBtn[i][j].setMinSize(30, 30);
                computerBtn[i][j].setPrefSize(30, 30);
                computerBtn[i][j].setMaxSize(30, 30);
                computerBtn[i][j].setOnMouseClicked(dropBomb);

                gpComputer.add(computerBtn[i][j], j, i);
            }
        }

        // TODO: Reset the game data.
        // TODO: Randomly place the computer's ships.
        if(yes){
            yes=false;

            manager.reset();
        }


        manager.plaeoppships();




        update();
    }


    public void update() {

        for (int i = 0; i < playerBtn.length; i++) {
            for (int j = 0; j < playerBtn[i].length; j++) {
                playerBtn[i][j].setStyle(manager.getMyTile(i,j).getTileColor());
                computerBtn[i][j].setStyle("-fx-background-color: #0000FF");
                if (manager.getoppTile(i,j).getOwner() != 1){
                    computerBtn[i][j].setStyle(manager.getoppTile(i,j).getTileColor());
                }


                // TODO: Update the player's board.
                // Show ships, hits, and misses.

                // TODO: Update the computer's board.
                // Show hits and misses, but hide unhit ships.
            }
        }
    }


    public void comshipview(ActionEvent actionEvent) {
        for (int i = 0 ; i< playerBtn.length; i++){
            for (int j = 0 ; j< playerBtn.length; j++){
                playerBtn[i][j].setStyle(manager.getMyTile(i,j).getTileColor());

                computerBtn[i][j].setStyle(manager.getoppTile(i,j).getTileColor());

            }

        }
    }
    public int randnum(int min, int max){
        int randomInt = (int)(Math.random() * (max - min + 1)) + min;
        return randomInt;
    }

    public void btn(ActionEvent actionEvent) {
        manager.reset();

        rstrtbtt.setVisible(false);
        strbtt.setVisible(true);

        gpPlayer.getChildren().clear();
        gpComputer.getChildren().clear();

    }

    public void getAttack(){

    }
}