package com.devsenior;

public class Excepciones {

    public static class VoluntarioOMisionRepetidaExcepcion extends Exception {
        public VoluntarioOMisionRepetidaExcepcion(String mensaje) {
            super(mensaje);
        }
    }

    public static class MisionYaCompletadaExcepcion extends Exception {
        public MisionYaCompletadaExcepcion(String mensaje){
            super(mensaje);
        }
    }

    public static class MisionInexistenteExcepcion extends Exception {
        public MisionInexistenteExcepcion(String mensaje) {
            super(mensaje);
        }
    }

}
