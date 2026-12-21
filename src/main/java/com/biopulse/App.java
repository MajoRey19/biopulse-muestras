
package com.biopulse;

import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        MuestraDAO dao = new MuestraDAO();

        dao.crearTabla();

        int opcion;

        do {
            System.out.println("\n===== BIOPULSE IA =====");
            System.out.println("GESTIÓN DE MUESTRAS MICROBIOLÓGICAS");
            System.out.println("1. Registrar muestra");
            System.out.println("2. Consultar muestras");
            System.out.println("3. Actualizar estado");
            System.out.println("4. Eliminar muestra");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Código: ");
                    String codigo = entrada.nextLine();

                    System.out.print("Tipo de muestra: ");
                    String tipo = entrada.nextLine();

                    System.out.print("Fecha de recepción (AAAA-MM-DD): ");
                    String fecha = entrada.nextLine();

                    System.out.print("Estado: ");
                    String estado = entrada.nextLine();

                    System.out.print("Observaciones: ");
                    String observaciones = entrada.nextLine();

                    Muestra muestra = new Muestra(
                        codigo, tipo, fecha, estado, observaciones
                    );

                    dao.insertar(muestra);
                    break;

                case 2:
                    List<Muestra> muestras = dao.consultarTodas();

                    for (Muestra m : muestras) {
                        System.out.println(
                            "ID: " + m.getId()
                            + " | Código: " + m.getCodigo()
                            + " | Tipo: " + m.getTipoMuestra()
                            + " | Fecha: " + m.getFechaRecepcion()
                            + " | Estado: " + m.getEstado()
                            + " | Observaciones: " + m.getObservaciones()
                        );
                    }

                    if (muestras.isEmpty()) {
                        System.out.println("No hay muestras registradas.");
                    }
                    break;

                case 3:
                    System.out.print("Código de la muestra: ");
                    String codigoActualizar = entrada.nextLine();

                    System.out.print("Nuevo estado: ");
                    String nuevoEstado = entrada.nextLine();

                    dao.actualizarEstado(codigoActualizar, nuevoEstado);
                    break;

                case 4:
                    System.out.print("Código de la muestra a eliminar: ");
                    String codigoEliminar = entrada.nextLine();

                    dao.eliminar(codigoEliminar);
                    break;

                case 5:
                    System.out.println("Cerrando BioPulse IA...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 5);

        entrada.close();
    }
}
