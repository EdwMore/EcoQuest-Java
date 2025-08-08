package com.devsenior;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;

import com.devsenior.Excepciones.*;

public class GestorEco {
    private Map<String, Voluntario> voluntarios;
    private Map<String, PuntoEco> puntosEcologicos;
    private Map<String, Mision> misionesPorID;
    private Map<String, List<Mision>> misionesPorDificultad;
    private Map<String, Mision> misionesPorRegistro;
    private List<Mision> misionesActivas;
    private List<Mision> misionesCompletadas;
    private Map<String, Impacto> impactosPorMision;

    public GestorEco() {
        this.voluntarios = new HashMap<>();
        this.puntosEcologicos = new LinkedHashMap<>();
        this.misionesPorID = new HashMap<>();
        this.misionesPorDificultad = new TreeMap<>();
        this.misionesPorRegistro = new LinkedHashMap<>();
        this.misionesActivas = new ArrayList<>();
        this.misionesCompletadas = new ArrayList<>();
        this.impactosPorMision = new HashMap<>();
    }

    // Registros

    public void registrarVoluntario(Scanner sc) throws VoluntarioOMisionRepetidaExcepcion {
        System.out.println("\n========== REGISTRAR VOLUNTARIO ==========");
        System.out.print("ID: ");
        String id = sc.nextLine();
        if (voluntarios.containsKey(id)) {
            throw new VoluntarioOMisionRepetidaExcepcion("El voluntario con ID: " + id + " ya existe.");
        }
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Habilidades (separadas por comas): ");
        Set<String> habilidades = Arrays.stream(sc.nextLine().toUpperCase().split(","))
                .map(String::trim)
                .collect(Collectors.toSet());

        Voluntario voluntario = new Voluntario(nombre, id, habilidades);
        voluntarios.put(id, voluntario);

        System.out.println("Voluntario registrado con exito.");
    }

    public void registrarMisiones(Scanner sc) throws VoluntarioOMisionRepetidaExcepcion {
        System.out.println("\n========== REGISTRAR MISIÓN ==========");
        System.out.print("ID: ");
        String id = sc.nextLine();
        if (misionesPorID.containsKey(id)) {
            throw new VoluntarioOMisionRepetidaExcepcion("El ID:" + id + "ya existe.");
        }

        System.out.print("Descripcion: ");
        String descripcion = sc.nextLine();

        System.out.print("Ubicacion: ");
        String ubicacion = sc.nextLine();

        String dificultad = "";

        while (true) {
            System.out.print("Dificultad (Baja, Media, Alta): ");
            dificultad = sc.nextLine().trim().toUpperCase();

            if (dificultad.equals("BAJA") || dificultad.equals("MEDIA") || dificultad.equals("ALTA")) {
                break;
            } else {
                System.out.println("Opcion invalida.");
            }
        }

        LocalDate fecha = LocalDate.now();

        System.out.println("\nTipo Mision.");
        System.out.println("1. Plantación.");
        System.out.println("2. Limpieza.");
        System.out.println("3. Educacion.");
        System.out.print("Seleccione una opcion: ");
        int tipo = Integer.parseInt(sc.nextLine());

        Mision nuevaMision;

        switch (tipo) {
            case 1:
                System.out.print("Arboles a plantar: ");
                int arbolesPlantar = Integer.parseInt(sc.nextLine());
                nuevaMision = new MisionPlantacion(id, descripcion, ubicacion, fecha, dificultad,
                        new Impacto(arbolesPlantar, 0, 0));
                break;
            case 2:
                System.out.print("Metros a limpiar: ");
                int metrosLimpiar = Integer.parseInt(sc.nextLine());
                nuevaMision = new MisionLimpieza(id, descripcion, ubicacion, fecha, dificultad,
                        new Impacto(0, metrosLimpiar, 0));
                impactosPorMision.put(nuevaMision.getId(), new Impacto(0, metrosLimpiar, 0));
                break;
            case 3:
                System.out.print("Cantidad de personas: ");
                int cantidad = Integer.parseInt(sc.nextLine());
                nuevaMision = new MisionEducacion(id, descripcion, ubicacion, fecha, dificultad,
                        new Impacto(0, 0, cantidad));
                impactosPorMision.put(nuevaMision.getId(), new Impacto(0, 0, cantidad));
                break;
            default:
                System.out.println("Opcion invalida.");
                return;
        }

        misionesPorID.put(id, nuevaMision);
        misionesPorDificultad.computeIfAbsent(dificultad, m -> new ArrayList<>()).add(nuevaMision);
        misionesPorRegistro.put(id, nuevaMision);
        misionesActivas.add(nuevaMision);

        System.out.println("Mision registrada con exito.");

    }

