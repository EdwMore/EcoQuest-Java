package com.devsenior;

public class Impacto {
    private int arbolesPlantados;
    private int metrosLimpiados;
    private int personasConcientizadas;

    public Impacto(int arbolesPlantados, int metrosLimpiados, int personasConcientizadas) {
        this.arbolesPlantados = arbolesPlantados;
        this.metrosLimpiados = metrosLimpiados;
        this.personasConcientizadas = personasConcientizadas;

    }

    public int getArbolesPlantados() {
        return arbolesPlantados;
    }

    public int getMetrosLimpiados() {
        return metrosLimpiados;
    }

    public int getPersonasConcientizadas() {
        return personasConcientizadas;
    }

    @Override
    public String toString() {
        return "Impacto [Arboles Plantados: " + arbolesPlantados + ", Metros Limpiados: " + metrosLimpiados
                + ", Personas Concientizadas: " + personasConcientizadas + "]";
    }

}
