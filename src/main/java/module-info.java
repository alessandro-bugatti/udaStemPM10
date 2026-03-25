module net.imparando.udastempm10 {
    requires javafx.controls;
    requires javafx.fxml;


    opens net.imparando.udastempm10 to javafx.fxml;
    exports net.imparando.udastempm10;
}