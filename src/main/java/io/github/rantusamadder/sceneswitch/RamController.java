package io.github.rantusamadder.sceneswitch;

import javafx.fxml.FXML;

public class RamController {
    @FXML
    public void ramLabelClicked () {
        IO.println("Ram Label Clicked");
        HelloApplication.changeScene("hare");
    }
}
