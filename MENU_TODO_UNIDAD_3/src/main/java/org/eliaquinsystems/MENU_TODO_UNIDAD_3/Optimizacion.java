package org.eliaquinsystems.MENU_TODO_UNIDAD_3;

public class Optimizacion {
    private String instruccionOriginal;
    private String optimizacionRealizada;
    private String comentario;

    public Optimizacion(String instruccionOriginal, String optimizacionRealizada, String comentario) {
        this.instruccionOriginal = instruccionOriginal;
        this.optimizacionRealizada = optimizacionRealizada;
        this.comentario = comentario;
    }

    public String getInstruccionOriginal() {
        return instruccionOriginal;
    }

    public String getOptimizacionRealizada() {
        return optimizacionRealizada;
    }

    public String getComentario() {
        return comentario;
    }
}

