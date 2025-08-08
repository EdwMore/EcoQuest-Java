package com.devsenior;

import java.util.HashSet;
import java.util.Set;

public class Voluntario {
    private String nombre;
    private String id;
    private Set<String> habilidades;
    private Set<String> misionesCompletadas;
    private int puntos;
    private String misionActual;

    public Voluntario(String nombre, String id, Set<String> habilidades) {
        this.nombre = nombre;
        this.id = id;
        this.habilidades = habilidades;
        this.misionesCompletadas = new HashSet<>();
        this.puntos = 0;
        this.misionActual = null;
    }

    public String getNombre() {
        return nombre;
    }

    public String getId() {
        return id;
    }

    public Set<String> getHabilidades() {
        return habilidades;
    }

    public Set<String> getMisionesCompletadas() {
        return misionesCompletadas;
    }

    public void agregarPuntos(int puntos) {
        this.puntos += puntos;
    }

    public int getPuntos() {
        return puntos;
    }

    public String getMisionActual() {
        return misionActual;
    }

    public void asignarMision(String mision) {
        misionActual = mision;
    }

    public void completarMision() {
        if (misionActual != null) {
            misionesCompletadas.add(misionActual);
            misionActual = null;
        }
    }

    @Override
    public String toString() {
        return  nombre + ", ID: " + id + ", Habilidades: " + habilidades + ", Misiones Completadas: "
                + misionesCompletadas.size() + ", Puntos: " + puntos;
    }

}
