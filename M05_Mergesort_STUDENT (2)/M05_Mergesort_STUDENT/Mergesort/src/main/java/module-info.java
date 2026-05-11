module edu.farmingdale.gerstl.mergesort {
    requires javafx.controls;
    requires javafx.fxml;
    requires io.github.classgraph;
    requires com.google.gson;


    opens edu.farmingdale.gerstl.mergesort to javafx.fxml;
    exports edu.farmingdale.gerstl.mergesort;
}