    public void registrarPuntosEco(Scanner sc) {
        System.out.println("\n========== REGISTRAR PUNTOS ECO ==========");
        System.out.print("ID: ");
        String id = sc.nextLine();
        if (puntosEcologicos.containsKey(id)) {
            System.out.println("El ID ya esta registrado.");
            return;
        }

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.println("Coordenadas: ");
        System.out.print("Latitud: ");
        double lat = Double.parseDouble(sc.nextLine());

        System.out.print("Longitud: ");
        double lon = Double.parseDouble(sc.nextLine());

        System.out.print("Tipo de ecosistema: ");
        String tipoEcosistema = sc.nextLine();

        Coordenada coord = new Coordenada(lat, lon);
        PuntoEco nuevoPunto = new PuntoEco(id, nombre, coord, tipoEcosistema);

        puntosEcologicos.put(id, nuevoPunto);

        System.out.println("Punto Ecologico creado con exito.");

    }

    // Asignación

    public void asignarVoluntariosAMision(Scanner sc) throws MisionYaCompletadaExcepcion, MisionInexistenteExcepcion {
        System.out.println("\n========== ASIGNAR VOLUNTARIOS ==========");
        System.out.print("ID Voluntario: ");
        String idVoluntario = sc.nextLine();

        Voluntario voluntario = voluntarios.get(idVoluntario);
        if (voluntario == null) {
            System.out.println("Voluntario no encontrado.");
            return;
        }

        System.out.print("ID Mision: ");
        String idMision = sc.nextLine();

        Mision mision = misionesPorID.get(idMision);
        if (mision == null) {
            throw new MisionInexistenteExcepcion("La mision con ID: " + idMision + " no existe.");
        }

        if (mision.estaCompletada()) {
            throw new MisionYaCompletadaExcepcion("La mision con ID: " + mision.getId() + " ya esta completada.");
        }

        if (!mision.agregarVoluntario(idVoluntario)) {
            System.out.println("El voluntario ya esta asignado a esta mision.");
            return;
        }

        if (voluntario.getMisionActual() != null) {
            System.out.println("El voluntario esta en otra mision.");
            return;
        }

        voluntario.asignarMision(idMision);
        System.out.println("Voluntario asignado a la mision.");
    }

    // Completar Mision

    public void completarMision(Scanner sc) {
        System.out.println("\n========== COMPLETAR MISIÓN ==========");
        System.out.print("ID Mision: ");
        String idMision = sc.nextLine();

        Mision mision = misionesPorID.get(idMision);

        if (mision == null) {
            System.out.println("La mision no existe.");
            return;
        }

        List<Voluntario> voluntariosAsignados = voluntarios.values().stream()
                .filter(v -> idMision.equals(v.getMisionActual()))
                .collect(Collectors.toList());

        if (voluntariosAsignados.isEmpty()) {
            System.out.println("No hay voluntario asignados a esta mision.");
            return;
        }

        for (Voluntario v : voluntariosAsignados) {
            v.completarMision();

            if (mision instanceof Recompensa) {
                int puntos = ((Recompensa) mision).puntos();
                v.agregarPuntos(puntos);
                System.out.println(v.getNombre() + " Ganaste " + puntos + " puntos");
            } else {
                v.agregarPuntos(5);
                System.out.println(v.getNombre() + " Ganaste 5 puntos.");
            }
        }

        misionesActivas.remove(mision);
        misionesCompletadas.add(mision);

        Impacto impacto = mision.geImpacto();
        if (impacto == null) {
            System.out.println("Esta mision no tiene ningun impacto asociado.");
            return;
        }

        impactosPorMision.put(idMision, impacto);

        System.out.println("Mision " + idMision + " completada con exito.");

    }

    // Formatos de impresion

    public void imprimirTablaVoluntario(List<Voluntario> lista, String titulo) {
        System.out.println("\n========== " + titulo + " ==========\n");

        if (!lista.isEmpty()) {
            System.out.printf("%-10s | %-20s | %-20s | %-20s | %-10s | %-10s%n",
                    "ID", "Nombre", "Habilidades", "Misiones", "Total", "Puntos");
            System.out.println(
                    "---------------------------------------------------------------------------------------------------");

            for (Voluntario v : lista) {
                String habilidades = String.join(", ", v.getHabilidades());
                String misiones = v.getMisionesCompletadas().isEmpty() ? "Ninguna" : String.join(", ", v.getMisionesCompletadas());
                int totalMisiones = v.getMisionesCompletadas().size();

                System.out.printf("%-10s | %-20s | %-20s | %-20s | %-10s | %-10s%n",
                        v.getId(), v.getNombre(), habilidades, misiones, totalMisiones, v.getPuntos());
            }
        } else {
            System.out.println("Aun no hay voluntarios con misiones completadas.");
        }
    }

