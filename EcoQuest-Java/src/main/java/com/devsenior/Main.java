package com.devsenior;

import java.util.Scanner;

import com.devsenior.Excepciones.*;

public class Main {

    private static void pausar(Scanner sc) {
        System.out.println("Presione Enter para Continuar.");
        sc.nextLine();
    }

    public static void main(String[] args) {
        GestorEco gestorEco = new GestorEco();
        Scanner sc = new Scanner(System.in);

        int opcion = -1;

        do {
            System.out.println("\n========== ECOQUEST MENU ==========");
            System.out.println("1. Registrar Voluntario.");
            System.out.println("2. Registrar Misiones.");
            System.out.println("3. Registrar Puntos Eco.");
            System.out.println("4. Asignar Voluntarios a Misión.");
            System.out.println("5. Completar Misión.");
            System.out.println("6. Buscar Voluntarios.");
            System.out.println("7. Buscar Voluntarios Por Habilidad.");
            System.out.println("8. Buscar Voluntarios Por Misión.");
            System.out.println("9. Reportes.");
            System.out.println("10. Salir.");
            try {
                System.out.print("Seleccione una opción: ");
                opcion = Integer.parseInt(sc.nextLine());
                switch (opcion) {
                    case 1:
                        gestorEco.registrarVoluntario(sc);
                        pausar(sc);
                        break;
                    case 2:
                        gestorEco.registrarMisiones(sc);
                        pausar(sc);
                        break;
                    case 3:
                        gestorEco.registrarPuntosEco(sc);
                        pausar(sc);
                        break;
                    case 4:
                        gestorEco.asignarVoluntariosAMision(sc);
                        pausar(sc);
                        break;
                    case 5:
                        gestorEco.completarMision(sc);
                        pausar(sc);
                        break;
                    case 6:
                        gestorEco.busquedaVoluntarios();
                        pausar(sc);
                        break;
                    case 7:
                        gestorEco.buscarPorHabilidad(sc);
                        pausar(sc);
                        break;
                    case 8:
                        gestorEco.buscarPorMisiones(sc);
                        pausar(sc);
                        break;
                    case 9:
                        gestorEco.reportes();
                        pausar(sc);
                        break;
                    case 10:
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Opción Invalida. Intente de nuevo.");
                        pausar(sc);
                        break;
                }
            } catch (VoluntarioOMisionRepetidaExcepcion e) {
                System.out.println("Error: " + e.getMessage());
                pausar(sc);
            } catch (MisionInexistenteExcepcion e) {
                System.out.println("Error: " + e.getMessage());
                pausar(sc);
            } catch (MisionYaCompletadaExcepcion e) {
                System.out.println("Error: " + e.getMessage());
                pausar(sc);
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un numero.");
                pausar(sc);
                continue;
            }
        } while (opcion != 10);

        System.out.println("Gracias por usar EcoQuest.");

        sc.close();

    }
}