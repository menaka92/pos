module pos {
    requires javafx.fxml;
    requires javafx.graphics;

    opens com.devstack.pos to javafx.fxml;

    exports com.devstack.pos.main;
}