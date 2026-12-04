package com.quizmaven;

import java.util.Random;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;

public class GameController {

    @FXML
    private Label handleInputCom;

    @FXML
    private Label handleInputPlayer;

    @FXML
    private Label handleResultGame;

    @FXML
    private Label handleSkorCom;

    @FXML
    private Label handleSkorPlayer;

    private int skorPlayer = 0;
    private int skorCom = 0;

    private final String[] input = {"Batu", "Gunting", "Kertas"};
    private final Random random = new Random();

    @FXML
    public void initialize() {
        handleResultGame.setText("Silakan Pilih");
    }

    @FXML
    void handleButtonBatu(MouseEvent event) {
        mainkan("Batu");
    }

    @FXML
    void handleButtonGunting(MouseEvent event) {
        mainkan("Gunting");
    }

    @FXML
    void handleButtonKertas(MouseEvent event) {
        mainkan("Kertas");
    }

    private void mainkan(String inputPlayer) {
        String inputCom = input[random.nextInt(input.length)];

        handleInputPlayer.setText(inputPlayer);
        handleInputCom.setText(inputCom);

        if (inputPlayer.equals(inputCom)) {
            handleResultGame.setText("Draw!");
        } else if (
            (inputPlayer.equals("Batu") && inputCom.equals("Gunting")) ||
            (inputPlayer.equals("Gunting") && inputCom.equals("Kertas")) ||
            (inputPlayer.equals("Kertas") && inputCom.equals("Batu"))
        ) {
            skorPlayer++;
            handleSkorPlayer.setText(String.valueOf(skorPlayer));
            handleResultGame.setText("Player Wins!");
        } else {
            skorCom++;
            handleSkorCom.setText(String.valueOf(skorCom));
            handleResultGame.setText("Computer Wins!");
        }
    }
}