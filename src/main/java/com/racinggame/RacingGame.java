
/*package com.racinggame;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class RacingGame extends Application {

    @Override
    public void start(Stage stage) {

        Label welcomeLabel = new Label("Welcome to Racing Game!");

        StackPane root = new StackPane();
        root.getChildren().add(welcomeLabel);

        Scene scene = new Scene(root, 800, 500);

        stage.setTitle("Racing Game");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}*/

package com.racinggame;

import com.racinggame.ui.MenuScene;
import javafx.application.Application;
import javafx.stage.Stage;

public class RacingGame extends Application {

    @Override
    public void start(Stage stage) {

        MenuScene menu = new MenuScene();

        stage.setTitle("Hot Wheels");
        stage.setScene(menu.createScene());
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}


