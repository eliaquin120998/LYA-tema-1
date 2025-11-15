package org.eliaquinsystems.MENU_TODO_UNIDAD_3;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.shape.Line;

public class FlujoDeDatosController {

    @FXML
    private TextField inputField;
    @FXML
    private Button startButton;
    @FXML
    private Button nextStepButton;
    @FXML
    private Pane diagramPane;
    @FXML
    private Label dataLabel;

    private int[] numbers;
    private int index = 0;
    private int sum = 0;

    private final double startX = 50;
    private final double startY = 50;
    private final double nodeSpacingX = 150;

    @FXML
    public void initialize() {
        dataLabel.setText("Ingrese números separados por comas y presione 'Iniciar'");
        nextStepButton.setDisable(true);
    }

    @FXML
    private void handleStart() {
        try {
            String[] input = inputField.getText().split(",");
            numbers = new int[input.length];
            for (int i = 0; i < input.length; i++) {
                numbers[i] = Integer.parseInt(input[i].trim());
            }
            inputField.setDisable(true);
            startButton.setDisable(true);
            nextStepButton.setDisable(false);
            dataLabel.setText("Datos listos. Presiona 'Siguiente paso' para iniciar.");
        } catch (NumberFormatException e) {
            dataLabel.setText("Error: ingresa solo números separados por comas.");
        }
    }

    @FXML
    private void handleNextStep() {
        if (index < numbers.length) {
            int current = numbers[index];
            int sumBefore = sum;
            sum += current;
            int sumAfter = sum;

            VBox node = new VBox();
            node.setStyle("-fx-border-color: black; -fx-background-color: lightblue; -fx-padding: 10;");
            node.setSpacing(5);
            node.getChildren().add(new Label("Paso " + (index + 1)));
            node.getChildren().add(new Label("Índice: " + index));
            node.getChildren().add(new Label("Valor actual: " + current));
            node.getChildren().add(new Label("Suma antes: " + sumBefore));
            node.getChildren().add(new Label("Suma después: " + sumAfter));

            double x = startX + index * nodeSpacingX;
            node.setLayoutX(x);
            node.setLayoutY(startY);
            diagramPane.getChildren().add(node);

            if (index > 0) {
                Line line = new Line();
                line.setStartX(startX + (index - 1) * nodeSpacingX + 80);
                line.setStartY(startY + 50);
                line.setEndX(x);
                line.setEndY(startY + 50);
                diagramPane.getChildren().add(line);
            }

            index++;
        } else {
            VBox finalNode = new VBox();
            finalNode.setStyle("-fx-border-color: black; -fx-background-color: lightgreen; -fx-padding: 10;");
            finalNode.setSpacing(5);
            finalNode.getChildren().add(new Label("Proceso completado"));
            finalNode.getChildren().add(new Label("Suma total: " + sum));
            double x = startX + index * nodeSpacingX;
            finalNode.setLayoutX(x);
            finalNode.setLayoutY(startY);
            diagramPane.getChildren().add(finalNode);
            nextStepButton.setDisable(true);
        }
    }
}
