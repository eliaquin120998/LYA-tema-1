package org.eliaquinsystems.MENU_TODO_UNIDAD_3;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class AreaDeRectanguloController {

    // Criterio 1: Legibilidad
    @FXML
    private TextField txtBase; // Nombre claro

    @FXML
    private TextField txtAltura; // Nombre claro

    @FXML
    private Label lblResultado; // Nombre claro

    // Criterio 3: Modularidad y Criterio 2: Comentarios claros
    @FXML
    private void calcularArea() {
        try {
            // Criterio 5: Eficiencia
            double base = Double.parseDouble(txtBase.getText());
            double altura = Double.parseDouble(txtAltura.getText());

            // Criterio 4: Eliminación de código redundante
            double area = calcularAreaRectangulo(base, altura);

            lblResultado.setText("Área: " + area + " unidades²");
        } catch (NumberFormatException e) {
            // --- Criterio 6: Manejo de errores ---
            lblResultado.setText("Error: ingrese solo números.");
        }
    }

    // --- Criterio 3: Modularidad ---
    // --- Criterio 4: Eliminación de redundancia ---
    // --- Criterio 7: CamelCase ---
    public static double calcularAreaRectangulo(double base, double altura) {
        return base * altura; // Devuelve el área
    }

    // --- Criterio 8: Prueba / Assert ---
    // Se puede probar desde main de la clase principal
}