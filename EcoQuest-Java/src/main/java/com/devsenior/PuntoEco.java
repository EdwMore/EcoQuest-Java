package com.devsenior;

public class PuntoEco {
    private String id;
    private String nombre;
    private Coordenada coordenadas;
    private String tipoEcosistema;

    public PuntoEco(String id, String nombre, Coordenada coordenadas, String tipoEcosistema) {
        this.id = id;
        this.nombre = nombre;
        this.coordenadas = coordenadas;
        this.tipoEcosistema = tipoEcosistema;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Coordenada getCoordenadas() {
        return coordenadas;
    }

    public String getTipoEcosistema() {
        return tipoEcosistema;
    }

    @Override
    public String toString() {
        return "PuntoEco [id=" + id + ", nombre=" + nombre + ", coordenadas=" + coordenadas + ", tipoEcosistema="
                + tipoEcosistema + "]";
    }
}
