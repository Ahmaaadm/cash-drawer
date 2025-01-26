package com.example.cashdrawer;

import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Button;
import javafx.fxml.FXML;

import java.io.IOException;

public class SecondController {

    @FXML
    private Button goBackButton;

//    public void initialize() {
//        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/cashdrawer/SecondView.fxml"));
//        Scene menuScene = null;
//        try {
//            menuScene = new Scene(loader.load());
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//        Stage currentStage = StateManager.getPrimaryStage();
//        currentStage.setScene(null);
//        currentStage.setScene(menuScene);
//        currentStage.setMaximized(true);
//    }

//    @FXML
//    public void handleBack() {
//        try {
//            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/cashdrawer/MenuView.fxml"));
//            Scene menuScene = new Scene(loader.load());
//            Stage currentStage = StateManager.getPrimaryStage();
//            currentStage.setScene(null);
//            currentStage.setScene(menuScene);
//            currentStage.setMaximized(true);
//            currentStage.setResizable(true);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
    public void handleFirstOption() {
        System.out.println("First Option Selected");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/cashdrawer/MenuView.fxml"));
            Scene firstScene = new Scene(loader.load());

            Stage currentStage = StateManager.getPrimaryStage();
            currentStage.setScene(null);

            currentStage.setScene(firstScene);
            currentStage.setResizable(true);
            currentStage.setResizable(true);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void handleSecondOption() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/cashdrawer/SecondView.fxml"));
            Scene secondScene = new Scene(loader.load());
            Stage currentStage = StateManager.getPrimaryStage();
            currentStage.setScene(secondScene);
            currentStage.setResizable(true);
            currentStage.setResizable(true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void newStageButton() {
        try {
            // Create a new stage
            Stage newStage = new Stage();

            // Set a title for the new stage
            newStage.setTitle("New Stage");

            // Create a layout and a scene for the new stage
            VBox layout = new VBox();
            layout.setSpacing(10);
            layout.setAlignment(Pos.CENTER);
            Label label = new Label("This is a new stage!");
            Button closeButton = new Button("Close");
            closeButton.setOnAction(event -> newStage.close());

            layout.getChildren().addAll(label, closeButton);
            Scene scene = new Scene(layout, 300, 200);

            // Set the scene to the stage
            newStage.setScene(scene);

            // Show the new stage
            newStage.show();
        } catch (Exception e) {
            // Handle the exception and print the stack trace
            e.printStackTrace();
            // Optionally, show an alert dialog with the error message
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("An error occurred");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }

}
