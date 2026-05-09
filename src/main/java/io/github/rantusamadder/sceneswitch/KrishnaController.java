package io.github.rantusamadder.sceneswitch;

import javafx.fxml.FXML;

public class KrishnaController {
    @FXML
    public void krishnaLabelClicked () {
        IO.println("Krishna Label Clicked");
        HelloApplication.changeScene("ram");
    }
}
