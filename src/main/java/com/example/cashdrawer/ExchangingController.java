package com.example.cashdrawer;

import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.*;
import java.util.Locale;
import java.util.Objects;
import java.util.Properties;
import java.util.ResourceBundle;

public class ExchangingController {
    private ResourceBundle resources;
    @FXML
    private Label descriptionLabel;
    @FXML
    private Button saveButton;
    @FXML
    private TextField textInput;
    @FXML
    private ImageView icon;
    @FXML
    private Button cancelButton;
    public void initialize() {
        try {
            // Load the mini dollar icon
            Image miniDollarIcon = new Image(getClass().getResource("/com/example/cashdrawer/dollar-sign.png").toExternalForm());
            icon.setImage(miniDollarIcon);

            // Load the dollar rate from properties file
            Properties props1 = new Properties();
            try (FileInputStream fis1 = new FileInputStream("src/main/resources/com/example/cashdrawer/dollarRate.properties")) {
                props1.load(fis1);
                descriptionLabel.setText("Current Rate is: " + props1.getProperty("dollarRate") + " L.L");
            } catch (FileNotFoundException ex) {
                throw new RuntimeException("Properties file not found: " + ex.getMessage(), ex);
            } catch (IOException ex) {
                throw new RuntimeException("Error loading properties file: " + ex.getMessage(), ex);
            }

            // Enable/disable Save button based on text field content
            saveButton.setDisable(textInput.getText().trim().isEmpty());
            textInput.textProperty().addListener((observable, oldValue, newValue) -> {
                saveButton.setDisable(newValue.trim().isEmpty());
            });

            // Cancel button action
            cancelButton.setOnAction(e -> {
                Stage stage = (Stage) cancelButton.getScene().getWindow();
                stage.close();
            });

            // Save button action
            saveButton.setOnAction(e -> {
                String userNewDollarRate = textInput.getText().trim();
                try {
                    // Validate if the input is a valid number
                    double rate = Double.parseDouble(userNewDollarRate);

                    // Load the properties file
                    Properties props = new Properties();
                    try (FileInputStream fis = new FileInputStream("src/main/resources/com/example/cashdrawer/dollarRate.properties")) {
                        props.load(fis);
                    }

                    // Update the dollar rate
                    props.setProperty("dollarRate", userNewDollarRate);

                    // Save the updated properties to the file
                    try (FileOutputStream fos = new FileOutputStream("src/main/resources/com/example/cashdrawer/dollarRate.properties")) {
                        props.store(fos, "Updated dollar rate");
                    }

                    // Update the UI and show success message
                    descriptionLabel.setText("Current Rate is: " + props.getProperty("dollarRate") + " L.L");
                    Stage stage = (Stage) cancelButton.getScene().getWindow();
                    finalResponseStage(1, "Dollar rate changed successfully", stage);
                } catch (NumberFormatException ex) {
                    // Show error message if the input is invalid
                    Stage stage = (Stage) cancelButton.getScene().getWindow();
                    finalResponseStage(0, "Rate must be a number", stage);
                } catch (FileNotFoundException ex) {
                    throw new RuntimeException("Properties file not found: " + ex.getMessage(), ex);
                } catch (IOException ex) {
                    throw new RuntimeException("Error saving properties file: " + ex.getMessage(), ex);
                }
            });

        } catch (Exception ex) {
            // Handle any unexpected errors
            System.err.println("An unexpected error occurred during initialization: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

//    public void initialize(){
//
//        Image miniDollarIcon = new Image(getClass().getResource("/com/example/cashdrawer/dollar-sign.png").toExternalForm());
//        icon.setImage(miniDollarIcon);
//        Properties props1 = new Properties();
//        FileInputStream fis1 = null;
//        try {
//            fis1 = new FileInputStream("src/main/resources/com/example/cashdrawer/dollarRate.properties");
//        } catch (FileNotFoundException ex) {
//            throw new RuntimeException(ex);
//        }
//        try {
//            props1.load(fis1);
//        } catch (IOException ex) {
//            throw new RuntimeException(ex);
//        }
//        try {
//            fis1.close();
//        } catch (IOException ex) {
//            throw new RuntimeException(ex);
//        }
//        descriptionLabel.setText("Current Rate is : "+props1.getProperty("dollarRate")+" L.L");
//
////        resources = ResourceBundle.getBundle("com/example/cashdrawer/dollarRate", Locale.getDefault());  // Assuming you have the "messages" properties file
////
////        descriptionLabel.setText("Current Rate is : "+resources.getString("dollarRate")+" L.L");
//
//        saveButton.setDisable(textInput.getText().trim().isEmpty());
//
//        // Listener to enable/disable Save button based on text field content
//        textInput.textProperty().addListener((observable, oldValue, newValue) -> {
//            saveButton.setDisable(newValue.trim().isEmpty());
//        });
//
//        cancelButton.setOnAction(e-> {
//            Stage stage = (Stage) cancelButton.getScene().getWindow();
//            stage.setOnShown(event -> {
//
//            });
//            stage.close();
//        });
//
//        saveButton.setOnAction(e -> {
//            String userNewDollarRate = textInput.getText();
//            if(isValidNumber(userNewDollarRate)){
//                System.out.println("true text");
//                Properties props = new Properties();
//                FileInputStream fis = null;
//                try {
//                    fis = new FileInputStream("src/main/resources/com/example/cashdrawer/dollarRate.properties");
//                } catch (FileNotFoundException ex) {
//                    throw new RuntimeException(ex);
//                }
//                try {
//                    props.load(fis);
//                } catch (IOException ex) {
//                    throw new RuntimeException(ex);
//                }
//                try {
//                    fis.close();
//                } catch (IOException ex) {
//                    throw new RuntimeException(ex);
//                }
//                props.setProperty("dollarRate", userNewDollarRate);
//                descriptionLabel.setText("Current Rate is : "+props.getProperty("dollarRate")+" L.L");
//
//                FileOutputStream fos = null;
//                try {
//                    fos = new FileOutputStream("src/main/resources/com/example/cashdrawer/dollarRate.properties");
//                } catch (FileNotFoundException ex) {
//                    throw new RuntimeException(ex);
//                }
//                try {
//                    props.store(fos, "Your comments");
//                } catch (IOException ex) {
//                    throw new RuntimeException(ex);
//                }
//                try {
//                    fos.close();
//                } catch (IOException ex) {
//                    throw new RuntimeException(ex);
//                }
//                Stage stage = (Stage) cancelButton.getScene().getWindow();
//                finalResponseStage(1,"dollar Rate Changed Succesfully",stage);
//            }else {
//                Stage stage = (Stage) cancelButton.getScene().getWindow();
//                finalResponseStage(0,"dollar Rate cannot change because is contain letter",stage);
////                showErrorStage(stage);
//            }
//
//        });
//    }

    public static boolean isValidNumber(String input) {
        // Regular expression to match numeric values, including decimal numbers and negative values
        String regex = "-?\\d+(\\.\\d+)?";

        // Check if the input matches the pattern
        return input.matches(regex);
    }
    public static void showErrorStage(Stage ownerStage) {
        // Create a new Stage for the error modal
        Stage errorStage = new Stage();
        errorStage.setTitle("Input Error");



        // Create the error content
        Button closeButton = new Button("OK");
        closeButton.setOnAction(e -> errorStage.close());  // Close the error window when clicked

        StackPane errorLayout = new StackPane();
        errorLayout.getChildren().add(closeButton);

        Scene errorScene = new Scene(errorLayout, 250, 150);
        errorStage.setScene(errorScene);

        // Show the error stage
        errorStage.show();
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
            if(i == 0){
                finalStage.close();
            }
            else{
                finalStage.close();
                parentStage.close();
            }
//            finalStage.close();
//            parentStage.close();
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
