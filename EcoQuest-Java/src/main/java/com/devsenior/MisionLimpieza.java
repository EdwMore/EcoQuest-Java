package com.devsenior;

import java.time.LocalDate;

public class MisionLimpieza extends Mision implements Recompensa {

    public MisionLimpieza(String id, String descripcion, String ubicacion, LocalDate fecha, String nivelDificultad, Impacto impacto) {
        super(id, descripcion, ubicacion, fecha, nivelDificultad, impacto);
    }

    @Override
    public int puntos() {
        return 20;
    }

}
