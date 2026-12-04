package com.quizmaven;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class OpeningController {

    @FXML
    void handleStartGame(ActionEvent event) throws IOException {
        App.setRoot("game");
    }
}