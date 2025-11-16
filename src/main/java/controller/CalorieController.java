package controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.FoodItem;
import model.FoodLog;
import service.CalorieService;

import java.util.ArrayList;
import java.util.List;

public class CalorieController {

    @FXML private TextField foodNameField;
    @FXML private TextField caloriesField;
    @FXML private TextField servingsField;
    @FXML private Label totalLabel;
    @FXML private ListView<String> listView;

    private final List<FoodLog> logs = new ArrayList<>();
    private final CalorieService calculator = new CalorieService();

    @FXML
    protected void onAddClick() {
        try {
            String name = foodNameField.getText();
            double cal = Double.parseDouble(caloriesField.getText());
            double serv = Double.parseDouble(servingsField.getText());

            FoodItem item = new FoodItem(0, name, cal);
            FoodLog log = new FoodLog(0, 0, item, serv);
            logs.add(log);

            double total = calculator.calculateDailyTotal(logs);
            totalLabel.setText(String.format("Total calories: %.2f", total));
            listView.getItems().add(String.format("%s — %.2f servings — %.2f kcal", name, serv, log.getTotalCalories()));

            foodNameField.clear();
            caloriesField.clear();
            servingsField.clear();
        } catch (NumberFormatException e) {
            totalLabel.setText("Please enter valid numbers for calories and servings.");
        }
    }
}
