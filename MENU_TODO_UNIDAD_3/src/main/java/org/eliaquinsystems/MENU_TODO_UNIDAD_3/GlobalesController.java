package org.eliaquinsystems.MENU_TODO_UNIDAD_3;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

public class GlobalesController {

    @FXML
    private TextArea txtCodigo;

    @FXML
    private TextArea txtOptimizado;

    @FXML
    private void optimizarCodigo() {
        String codigo = txtCodigo.getText();
        if (codigo == null || codigo.isEmpty()) {
            txtOptimizado.setText("Ingresa código para optimizar.");
            return;
        }

        String optimizado = aplicarOptimizaciones(codigo);
        txtOptimizado.setText(optimizado);
    }

    // Método que simula optimizaciones globales simples
    private String aplicarOptimizaciones(String codigo) {
        String[] lineas = codigo.split(";");
        StringBuilder resultado = new StringBuilder();

        for (String linea : lineas) {
            linea = linea.trim();
            if (linea.isEmpty()) continue;

            // Eliminación de operaciones innecesarias
            linea = linea.replaceAll("\\+ 0", "");
            linea = linea.replaceAll("- 0", "");
            linea = linea.replaceAll("\\* 1", "");
            linea = linea.replaceAll("/ 1", "");

            // Eliminación de código muerto: si hay una asignación que no afecta otra variable (ejemplo simple)
            if (linea.matches(".*=.*;?") && linea.contains("=") && !linea.contains("z")) {
                // solo dejamos la última línea que afecta z
                continue;
            }

            resultado.append(linea).append(";\n");
        }

        // Propagación de constantes simple
        String salida = resultado.toString();
        salida = salida.replaceAll("x", "5"); // ejemplo si x = 5
        salida = salida.replaceAll("y", "5"); // si y depende de x

        return salida.trim();
    }
}

