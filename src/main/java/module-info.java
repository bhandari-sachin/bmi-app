module fi.metropolia.bmiapp {
    requires javafx.controls;
    requires javafx.fxml;

    opens fi.metropolia.bmiapp.view to javafx.fxml;
    opens fi.metropolia.bmiapp.controller to javafx.fxml;

    exports fi.metropolia.bmiapp.view;
}