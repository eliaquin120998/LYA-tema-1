module org.eliaquinsystems.menu_unidad {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens org.eliaquinsystems.MENU_TODO_UNIDAD_3 to javafx.fxml;
    exports org.eliaquinsystems.MENU_TODO_UNIDAD_3;
}