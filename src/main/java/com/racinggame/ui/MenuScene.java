/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.racinggame.ui;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
// tooltip 
import javafx.scene.control.Tooltip;
//tooltip for each car
import javafx.util.Callback;
import javafx.scene.control.ListView;
import javafx.scene.control.ListCell;

public class MenuScene {

    private ComboBox<String> player1Car;
    private ComboBox<String> player2Car;
    private ComboBox<Integer> lapChoice;

    private Label player1Stats;
    private Label player2Stats;

    public Scene createScene() {

        Label title = new Label("RACING GAME");
        

        Label p1Label = new Label("Player 1 - Choose your car:");
        player1Car = new ComboBox<>();
        player1Car.getItems().addAll(
                "SportsCar", "Truck", "Bike"
        );
        player1Car.setValue("SportsCar");

        player1Stats = new Label();
        updateStats(player1Car, player1Stats);

        Label p2Label = new Label("Player 2 - Choose your car:");
        player2Car = new ComboBox<>();
        player2Car.getItems().addAll(
                "SportsCar", "Truck", "Bike"
        );
        player2Car.setValue("Truck");

        player2Stats = new Label();
        updateStats(player2Car, player2Stats);

        player1Car.setOnAction(e ->
                updateStats(player1Car, player1Stats)
        );

        player2Car.setOnAction(e ->
                updateStats(player2Car, player2Stats)
        );
        //tooltip for each item in choose box
        player1Car.setCellFactory(new Callback<ListView<String>, ListCell<String>>() {

    @Override
    public ListCell<String> call(ListView<String> list) {

        return new ListCell<String>() {

            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                    setTooltip(null);}
                else {
                    setText(item);

                    if (item.equals("SportsCar")) 
                        setTooltip(new Tooltip("Speed: 300 | Handling: 100"));
                     else if (item.equals("Truck")) 
                        setTooltip(new Tooltip("Speed: 180 | Handling: 50"));
                     else if (item.equals("Bike")) 
                        setTooltip(new Tooltip("Speed: 230 | Handling: 150"));
                    
                }
            }
        };
    }
});
            player2Car.setCellFactory(new Callback<ListView<String>, ListCell<String>>() {

    @Override
    public ListCell<String> call(ListView<String> list) {

        return new ListCell<String>() {

            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                    setTooltip(null);
                } else {
                    setText(item);

                    switch (item) {
                        case "SportsCar":
                            setTooltip(new Tooltip("Speed: 300 | Handling: 100"));
                            break;
                        case "Truck":
                            setTooltip(new Tooltip("Speed: 180 | Handling: 50"));
                            break;
                        case "Bike":
                            setTooltip(new Tooltip("Speed: 230 | Handling: 150"));
                            break;
                        default:
                            break;
                    }
                    
                }
            }
        };
    }
});

        Label lapLabel = new Label("Choose Number of Laps:");

        lapChoice = new ComboBox<>();
        lapChoice.getItems().addAll(1, 3, 5);
        lapChoice.setValue(3);

        Button startButton = new Button("START RACE");

        startButton.setOnAction(e -> {
            System.out.println("Player 1: " + player1Car.getValue());
            System.out.println("Player 2: " + player2Car.getValue());
            System.out.println("Laps: " + lapChoice.getValue());
        });

        VBox player1Box = new VBox(10,
                p1Label, player1Car, player1Stats
        );

        VBox player2Box = new VBox(10,
                p2Label, player2Car, player2Stats
        );

        HBox playersBox = new HBox(40,
                player1Box, player2Box
        );

        VBox root = new VBox(20,
                title,
                playersBox,
                lapLabel,
                lapChoice,
                startButton
        );

        root.setStyle("-fx-padding: 30; -fx-alignment: center;");

        return new Scene(root, 1000, 700);
    }

    private void updateStats(
            ComboBox<String> car,
            Label stats) {

        String selectedCar = car.getValue();

        switch (selectedCar) {
            case "SportsCar":
                stats.setText(
                        "Speed: 300 | Acceleration: 150 | Handling: 100"
                );  break;
            case "Truck":
                stats.setText(
                        "Speed: 180 | Acceleration: 70 | Handling: 50"
                );  break;
            case "Bike":
                stats.setText(
                        "Speed: 230 | Acceleration: 110 | Handling: 150"
                );  break;
            default:
                break;
        }
    }
}
