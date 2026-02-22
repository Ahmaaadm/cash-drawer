package com.example.cashdrawer;

import javafx.animation.FadeTransition;
import javafx.animation.PauseTransition;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Properties;
import java.util.ResourceBundle;

public class MenuController {

    @FXML private VBox centerContainer;
    @FXML
    private ImageView homePoster;
    // UI elements from the FXML file
    @FXML
    private Label welcomeLabel;

    @FXML
    private Button actionButton1;

    @FXML
    private Button actionButton2;

    @FXML
    private MenuItem firstOption;

    @FXML
    private MenuItem secondOption;


    @FXML
    private Menu fileMenu;
    @FXML
    private Menu helpMenu;
    @FXML
    private Text miniMarketTitle;
    @FXML
    private ImageView iconForMachine;
    @FXML
    private Text dollarPriceHome;
    @FXML private Text dayText;
    @FXML private Text dayNumber;
    @FXML private HBox dollarPriceLayout;
    @FXML private HBox leftOneHBox;
    @FXML private HBox HBoxDayText;
    @FXML private HBox HBoxDayNumber;
    @FXML private HBox cashedDollarPerDay;
    @FXML private HBox cashedDollarPerDayLBP;
    @FXML private Text cashedDollarText;
    @FXML private Text cashedDollarTextLBP;
    @FXML private Text monthlyUSD;
    @FXML private Text monthlyLBP;


    @FXML
    private TableView<CashEntry> cashTableView;

    // Define TableColumns for each field
    @FXML
    private TableColumn<CashEntry, Integer> idColumn;
    @FXML
    private TableColumn<CashEntry, String> amountLBPColumn;
    @FXML
    private TableColumn<CashEntry, Double> amountUSDColumn;
    @FXML
    private TableColumn<CashEntry, String> employerColumn;
    @FXML
    private TableColumn<CashEntry, String> detailsColumn;
    @FXML
    private TableColumn<CashEntry, String> cashDayColumn;
    @FXML
    private TableColumn<CashEntry, String> cashTimeColumn;
    @FXML private TableColumn<CashEntry, Void> deleteColumn;
    @FXML private VBox rightVBox;
    @FXML private Button buttonAddEntry;
    @FXML private VBox lastVboxContainer;

    private ResourceBundle resources;
    public void initialize() {
//        showNotification(mainBorder,"hello",2);
        setData();
        Image addEntryIconImage = new Image(getClass().getResource("/com/example/cashdrawer/plus.png").toExternalForm());
        ImageView imageViewForEntryIcon = new ImageView(addEntryIconImage);
        imageViewForEntryIcon.setFitWidth(30);
        imageViewForEntryIcon.setFitHeight(30);
        buttonAddEntry.setGraphic(imageViewForEntryIcon);

        dayText.setText(getCurrentDayName());
        dayNumber.setText(getCurrentDateFormatted());
        resources = ResourceBundle.getBundle("com/example/cashdrawer/messages", Locale.getDefault());  // Assuming you have the "messages" properties file
        Image iconMachine = new Image(getClass().getResource("/com/example/cashdrawer/cash-machine.png").toExternalForm());
        iconForMachine.setImage(iconMachine);
        iconForMachine.setFitHeight(50);
        iconForMachine.setFitWidth(50);
        animateNode(dollarPriceLayout);
        animateNode(cashedDollarPerDayLBP);
        animateNode(HBoxDayText);
        animateNode(leftOneHBox);
        animateNode(HBoxDayNumber);
        animateNode(cashedDollarText);
        animateNode(cashedDollarPerDay);
        animateNode(lastVboxContainer);
//        animateNode(cashTableView);
    }
    public void setData(){
        dayText.setText(getCurrentDayName());
        dayNumber.setText(getCurrentDateFormatted());
        cashedDollarText.setText("Total Cash Today: "+DatabaseHelper.getTotalCashByDate(getCurrentDateFormatted())+" USD");
        String currentUSDText = DatabaseHelper.getTotalCashByDate(getCurrentDateFormatted());

        Double currentLBP = Double.parseDouble(currentUSDText);
        int finalCurrentLBP = (int) Math.round(currentLBP);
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
        //set the current dollar rate
        dollarPriceHome.setText("$ = "+props1.getProperty("dollarRate")+" L.L");

        //set total LBP per day
        int dollarRate = Integer.parseInt(props1.getProperty("dollarRate"));  // Convert String to int
        finalCurrentLBP *= dollarRate;
        System.out.println("======>"+finalCurrentLBP);
        cashedDollarTextLBP.setText("Total LBP: "+formatLBP(String.valueOf(finalCurrentLBP))+" L.L");

        //set the monthly cash entry for USD and LBP currency
        monthlyUSD.setText(DatabaseHelper.getTotalCashByMonth(getCurrentMonth()));
        Double monthlylbpCurrent = Double.parseDouble(DatabaseHelper.getTotalCashByMonth(getCurrentMonth()));
        monthlylbpCurrent *= dollarRate;
        DecimalFormat df = new DecimalFormat("#,###"); // Format with commas
        monthlyLBP.setText(df.format(monthlylbpCurrent));
        setTableData();
    }
    public void setDollarRateText(){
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
        dollarPriceHome.setText("$ = "+props1.getProperty("dollarRate")+" L.L");
    }

