package org.eliaquinsystems.MENU_TODO_UNIDAD_3;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class PrincipalController {
    @FXML
    Stage stage = new Stage();

    @FXML
    protected void onAreaRectangulo() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(PrincipalController.class.getResource("/org/eliaquinsystems/MENU_TODO_UNIDAD_3/AreaRectangulo-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("ÁREA RECTÁNGULO");
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    protected void onCiclos() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(PrincipalController.class.getResource("/org/eliaquinsystems/MENU_TODO_UNIDAD_3/Ciclos-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("CICLOS");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    protected void onCostoEjecucion() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(PrincipalController.class.getResource("/org/eliaquinsystems/MENU_TODO_UNIDAD_3/CostoEjecucion-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("COSTOS");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    protected void onFlujoDeDatos() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(PrincipalController.class.getResource("/org/eliaquinsystems/MENU_TODO_UNIDAD_3/FlujoDeDatos-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("FLUJO DE DATOS");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    protected void onGlobales() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(PrincipalController.class.getResource("/org/eliaquinsystems/MENU_TODO_UNIDAD_3/globales-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("GLOBALES");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    protected void onLocales() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(PrincipalController.class.getResource("/org/eliaquinsystems/MENU_TODO_UNIDAD_3/hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("LOCALES");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    protected void onMirilla() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(PrincipalController.class.getResource("/org/eliaquinsystems/MENU_TODO_UNIDAD_3/mirilla-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("MIRILLA");
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    protected void onTiposOptimizacion() throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(PrincipalController.class.getResource("/org/eliaquinsystems/MENU_TODO_UNIDAD_3/optimizacion-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 600, 400);
        stage.setTitle("TIPOS DE OPTIMIZACIÓN");
        stage.setScene(scene);
        stage.show();
    }
}
