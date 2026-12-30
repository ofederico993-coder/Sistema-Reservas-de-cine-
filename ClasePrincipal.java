
package reservas;

import java.util.Scanner;

public class ClasePrincipal {

    public static void main(String[] args) {

        String solucion = "";
        Scanner entrada = new Scanner(System.in);

        Consultar cine = new Consultar();

        // Mostrar los asientos disponibles
        cine.AsientosDisponibles();

        // Reservar un asiento
        cine.ReservarAsientos();

        // Menu de opciones
        do {

            System.out.println();
            System.out.println("¿Desea algo mas?");
            System.out.println("1. Cancelar reserva");
            System.out.println("2. Consultar reserva");
            System.out.println("3. Salir");

            solucion = entrada.nextLine().trim();

            if (solucion.equals("1")) {

                cine.cancelar();

            } else if (solucion.equals("2")) {

                cine.Consulta();

            } else if (solucion.equals("3")) {

                System.out.println("Gracias por su visita.");

            } else {

                System.out.println("Opcion invalida.");

            }

        } while (!solucion.equals("3"));

    }
}