    private void loadLanguage(Locale local){
        resources = ResourceBundle.getBundle("com/example/cashdrawer/messages", local);
        miniMarketTitle.setText(resources.getString("mini_market_title"));
        welcomeLabel.setText(resources.getString("welcome_message"));
        actionButton1.setText(resources.getString("action_1"));
        actionButton2.setText(resources.getString("action_2"));
        firstOption.setText(resources.getString("first_option"));
        secondOption.setText(resources.getString("second_option"));
        fileMenu.setText(resources.getString("file_menu"));
        helpMenu.setText("Employer");
    }

    public void handleFirstOption() {
        System.out.println("First Option Selected");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/cashdrawer/MenuView.fxml"));
            Scene firstScene = new Scene(loader.load());
            Stage currentStage = new Stage();
            currentStage.setScene(null);
            currentStage.setMaximized(true);
            currentStage.setResizable(true);
            currentStage.setScene(firstScene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void handleSecondOption() {
        initialize();
    }

    public void openChangeDollarStage(){
        Stage dollarStage = new Stage();
        dollarStage.setMaxHeight(300);
        dollarStage.setMaxWidth(300);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/cashdrawer/ChangingRateView.fxml"));
        Scene newScene = null;
        try {
            newScene = new Scene(loader.load());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        dollarStage.setScene(newScene);
        dollarStage.setTitle("Dollar rate");
        Image icon = new Image(getClass().getResource("/com/example/cashdrawer/dollarIcon.png").toExternalForm());
        dollarStage.getIcons().add(icon);
        dollarStage.setResizable(false);
        dollarStage.setMaximized(false);
        dollarStage.setWidth(300);  // Set the desired width
        dollarStage.setHeight(300);
        dollarStage.showAndWait();
        setData();


    }
    public void refreshData(){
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
        dollarPriceHome.setText("$ = "+props1.getProperty("dollarRate")+" L.L");

        String currentUSDText = DatabaseHelper.getTotalCashByDate(getCurrentDateFormatted());

        Double currentLBP = Double.parseDouble(currentUSDText);
        int finalCurrentLBP = (int) Math.round(currentLBP);
        int dollarRate = Integer.parseInt(props1.getProperty("dollarRate"));  // Convert String to int
        finalCurrentLBP *= dollarRate;
        System.out.println("======>"+finalCurrentLBP);
        cashedDollarTextLBP.setText("Total LBP: "+String.valueOf(finalCurrentLBP)+" L.L");
        animateNode(cashedDollarPerDayLBP);
    }
    public void refreshUSDLBP() {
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
        cashedDollarText.setText("Total Cash Today: " + DatabaseHelper.getTotalCashByDate(getCurrentDateFormatted()) + " USD");
        System.out.println(getCurrentDateFormatted());

        String currentUSDText = DatabaseHelper.getTotalCashByDate(getCurrentDateFormatted());

        try {
            double currentLBP = Double.parseDouble(currentUSDText);
            int finalCurrentLBP = (int) Math.round(currentLBP);

            int dollarRate = Integer.parseInt(props1.getProperty("dollarRate"));  // Convert String to int
            finalCurrentLBP *= dollarRate;

            System.out.println("======>" + finalCurrentLBP);
            cashedDollarTextLBP.setText("Total LBP: " + finalCurrentLBP + " L.L");
        } catch (NumberFormatException e) {
            System.out.println("Error parsing cash values: " + e.getMessage());
        }
    }

    public void handleAddEmployer(){
        Stage employerStage = new Stage();
//        employerStage.setMaxHeight(220);
//        employerStage.setMaxWidth(260);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/cashdrawer/addEmployerView.fxml"));
        Scene newScene = null;
        try {
            newScene = new Scene(loader.load());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        employerStage.setScene(newScene);
        employerStage.setTitle("Dollar rate");
        Image icon = new Image(getClass().getResource("/com/example/cashdrawer/dollarIcon.png").toExternalForm());
        employerStage.getIcons().add(icon);
        employerStage.setResizable(false);
        employerStage.setMaximized(false);
        employerStage.setWidth(300);  // Set the desired width
        employerStage.setHeight(300);
        employerStage.showAndWait();
        setData();
    }

    public void handleCashEntryAdd(){
        Stage cashEntry = new Stage();
        cashEntry.setMaxHeight(500);
        cashEntry.setMaxWidth(500);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/cashdrawer/cash_entry.fxml"));
        Scene newScene = null;
        try {
            newScene = new Scene(loader.load());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        cashEntry.setScene(newScene);
        cashEntry.setTitle("Add Cash");
        Image icon = new Image(getClass().getResource("/com/example/cashdrawer/dollarIcon.png").toExternalForm());
        cashEntry.getIcons().add(icon);
        cashEntry.setResizable(false);
        cashEntry.setMaximized(false);
        cashEntry.setWidth(400);  // Set the desired width
        cashEntry.setHeight(400);
//        cashEntry.initStyle(StageStyle.UNDECORATED);
        cashEntry.showAndWait();
//        refreshUSDLBP();
        setData();
    }

    public static String getCurrentDayName() {
        return LocalDate.now().getDayOfWeek().toString(); // e.g., MONDAY
    }

    // Get the current date in YYYY-M-D format (e.g., 2025-5-3)
    public static String getCurrentDateFormatted() {
        return LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }

    public void handleOpenEmployerStage() {
        Stage ListEmployerStage = new Stage();
        ListEmployerStage.setMaxHeight(400);
        ListEmployerStage.setMaxWidth(400);
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/cashdrawer/EmployerList.fxml"));
        Scene newScene = null;
        try {
            newScene = new Scene(loader.load());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        ListEmployerStage.setScene(newScene);
        ListEmployerStage.setTitle("Employers");
        Image icon = new Image(getClass().getResource("/com/example/cashdrawer/user.png").toExternalForm());
        ListEmployerStage.getIcons().add(icon);
        ListEmployerStage.setResizable(false);
        ListEmployerStage.setMaximized(false);
        ListEmployerStage.setWidth(400);  // Set the desired width
        ListEmployerStage.setHeight(400);
        ListEmployerStage.showAndWait();
        setData();
    }


    public void animateNode(Node node){
        FadeTransition fadeIn = new FadeTransition(Duration.seconds(2), node);
        fadeIn.setFromValue(0);
        fadeIn.setToValue(2);
        fadeIn.play();
    }
    public static String formatLBP(String amount) {
        try {
            long number = Long.parseLong(amount); // Convert string to number
            NumberFormat formatter = NumberFormat.getInstance(Locale.US); // Use US locale for comma separation
            return formatter.format(number);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format: " + amount);
            return amount; // Return original if invalid
        }
    }
    public static String getCurrentMonth() {
        return LocalDate.now().format(DateTimeFormatter.ofPattern("MM"));
    }

    public static void showNotification(Pane parent, String message, double durationInSeconds) {
        Label notification = new Label(message);
        notification.setStyle("-fx-background-color: black; -fx-text-fill: white; -fx-padding: 10px; "
                + "-fx-border-radius: 5px; -fx-background-radius: 5px;");

        parent.getChildren().add(notification);

        // Auto-remove notification after the specified duration
        PauseTransition delay = new PauseTransition(Duration.seconds(durationInSeconds));
        delay.setOnFinished(event -> parent.getChildren().remove(notification));
        delay.play();
    }
    public static String getCurrentDay() {
        LocalDate currentDate = LocalDate.now();  // Get the current date
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd");  // Format to two digits
        return currentDate.format(formatter);  // Returns the day as "01", "12", etc.
    }
    public void setTableData(){
        idColumn.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getId()).asObject());
        amountLBPColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getFormattedAmountLBP()));
        amountUSDColumn.setCellValueFactory(cellData -> new SimpleDoubleProperty(cellData.getValue().getAmountUSD()).asObject());
        employerColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEmployer()));
        detailsColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getDetails()));
        cashDayColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCashDay()));
        cashTimeColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCashTime()));

        // Set up the delete button in the TableView
        deleteColumn.setCellFactory(param -> new TableCell<CashEntry, Void>() {
            private final Button deleteButton = new Button();
            private final Image deleteImage = new Image(getClass().getResource("/com/example/cashdrawer/delete.png").toExternalForm());
            private final ImageView deleteImageView = new ImageView(deleteImage);

            {
                deleteImageView.setFitHeight(20); // Set the size of the icon
                deleteImageView.setFitWidth(20);
                deleteButton.setStyle("-fx-background-color: transparent;");
                deleteButton.setGraphic(deleteImageView); // Set the image as the button graphic

                deleteButton.setOnAction(event -> {
                    CashEntry entry = getTableRow().getItem();
                    if (entry != null) {
                        DatabaseHelper.deleteCashEntryById(entry.getId());
                        getTableView().getItems().remove(entry);  // Remove the entry from the TableView
                    }
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (!empty) {
                    setGraphic(deleteButton);  // Set the delete button with image in the cell
                } else {
                    setGraphic(null);
                }
            }
        });

        // Fetch data from the database and set it to the TableView
        ObservableList<CashEntry> data = DatabaseHelper.fetchCashEntriesByDay(getCurrentDay());
        cashTableView.setItems(data);
        animateNode(cashTableView);
    }
    public void openSearchStage()  {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/cashdrawer/CashSearch.fxml"));
        StackPane root = null; // Load the FXML
        try {
            root = loader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Scene scene = new Scene(root, 1294, 686); // Stage size smaller than 1300x690

        Stage stage = new Stage();
        stage.setTitle("Cash Search");
        stage.setScene(scene);
        stage.show();
    }

}

