module org.example.demo6 {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires com.almasb.fxgl.all;

    opens org.example.demo6 to javafx.fxml;

    exports org.example.demo6.Equipe;
    opens org.example.demo6.Equipe to javafx.fxml;
    exports org.example.demo6.TelasController;
    opens org.example.demo6.TelasController to javafx.fxml;
    exports org.example.demo6.FXMLTelas;
    opens org.example.demo6.FXMLTelas to javafx.fxml;
}