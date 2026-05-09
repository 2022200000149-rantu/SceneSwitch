package io.github.rantusamadder.sceneswitch;

import javafx.fxml.FXML;

public class HareController {
    @FXML
    public void hareLabelClicked() {
        IO.println("Hare Label Clicked");
        HelloApplication.changeScene("krishna");
    }

}
