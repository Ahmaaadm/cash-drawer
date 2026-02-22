package com.example.cashdrawer;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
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

        // Add Enter key listener
        cashAmount.setOnKeyPressed(this::handleEnterKey);
        cashDetails.setOnKeyPressed(this::handleEnterKey);
        employerComboBox.setOnKeyPressed(this::handleEnterKey);
    }

    private void handleEnterKey(KeyEvent event) {
        if (event.getCode() == KeyCode.ENTER) {
            handleSave();
        }
    }

    public void handleCancel(){
        Stage localStage = (Stage) cashAmount.getScene().getWindow();
        localStage.close();
    }

    public void loadExchangeRate() {
        Properties props1 = new Properties();
        try (FileInputStream fis1 = new FileInputStream("src/main/resources/com/example/cashdrawer/dollarRate.properties")) {
            props1.load(fis1);
            exchangeRate = Integer.parseInt(props1.getProperty("dollarRate"));
            System.out.println("RATE: " + exchangeRate);
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

//    public void handleSave() {
//        try {
//            loadExchangeRate();
//            double amount = Double.parseDouble(cashAmount.getText());
//            String details = cashDetails.getText();
//            String employer = employerComboBox.getValue();
//
//            if (cashAmount.getText().isEmpty() || details.isEmpty() || employer == null || employer.isEmpty()) {
//                finalResponseStage(0, "You must fill all entry information", (Stage) cashDetails.getScene().getWindow());
//            } else {
//                int amountLBP = (int) (amount * exchangeRate);
//                String date = LocalDate.now().toString();
//                String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
//
//                Stage localStage = (Stage) cashAmount.getScene().getWindow();
//                if (DatabaseHelper.insertCashEntryWithResult(amount, amountLBP, employer, details, date, time)) {
//                    finalResponseStage(1, "Cash has been added successfully", localStage);
//                } else {
//                    finalResponseStage(0, "Please check your cash entry information", localStage);
//                }
//                System.out.println("Cash entry saved successfully.");
//            }
//        } catch (NumberFormatException e) {
//            System.out.println("Invalid cash amount. Please enter a valid number.");
//            finalResponseStage(0, "Invalid cash amount. Please enter a valid number.", (Stage) cashDetails.getScene().getWindow());
//        }
//    }
public void handleSave() {
    try {
        loadExchangeRate();

        // Check if any input is empty
        if (cashAmount.getText().isEmpty() || cashDetails.getText().isEmpty() || employerComboBox.getValue() == null || employerComboBox.getValue().isEmpty()) {
            finalResponseStage(0, "You must fill all entry information", (Stage) cashDetails.getScene().getWindow());
            return; // Exit the method early if any input is empty
        }

        // Validate cash amount (must be a valid number)
        double amount;
        try {
            amount = Double.parseDouble(cashAmount.getText());
        } catch (NumberFormatException e) {
            finalResponseStage(0, "Invalid cash amount. Please enter a valid number.", (Stage) cashDetails.getScene().getWindow());
            return; // Exit the method early if the cash amount is invalid
        }

        // If all inputs are valid, proceed with saving the entry
        String details = cashDetails.getText();
        String employer = employerComboBox.getValue();
        int amountLBP = (int) (amount * exchangeRate);
        String date = LocalDate.now().toString();
        String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));

        Stage localStage = (Stage) cashAmount.getScene().getWindow();
        if (DatabaseHelper.insertCashEntryWithResult(amount, amountLBP, employer, details, date, time)) {
            finalResponseStage(1, "Cash has been added successfully", localStage);
        } else {
            finalResponseStage(0, "Please check your cash entry information", localStage);
        }
        System.out.println("Cash entry saved successfully.");

    } catch (Exception e) {
        System.out.println("An unexpected error occurred: " + e.getMessage());
        finalResponseStage(0, "An unexpected error occurred. Please try again.", (Stage) cashDetails.getScene().getWindow());
    }
}

    public void finalResponseStage(int i, String textToShow, Stage parentStage){
        Stage finalStage = new Stage();
        Image icon = new Image(Objects.requireNonNull((i == 1) ? getClass().getResourceAsStream("accept.png") : getClass().getResourceAsStream("error.png")));
        ImageView imageView = new ImageView(icon);
        imageView.setFitWidth(30);
        imageView.setFitHeight(30);

        Text message = new Text(textToShow);

        Button doneButton = new Button("Done");
        doneButton.setOnAction(event -> {
            if(i == 0){
                finalStage.close();
            }else {
                finalStage.close();
                parentStage.close();
            }
//            finalStage.close();
//            parentStage.close();
        });

        HBox messageBox = new HBox(10, imageView, message);
        messageBox.setAlignment(javafx.geometry.Pos.CENTER);

        VBox root = new VBox(10, messageBox, doneButton);
        root.setAlignment(javafx.geometry.Pos.CENTER);
        root.setPadding(new javafx.geometry.Insets(10));

        Scene scene = new Scene(root, 320, 150);
        finalStage.setScene(scene);
        finalStage.setTitle("Notification");

        finalStage.getIcons().add(icon);
        finalStage.setResizable(false);
        finalStage.show();
    }
}
