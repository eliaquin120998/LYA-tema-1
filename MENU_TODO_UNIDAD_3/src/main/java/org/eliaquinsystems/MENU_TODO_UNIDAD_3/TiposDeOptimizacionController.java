package org.eliaquinsystems.MENU_TODO_UNIDAD_3;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

public class TiposDeOptimizacionController {

    @FXML
    private TextArea codigoArea;

    @FXML
    private Label explicacionLabel;

    @FXML
    public void initialize() {
        codigoArea.setText("""
                // Código original
                int a = 2 + 3;
                int b = a * 1;
                int c = b + 0;
                int d = c * 2;
                for(int i = 0; i < 10; i++){
                    d = d + 0;
                }
                """);
        explicacionLabel.setText("Haz clic en un tipo de optimización para ver cómo cambia el código.");
    }

    @FXML
    private void aplicarMirilla() {
        codigoArea.setText("""
                // Optimización por Mirilla
                int a = 5;   // Se evaluó la constante 2 + 3
                int b = a;   // Se eliminó multiplicación por 1
                int c = b;   // Se eliminó suma por 0
                int d = c * 2;
                for(int i = 0; i < 10; i++){
                    d = d + 0;
                }
                """);
        explicacionLabel.setText("Mirilla: analiza pequeñas secuencias de instrucciones para eliminar operaciones redundantes o constantes.");
    }

    @FXML
    private void aplicarLocal() {
        codigoArea.setText("""
                // Optimización Local
                int a = 5;
                int b = a;
                int c = b;
                int d = c * 2;
                int temp = d;
                // Se elimina variable innecesaria dentro del bloque local
                """);
        explicacionLabel.setText("Local: optimiza dentro de bloques individuales, eliminando variables o instrucciones sin efecto dentro del mismo bloque.");
    }

    @FXML
    private void aplicarGlobal() {
        codigoArea.setText("""
                // Optimización Global
                int a = 5;
                int d = a * 2;   // 'b' y 'c' ya no son necesarios
                """);
        explicacionLabel.setText("Global: analiza todo el programa para eliminar redundancias y variables que no aportan valor en ningún bloque.");
    }

    @FXML
    private void aplicarCiclos() {
        codigoArea.setText("""
                // Optimización de Ciclos
                int a = 5;
                int d = a * 2;
                // Se elimina operación invariable dentro del ciclo
                for(int i = 0; i < 10; i++){
                    // Nada que recalcular dentro del ciclo
                }
                """);
        explicacionLabel.setText("De Ciclos: reduce operaciones dentro de bucles, moviendo cálculos invariables fuera del ciclo para mejorar el rendimiento.");
    }
}
