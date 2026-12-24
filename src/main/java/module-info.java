module org.example.kejarn4 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.xerial.sqlitejdbc;

    opens org.example.kejarn4 to javafx.fxml;
    opens org.example.kejarn4.controller to javafx.fxml;
    exports org.example.kejarn4;
}