package org.eliaquinsystems.MENU_TODO_UNIDAD_3;

import java.util.ArrayList;
import java.util.List;

public class LocalesRepository {

    // Función: f(x) = x³ - 6x² + 9x + 1
    private double funcion(double x) {
        return Math.pow(x, 3) - 6 * Math.pow(x, 2) + 9 * x + 1;
    }

    // Derivada: f'(x) = 3x² - 12x + 9
    private double derivada(double x) {
        return 3 * Math.pow(x, 2) - 12 * x + 9;
    }

    // Segunda derivada: f''(x) = 6x - 12
    private double segundaDerivada(double x) {
        return 6 * x - 12;
    }

    public PuntoLocal evaluarPunto(double x) {
        double fx = funcion(x);
        double df = derivada(x);
        double d2f = segundaDerivada(x);
        String tipo;

        if (Math.abs(df) < 0.1) {
            if (d2f > 0) tipo = "Mínimo local";
            else if (d2f < 0) tipo = "Máximo local";
            else tipo = "Punto de inflexión";
        } else if (df > 0) tipo = "Creciendo";
        else tipo = "Decreciendo";

        return new PuntoLocal(x, fx, tipo);
    }

    public List<PuntoLocal> obtenerPuntosCriticos() {
        List<PuntoLocal> lista = new ArrayList<>();
        lista.add(evaluarPunto(1)); // Máximo local
        lista.add(evaluarPunto(3)); // Mínimo local
        return lista;
    }
}

