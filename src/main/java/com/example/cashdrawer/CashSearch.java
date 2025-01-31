package com.example.cashdrawer;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class CashSearch {

    @FXML
    private DatePicker datePicker;

    @FXML
    private TableView<CashEntry> tableView;

    @FXML
    private TableColumn<CashEntry, String> columnCashDay;

    @FXML
    private TableColumn<CashEntry, String> columnCashTime;

    @FXML
    private TableColumn<CashEntry, String> columnEmployer;

    @FXML
    private TableColumn<CashEntry, String> columnAmountLBP;

    @FXML
    private TableColumn<CashEntry, String> columnAmountUSD;

    @FXML
    private TableColumn<CashEntry, String> columnDetails;

    private ObservableList<CashEntry> cashEntries;

    @FXML
    public void initialize() {
        // Initialize TableView columns
        columnCashDay.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCashDay()));
        columnCashTime.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCashTime()));
        columnEmployer.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEmployer()));
        columnAmountLBP.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getFormattedAmountLBP()));
        columnAmountUSD.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getFormattedAmountUSD()));
        columnDetails.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getDetails()));

        // Initialize the observable list
        cashEntries = FXCollections.observableArrayList();
    }

    @FXML
    private void handleLoadCashEntries() {
        LocalDate selectedDate = datePicker.getValue();
        if (selectedDate != null) {
            // Get the day in 'yyyy-MM-dd' format
            String day = selectedDate.toString();
            // Fetch the cash entries for the selected date
            ObservableList<CashEntry> data = DatabaseHelper.fetchCashEntriesByDay(day);
            updateTableView(data);
        }
    }

    // Function to update the TableView with the data
    private void updateTableView(ObservableList<CashEntry> data) {
        cashEntries.clear();
        cashEntries.addAll(data);
        tableView.setItems(cashEntries);
    }
}
