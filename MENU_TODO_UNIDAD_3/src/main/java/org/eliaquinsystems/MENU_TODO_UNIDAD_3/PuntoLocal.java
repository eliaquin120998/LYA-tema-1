package org.eliaquinsystems.MENU_TODO_UNIDAD_3;

public class PuntoLocal {
    private double x;
    private double fx;
    private String tipo;

    public PuntoLocal(double x, double fx, String tipo) {
        this.x = x;
        this.fx = fx;
        this.tipo = tipo;
    }

    public double getX() {
        return x;
    }

    public double getFx() {
        return fx;
    }

    public String getTipo() {
        return tipo;
    }

    @Override
    public String toString() {
        return String.format("x = %.2f, f(x) = %.2f, tipo = %s", x, fx, tipo);
    }
}

