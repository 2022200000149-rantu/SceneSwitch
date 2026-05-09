module io.github.rantusamadder.sceneswitch {
    requires javafx.controls;
    requires javafx.fxml;


    opens io.github.rantusamadder.sceneswitch to javafx.fxml;
    exports io.github.rantusamadder.sceneswitch;
}