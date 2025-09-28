module es.etx.mvc {
    requires javafx.controls;
    requires javafx.fxml;

    opens es.etx.mvc to javafx.fxml;
    opens es.etx.mvc.view to javafx.fxml;
    exports es.etx.mvc.controller;
    exports es.etx.mvc.view;
}
