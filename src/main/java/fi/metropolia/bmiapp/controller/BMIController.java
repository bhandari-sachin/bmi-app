package fi.metropolia.bmiapp.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import java.util.Locale;

public class BMIController {

    @FXML
    private Slider heightSlider;

    @FXML
    private Slider weightSlider;

    @FXML
    private Label bmiLabel;

    @FXML
    private Label heightValueLabel;

    @FXML
    private Label weightValueLabel;

    @FXML
    private Label bmiCategoryLabel;

    @FXML
    private void initialize() {
        // Add listeners for height slider
        heightSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            heightValueLabel.setText(String.format(Locale.US, "%.0f cm", newVal.doubleValue()));
            updateBMI();
        });

        // Add listeners for weight slider
        weightSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            weightValueLabel.setText(String.format(Locale.US, "%.1f kg", newVal.doubleValue()));
            updateBMI();
        });

        // Initialize labels with default values
        heightValueLabel.setText(String.format(Locale.US, "%.0f cm", heightSlider.getValue()));
        weightValueLabel.setText(String.format(Locale.US, "%.1f kg", weightSlider.getValue()));

        // Calculate initial BMI
        updateBMI();
    }

    private void updateBMI() {
        double height = heightSlider.getValue() / 100.0;
        double weight = weightSlider.getValue();

        // Prevent division by zero
        if (height <= 0) {
            bmiLabel.setText("N/A");
            bmiCategoryLabel.setText("");
            return;
        }

        // Calculate BMI
        double bmi = weight / Math.pow(height, 2);
        String bmiFormatted = String.format(Locale.US, "%.1f", bmi);
        bmiLabel.setText(bmiFormatted);

        // Determine BMI category
        String category;
        String style;
        if (bmi < 18.5) {
            category = "Underweight";
            style = "-fx-text-fill: #3498db;";
        } else if (bmi < 25) {
            category = "Normal weight";
            style = "-fx-text-fill: #27ae60;";
        } else if (bmi < 30) {
            category = "Overweight";
            style = "-fx-text-fill: #f39c12;";
        } else {
            category = "Obese";
            style = "-fx-text-fill: #e74c3c;";
        }

        bmiCategoryLabel.setText(category);
        bmiCategoryLabel.setStyle(style + " -fx-font-weight: bold;");
    }
}