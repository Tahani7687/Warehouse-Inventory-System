package Ivannn;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

// Warehouse GUI.
public class GUI extends Application {

    @Override
    public void start(Stage stage) {
        Label title = new Label("Warehouse Inventory System");
        Label idLabel = new Label("Item ID:");
        Label nameLabel = new Label("Name:");
        Label quantityLabel = new Label("Quantity:");
        Label priceLabel = new Label("Unit Price:");

        TextField idField = new TextField();
        TextField nameField = new TextField();
        TextField quantityField = new TextField();
        TextField priceField = new TextField();

        Button addButton = new Button("Add");
        Button showButton = new Button("Show");
        TextArea output = new TextArea();

        GridPane pane = new GridPane();
        pane.setHgap(10);
        pane.setVgap(10);
        pane.setStyle("-fx-background-color: beige; -fx-padding: 20;");

        pane.add(title, 0, 0, 2, 1);
        pane.add(idLabel, 0, 1);
        pane.add(idField, 1, 1);
        pane.add(nameLabel, 0, 2);
        pane.add(nameField, 1, 2);
        pane.add(quantityLabel, 0, 3);
        pane.add(quantityField, 1, 3);
        pane.add(priceLabel, 0, 4);
        pane.add(priceField, 1, 4);
        pane.add(addButton, 0, 5);
        pane.add(showButton, 1, 5);
        pane.add(output, 0, 6, 2, 1);

        addButton.setOnAction(e -> {
            try {
                String id = idField.getText().trim();
                String name = nameField.getText().trim();
                int quantity = Integer.parseInt(quantityField.getText().trim());
                double price = Double.parseDouble(priceField.getText().trim());

                InventoryItem item = new ElectronicsItem(id, name, quantity, price, "GUI-01", 12, 220);
                Main.system.addItem(item);
                output.setText("Item added successfully.");
            } catch (Exception ex) {
                output.setText("Invalid input.");
            }
        });

        showButton.setOnAction(e -> {
            String text = Main.system.displayAllItems();
            if (text.length() == 0) {
                output.setText("No items available.");
            } else {
                output.setText(text + "------------------");
            }
        });

        Scene scene = new Scene(pane, 400, 500);
        stage.setTitle("Warehouse Inventory GUI");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