    public void imprimirTablaMisiones(Map<String, List<Mision>> misones, String titulo) {
        System.out.println("\n========== " + titulo + " ==========");

        for (String dificultad : misones.keySet()) {
            System.out.println("\nDIFICULTAD: " + dificultad);
            System.out.printf("%-8s | %-30s | %-12s%n", "ID", "DESCRIPCION", "FECHA");
            System.out.println("-----------------------------------------------------------------------");

            for (Mision m : misones.get(dificultad)) {
                System.out.printf("%-8s | %-30s | %-12s%n",
                        m.getId(),
                        m.getDescripcion(),
                        m.getFecha().toString());
            }
        }
    }

    // Busquedas

    public void busquedaVoluntarios() {
        List<Voluntario> totalVoluntarios = voluntarios.values().stream()
                .collect(Collectors.toList());
        
        if (!(totalVoluntarios.size() == 0)) {
            imprimirTablaVoluntario(totalVoluntarios, "VOLUNTARIOS");
        } else {
            System.out.println("No hay voluntarios.");
        }
        
    }

    public void buscarPorHabilidad(Scanner sc) {
        System.out.print("Habilidad a buscar: ");
        String habilidad = sc.nextLine();

        List<Voluntario> habilidadVoluntarios = voluntarios.values().stream()
                .filter(v -> v.getHabilidades().contains(habilidad))
                .collect(Collectors.toList());

        if (habilidadVoluntarios.size() == 0) {
            System.out.println("No hay coincidencias.");
            return;
        }

        imprimirTablaVoluntario(habilidadVoluntarios, "HABILIDAD");
    }

    public void buscarPorMisiones(Scanner sc) {
        System.out.print("ID mision: ");
        String mision = sc.nextLine();

        List<Voluntario> misionesVoluntario = voluntarios.values().stream()
                .filter(v -> v.getMisionesCompletadas().contains(mision))
                .collect(Collectors.toList());

        if (misionesVoluntario.size() == 0) {
            System.out.println("No hay coincidencias.");
        }

        imprimirTablaVoluntario(misionesVoluntario, "MISIONES");
    }

    // Reportes

    public void reportes() {

        // Voluntario con más misiones.

        System.out.println("");

        List<Voluntario> masMisiones = voluntarios.values().stream()
                .filter(v -> v.getMisionesCompletadas().size() > 0)
                .sorted(Comparator.comparingInt((Voluntario v) -> v.getMisionesCompletadas().size()).reversed())
                .collect(Collectors.toList());

        imprimirTablaVoluntario(masMisiones, "MÁS MISIONES");

        // Misiones Pendientes

        Map<String, List<Mision>> misionesActiva = misionesActivas.stream()
                .collect(Collectors.groupingBy(Mision::getNivelDificultad));

        if (!misionesActiva.isEmpty()) {
            imprimirTablaMisiones(misionesActiva, "PENDIENTES");
        } else {
            System.out.println("\nNo hay misiones pendientes.");
        }

        // Misiones Completadas

        Map<String, List<Mision>> misionesCompletada = misionesCompletadas.stream()
                .collect(Collectors.groupingBy(Mision::getNivelDificultad));

        if (!misionesCompletada.isEmpty()) {
            imprimirTablaMisiones(misionesCompletada, "COMPLETADAS");
        } else {
            System.out.println("\nNo hay misiones completadas.");
        }

        // Estadisticas

        if (!misionesCompletada.isEmpty()) {
            int totalArboles = 0;
            int totalLimpiado = 0;
            int totalConcientizado = 0;

            for (Impacto impacto : impactosPorMision.values()) {
                totalArboles += impacto.getArbolesPlantados();
                totalLimpiado += impacto.getMetrosLimpiados();
                totalConcientizado += impacto.getPersonasConcientizadas();
            }

            System.out.println("\n========= ESTADISTICAS DE IMPACTO =========\n");
            System.out.printf("%-25s | %-25s | %-25s%n", "ARBOLES PLANTADOS", "METROS LIMPIOS",
                    "PERSONAS CONCIENTIZADAS");
            System.out.println("-------------------------------------------------------------------------------");
            System.out.printf("%-25d | %-25d | %-25d%n", totalArboles, totalLimpiado, totalConcientizado);
        } else {
            System.out.println("\nNo hay estadisticas.");
        }

    }

}
