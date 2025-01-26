package com.example.cashdrawer;

import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.sql.SQLOutput;
import java.util.Objects;

public class empoyerController {
    @FXML
    private ImageView icon;
    @FXML
    private TextField employerTextField;
    public void initialize(){
        Image employerIcon = new Image(getClass().getResource("/com/example/cashdrawer/user.png").toExternalForm());
        icon.setImage(employerIcon);
    }

    public void handleAddEmployer(){
        System.out.println("button to add employer pressed");
        Stage stage = (Stage) icon.getScene().getWindow();
        if(employerTextField.getText().isEmpty()){
            finalResponseStage(0,"employer name cannot be empty !",stage);

        }else {
            String employerName = employerTextField.getText().trim();
            DatabaseHelper.insertEmployer(employerName);
            finalResponseStage(1,"employer has been added succsefully",stage);
        }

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
            if(i == 1){
                parentStage.close();
            }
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
