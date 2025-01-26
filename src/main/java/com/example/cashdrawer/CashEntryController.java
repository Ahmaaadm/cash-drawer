package com.example.cashdrawer;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.Properties;

public class CashEntryController {
    @FXML
    private TextField cashAmount;

    @FXML
    private TextField cashDetails;

    @FXML
    private ComboBox<String> employerComboBox;

    @FXML
    private Button saveButton;

    @FXML
    private Button cancelButton;
    @FXML
    private int exchangeRate;

    public void initialize(){
        ObservableList<String> employers = DatabaseHelper.getEmployers();
        System.out.println(employers.toString());
        employerComboBox.setItems(employers);
        employerComboBox.setMaxWidth(Double.MAX_VALUE);

    }

    public void handleCancel(){
        Stage localStage = (Stage)cashAmount.getScene().getWindow();
        localStage.close();
    }

    public void loadExchangeRate() {
        Properties props1 = new Properties();
        FileInputStream fis1 = null;
        try {
            fis1 = new FileInputStream("src/main/resources/com/example/cashdrawer/dollarRate.properties");
        } catch (FileNotFoundException ex) {
            throw new RuntimeException(ex);
        }
        try {
            props1.load(fis1);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
        try {
            fis1.close();
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
        exchangeRate = Integer.parseInt(props1.getProperty("dollarRate"));
        System.out.println("RATE: "+exchangeRate);
    }
    public void handleSave() {
        try {
            loadExchangeRate();
            double amount = Double.parseDouble(cashAmount.getText());
            String details = cashDetails.getText();
            String employer = employerComboBox.getValue();
            if (cashAmount.getText().isEmpty() || details.isEmpty() || employer == null || employer.isEmpty()) {
                finalResponseStage(0, "You must fill all entry information", (Stage) cashDetails.getScene().getWindow());
            }
            else{
                // Convert amount to LBP using the extracted exchange rate
                int amountLBP = (int) (amount * exchangeRate);

                // Get current date and time
                String date = LocalDate.now().toString();
                String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));

                // Insert into database
                Stage localStage = (Stage)cashAmount.getScene().getWindow();
                if (DatabaseHelper.insertCashEntryWithResult(amount, amountLBP, employer, details, date, time)) {
                    finalResponseStage(1, "Cash has been added succesfully", localStage);
                } else {
                    finalResponseStage(0, "please check your cash entry information", localStage);
                }
                System.out.println("Cash entry saved successfully.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid cash amount. Please enter a valid number.");
            finalResponseStage(0, "You must fill all entry information", (Stage) cashDetails.getScene().getWindow());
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
