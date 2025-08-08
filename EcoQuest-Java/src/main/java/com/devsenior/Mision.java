package com.devsenior;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class Mision {
    private String id;
    private String descripcion;
    private String ubicacion;
    private LocalDate fecha;
    private String nivelDificultad;
    private boolean completada;
    private Set<String> voluntariosAsignados;
    private Impacto impacto;

    public Mision(String id, String descripcion, String ubicacion, LocalDate fecha, String nivelDificultad, Impacto impacto) {
        this.id = id;
        this.descripcion = descripcion;
        this.ubicacion = ubicacion;
        this.fecha = fecha;
        this.nivelDificultad = nivelDificultad;
        this.completada = false;
        this.voluntariosAsignados = new HashSet<>();
        this.impacto = impacto;
    }

    public String getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public Impacto geImpacto() {
        return impacto;
    }

    public String getNivelDificultad() {
        return nivelDificultad;
    }

    public boolean estaCompletada() {
        return completada;
    }

    public boolean agregarVoluntario(String idVoluntario) {
        return voluntariosAsignados.add(idVoluntario);
    }

    @Override
    public String toString() {
        return "Mision [id=" + id + ", descripcion=" + descripcion + ", ubicacion=" + ubicacion + ", fecha=" + fecha
                + ", nivelDificultad=" + nivelDificultad + ", completada=" + completada + ", voluntariosAsignados="
                + voluntariosAsignados + "]";
    }

}
