package com.example.cashdrawer;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.util.Objects;

public class EmployerListController {

    @FXML private VBox listContainer;
    @FXML private ScrollPane scrollPane;
    private Stage stage;

    public void setStage(Stage stage) {
        this.stage = stage; // Store reference to close it later
    }

    @FXML
    public void initialize() {

        // Get employer list from DatabaseHelper
        ObservableList<String> employers = DatabaseHelper.getEmployers();

        for (String employer : employers) {
            HBox row = new HBox(15);
            row.setStyle("-fx-background-color: white; -fx-background-radius: 15; " +
                    "-fx-border-width: 0; -fx-border-color: #ddd; " +
                    "-fx-padding: 10; -fx-alignment: center-left;");

            // Employer Icon
            ImageView icon = new ImageView(new Image(getClass().getResource("/com/example/cashdrawer/user.png").toExternalForm()));
            icon.setFitWidth(35);
            icon.setFitHeight(35);

            // Employer Name
            Label nameLabel = new Label(employer);
            nameLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: #555;");

            // Empty Space to Push Button Right
            HBox emptySpace = new HBox();
            HBox.setHgrow(emptySpace, Priority.ALWAYS);

            // Delete Button
            Button deleteButton = new Button("Delete");
            deleteButton.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; " +
                    "-fx-font-size: 14px; -fx-background-radius: 15;");
            deleteButton.setOnAction(e -> {
                if(DatabaseHelper.deleteEmployer(employer)){
                    finalResponseStage(1,"employer "+employer+" has been deleted succsefully",getLocalStage());
                }else {
                    finalResponseStage(0,"employer "+employer+" not deleted",getLocalStage());
                }
                DatabaseHelper.deleteEmployer(employer);
                listContainer.getChildren().remove(row); // Remove from UI
            });

            row.getChildren().addAll(icon, nameLabel, emptySpace, deleteButton);
            listContainer.getChildren().add(row);
        }
    }
    public Stage getLocalStage(){
        Stage localStage = (Stage) listContainer.getScene().getWindow();
        return localStage;
    }



    public void finalResponseStage(int i, String textToShow, Stage parentStage){
        Stage finalStage = new Stage();
        Image icon = new Image(Objects.requireNonNull((i==1)?getClass().getResourceAsStream("accept.png"):getClass().getResourceAsStream("error.png")));
        ImageView imageView = new ImageView(icon);
        imageView.setFitWidth(30);  // Set icon width
        imageView.setFitHeight(30); // Set icon height

        // Create text message
        Text message = new Text(textToShow);

        // Create "Done" button
        Button doneButton = new Button("Done");
        doneButton.setOnAction(event -> {
            finalStage.close();
            parentStage.close();
        }); // Close window when clicked

        // Layout setup
        HBox messageBox = new HBox(10, imageView, message);
        messageBox.setAlignment(javafx.geometry.Pos.CENTER);

        VBox root = new VBox(10, messageBox, doneButton);
        root.setAlignment(javafx.geometry.Pos.CENTER);
        root.setPadding(new javafx.geometry.Insets(10));

        // Set scene
        Scene scene = new Scene(root, 320, 150);
        finalStage.setScene(scene);
        finalStage.setTitle("Notification");

        // Set window icon
        finalStage.getIcons().add(icon);

        // Show the stage
        finalStage.setResizable(false);
        finalStage.show();
    }
}
