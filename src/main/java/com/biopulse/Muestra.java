
package com.biopulse;

public class Muestra {

    private int id;
    private String codigo;
    private String tipoMuestra;
    private String fechaRecepcion;
    private String estado;
    private String observaciones;

    public Muestra(int id, String codigo, String tipoMuestra,
                   String fechaRecepcion, String estado,
                   String observaciones) {
        this.id = id;
        this.codigo = codigo;
        this.tipoMuestra = tipoMuestra;
        this.fechaRecepcion = fechaRecepcion;
        this.estado = estado;
        this.observaciones = observaciones;
    }

    public Muestra(String codigo, String tipoMuestra,
                   String fechaRecepcion, String estado,
                   String observaciones) {
        this(0, codigo, tipoMuestra, fechaRecepcion, estado, observaciones);
    }

    public int getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTipoMuestra() {
        return tipoMuestra;
    }

    public String getFechaRecepcion() {
        return fechaRecepcion;
    }

    public String getEstado() {
        return estado;
    }

    public String getObservaciones() {
        return observaciones;
    }
}
