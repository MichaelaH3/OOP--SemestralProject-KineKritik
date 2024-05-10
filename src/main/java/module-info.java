module com.example.kinekritik {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.example.kinekritik to javafx.fxml;
    exports com.example.kinekritik;

    exports MVC_set;
    exports VOTING;
    exports OTHER;
    exports CHARACTERS;
    exports CATEGORY;
}
