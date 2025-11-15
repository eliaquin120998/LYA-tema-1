package org.eliaquinsystems.MENU_TODO_UNIDAD_3;

import javafx.animation.FadeTransition;
import javafx.animation.TranslateTransition;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

import java.util.Stack;

public class CostoDeEjecucionController {

    @FXML
    private TextField txtNumero;
    @FXML
    private Button btnIterativo, btnRecursivo;
    @FXML
    private ProgressBar memoriaBar, pilaBar;
    @FXML
    private Label lblResultado, lblMetodo, lblMemoria, lblPila, lblContadorPila;
    @FXML
    private VBox pilaVisual;

    private final Stack<StackPane> pilaBloques = new Stack<>();

    // ---------------- FACTORIAL ----------------
    private long factorialIterativo(int n) {
        long resultado = 1;
        for (int i = 1; i <= n; i++) resultado *= i;
        return resultado;
    }

    private long factorialRecursivoAnimado(int n) {
        if (n <= 1) return 1;
        agregarBloquePila(n);
        try {
            Thread.sleep(400);
        } catch (InterruptedException ignored) {}
        long result = n * factorialRecursivoAnimado(n - 1);
        return result;
    }

    // ---------------- EVENTOS ----------------
    @FXML
    private void calcularIterativo() {
        limpiarPilaVisual();
        try {
            int n = Integer.parseInt(txtNumero.getText());
            long resultado = factorialIterativo(n);

            lblMetodo.setText("Método: Iterativo (Bajo costo de ejecución)");
            lblResultado.setText("Resultado: " + resultado);

            memoriaBar.setProgress(0.3);
            pilaBar.setProgress(0.2);
            lblMemoria.setText("Uso de memoria: Bajo");
            lblPila.setText("Uso de pila: Mínimo");
            lblContadorPila.setText("Elementos en pila: 0");

            // Efecto visual de limpieza
            animarDesvanecimientoPila();

        } catch (NumberFormatException e) {
            lblResultado.setText("Por favor, ingresa un número válido.");
        }
    }

    @FXML
    private void calcularRecursivo() {
        limpiarPilaVisual();
        new Thread(() -> {
            try {
                int n = Integer.parseInt(txtNumero.getText());
                Platform.runLater(() -> lblMetodo.setText("Método: Recursivo (Alto costo de ejecución)"));
                long resultado = factorialRecursivoAnimado(n);

                // Deja la pila visible unos segundos antes de desvanecerla
                Platform.runLater(() -> {
                    lblResultado.setText("Resultado: " + resultado);
                    memoriaBar.setProgress(0.8);
                    pilaBar.setProgress(0.9);
                    lblMemoria.setText("Uso de memoria: Alto");
                    lblPila.setText("Uso de pila: Elevado (llamadas recursivas)");
                    lblContadorPila.setText("Elementos en pila: " + pilaBloques.size());

                    // Esperar un poco antes de animar la desaparición
                    new Thread(() -> {
                        try {
                            Thread.sleep(1200);
                        } catch (InterruptedException ignored) {}
                        Platform.runLater(this::animarDesvanecimientoPila);
                    }).start();
                });

            } catch (NumberFormatException e) {
                Platform.runLater(() ->
                        lblResultado.setText("Por favor, ingresa un número válido."));
            } catch (StackOverflowError e) {
                Platform.runLater(() ->
                        lblResultado.setText("Error: Desbordamiento de pila."));
            }
        }).start();
    }

    // ---------------- PILA VISUAL ----------------
    private void agregarBloquePila(int valor) {
        Platform.runLater(() -> {
            Rectangle bloque = new Rectangle(100, 25, Color.web("#4CAF50"));
            bloque.setArcWidth(10);
            bloque.setArcHeight(10);

            Label texto = new Label("n = " + valor);
            texto.setTextFill(Color.WHITE);

            StackPane bloqueConTexto = new StackPane(bloque, texto);

            pilaVisual.getChildren().add(0, bloqueConTexto);
            pilaBloques.push(bloqueConTexto);

            TranslateTransition t = new TranslateTransition(Duration.millis(300), bloqueConTexto);
            t.setFromY(-30);
            t.setToY(0);
            t.play();

            lblContadorPila.setText("Elementos en pila: " + pilaBloques.size());
        });
    }

    private void animarDesvanecimientoPila() {
        if (pilaBloques.isEmpty()) return;

        for (StackPane bloque : pilaBloques) {
            FadeTransition fade = new FadeTransition(Duration.millis(700), bloque);
            fade.setFromValue(1.0);
            fade.setToValue(0.0);
            fade.play();
        }

        new Thread(() -> {
            try {
                Thread.sleep(800);
            } catch (InterruptedException ignored) {}
            Platform.runLater(this::limpiarPilaVisual);
        }).start();
    }

    private void limpiarPilaVisual() {
        pilaVisual.getChildren().clear();
        pilaBloques.clear();
        lblContadorPila.setText("Elementos en pila: 0");
    }
}

