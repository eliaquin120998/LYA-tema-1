package org.eliaquinsystems.MENU_TODO_UNIDAD_3;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;

public class CiclosController {

    @FXML
    private TextArea outputArea;

    // 🔹 Movimiento de código invariante
    @FXML
    private void ejecutarInvariante() {
        long inicio1 = System.nanoTime();
        double resultado1 = 0;
        for (int i = 0; i < 1_000_000; i++) {
            double area = 3.14 * 10 * 10;
            resultado1 += area * i;
        }
        long fin1 = System.nanoTime();

        long inicio2 = System.nanoTime();
        double area = 3.14 * 10 * 10;
        double resultado2 = 0;
        for (int i = 0; i < 1_000_000; i++) {
            resultado2 += area * i;
        }
        long fin2 = System.nanoTime();

        mostrarResultados("Movimiento de código invariante", fin1 - inicio1, fin2 - inicio2);
    }

    // 🔹 Eliminación de código muerto
    @FXML
    private void ejecutarCodigoMuerto() {
        long inicio1 = System.nanoTime();
        int suma1 = 0;
        for (int i = 0; i < 1_000_000; i++) {
            int temp = i * 2;
            suma1 += i;
        }
        long fin1 = System.nanoTime();

        long inicio2 = System.nanoTime();
        int suma2 = 0;
        for (int i = 0; i < 1_000_000; i++) {
            suma2 += i;
        }
        long fin2 = System.nanoTime();

        mostrarResultados("Eliminación de código muerto", fin1 - inicio1, fin2 - inicio2);
    }

    // 🔹 Desenrollado de bucles
    @FXML
    private void ejecutarDesenrollado() {
        int[] datos1 = new int[1_000_000];
        int[] datos2 = new int[1_000_000];

        long inicio1 = System.nanoTime();
        for (int i = 0; i < datos1.length; i++) {
            datos1[i] = datos1[i] * 2;
        }
        long fin1 = System.nanoTime();

        long inicio2 = System.nanoTime();
        for (int i = 0; i < datos2.length; i += 2) {
            datos2[i] = datos2[i] * 2;
            if (i + 1 < datos2.length)
                datos2[i + 1] = datos2[i + 1] * 2;
        }
        long fin2 = System.nanoTime();

        mostrarResultados("Desenrollado de bucles", fin1 - inicio1, fin2 - inicio2);
    }

    // 🔹 Fusión de bucles
    @FXML
    private void ejecutarFusion() {
        int[] a = new int[1_000_000];
        int[] b = new int[1_000_000];
        int[] c = new int[1_000_000];

        long inicio1 = System.nanoTime();
        for (int i = 0; i < a.length; i++) {
            a[i] = b[i] + 5;
        }
        for (int i = 0; i < c.length; i++) {
            c[i] = a[i] * 2;
        }
        long fin1 = System.nanoTime();

        long inicio2 = System.nanoTime();
        for (int i = 0; i < a.length; i++) {
            a[i] = b[i] + 5;
            c[i] = a[i] * 2;
        }
        long fin2 = System.nanoTime();

        mostrarResultados("Fusión de bucles", fin1 - inicio1, fin2 - inicio2);
    }

    private void mostrarResultados(String titulo, long tiempo1, long tiempo2) {
        outputArea.setText("🔹 " + titulo + "\n\n" +
                "⏱️ Versión sin optimizar: " + tiempo1 / 1_000_000.0 + " ms\n" +
                "⏱️ Versión optimizada:    " + tiempo2 / 1_000_000.0 + " ms\n" +
                "\n✅ Optimización aplicada correctamente.\n");
    }
}
