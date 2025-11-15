package org.eliaquinsystems.MENU_TODO_UNIDAD_3;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class MirillaController {

    @FXML
    private TextArea txtCodigoOriginal;

    @FXML
    private TextArea txtCodigoOptimizado;

    @FXML
    private TableView<Optimizacion> tablaOptimizaciones;

    @FXML
    private TableColumn<Optimizacion, String> colOriginal;

    @FXML
    private TableColumn<Optimizacion, String> colOptimizada;

    @FXML
    private TableColumn<Optimizacion, String> colComentario;

    private final ObservableList<Optimizacion> listaOptimizaciones = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colOriginal.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getInstruccionOriginal()));
        colOptimizada.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getOptimizacionRealizada()));
        colComentario.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getComentario()));
        tablaOptimizaciones.setItems(listaOptimizaciones);
    }

    @FXML
    public void optimizarCodigo() {
        String codigo = txtCodigoOriginal.getText().trim();
        if (codigo.isEmpty()) {
            mostrarAlerta("Por favor ingrese código para optimizar.");
            return;
        }

        listaOptimizaciones.clear(); // Limpia la tabla
        String resultado = aplicarOptimizacion(codigo);
        txtCodigoOptimizado.setText(resultado);
    }

    private String aplicarOptimizacion(String codigo) {
        String[] lineas = codigo.split("\n");
        StringBuilder optimizado = new StringBuilder();

        for (int i = 0; i < lineas.length; i++) {
            String linea = lineas[i].trim();
            String comentario = "";
            String nuevaLinea = linea;

            // 1️⃣ Eliminación de instrucciones redundantes
            if (linea.matches("MOV R(\\d+), R\\1") || linea.matches("ADD R\\d+, 0") || linea.matches("MUL R\\d+, 1")) {
                listaOptimizaciones.add(new Optimizacion(linea, "-", "Eliminación de instrucción redundante"));
                continue;
            }

            // 2️⃣ Sustitución por equivalentes más eficientes
            if (linea.contains("MUL") && linea.contains(", 2")) {
                nuevaLinea = linea.replace("MUL", "ADD");
                comentario = "Sustitución: MUL por ADD (más eficiente)";
            }

            // 3️⃣ Eliminación de saltos innecesarios
            if (linea.matches("JMP L(\\d+)") && i + 1 < lineas.length && lineas[i + 1].startsWith("L" + linea.charAt(linea.length() - 1))) {
                listaOptimizaciones.add(new Optimizacion(linea, "-", "Eliminación de salto innecesario"));
                continue;
            }

            // 4️⃣ Fusión de operaciones repetidas
            if (i > 0 && linea.equals(lineas[i - 1])) {
                listaOptimizaciones.add(new Optimizacion(linea, "-", "Fusión de operación repetida"));
                continue;
            }

            // 5️⃣ Reemplazo de patrones algebraicos
            if (linea.contains("x * 0") || linea.contains("0 * x")) {
                nuevaLinea = "MOV R1, 0";
                comentario = "Reemplazo algebraico: expresión por 0";
            } else if (linea.contains("x * 1")) {
                nuevaLinea = "MOV R1, x";
                comentario = "Reemplazo algebraico: eliminación de *1";
            }

            // Registrar en tabla
            if (comentario.isEmpty()) {
                comentario = "Sin cambio";
            }

            listaOptimizaciones.add(new Optimizacion(linea, nuevaLinea, comentario));
            optimizado.append(nuevaLinea).append("\n");
        }

        return optimizado.toString();
    }

    private void mostrarAlerta(String mensaje) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Información");
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
