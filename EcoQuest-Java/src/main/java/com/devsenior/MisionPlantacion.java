package com.devsenior;

import java.time.LocalDate;

public class MisionPlantacion extends Mision implements Recompensa {

    public MisionPlantacion(String id, String descripcion, String ubicacion, LocalDate fecha, String nivelDificultad,
            Impacto impacto) {
        super(id, descripcion, ubicacion, fecha, nivelDificultad, impacto);
    }

    

    @Override
    public int puntos() {
        return 50;
    }

}
