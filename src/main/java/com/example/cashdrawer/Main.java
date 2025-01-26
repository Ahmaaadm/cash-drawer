package com.example.cashdrawer;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class Main extends Application {


    @Override
    public void start(Stage primaryStage) throws Exception {
        StateManager.setPrimaryStage(primaryStage);// add stage to state manager class
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/cashdrawer/MenuView.fxml"));//load fxml file
        BorderPane root = loader.load();
        //load the icon for first stage
        Image icon = new Image(getClass().getResource("/com/example/cashdrawer/cash-machine.png").toExternalForm());
        primaryStage.getIcons().add(icon);

        Scene scene = new Scene(root);//setup scene
        scene.getRoot().setStyle("-fx-font-family: 'JetBrainsMono Nerd Font'");
        primaryStage.setScene(scene);
        primaryStage.setTitle("Cash Drawer Register");

        primaryStage.setMaximized(false);
        primaryStage.setResizable(false);
        primaryStage.setWidth(1294);
        primaryStage.setHeight(686);
        primaryStage.show();
        System.out.println("Width: " + primaryStage.getWidth());
        System.out.println("Height: " + primaryStage.getHeight());
    }

    public static void main(String[] args) {
        launch(args);
    }
}
