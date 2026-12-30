

package reservas;

import java.util.Scanner;

public class ReservarAsiento extends Asientos {

    String respuesta = "";
    protected String asientoReservado = "";
    Scanner entrada = new Scanner(System.in);

    public void ReservarAsientos() {

        System.out.println("¿Que asiento desea reservar?");
        respuesta = entrada.nextLine().trim().toUpperCase();

        // Comprobar que el asiento introducido sea valido
        if (!respuesta.matches("[A-E][1-6]")) {
            System.out.println("Asiento invalido.");
            return;
        }

        // Convertir la respuesta en indices
        int fila = respuesta.charAt(0) - 'A';
        int columna = respuesta.charAt(1) - '1';

        // Comprobar los asientos de la izquierda
        if (columna < 3) {

            if ("X".equals(izquierda_dos[fila][columna])) {
                System.out.println("Este asiento ya esta reservado.");
            } else {
                izquierda_dos[fila][columna] = "X";
                asientoReservado = respuesta;
                System.out.println("Asiento reservado correctamente.");
            }

        } else {

            // Ajustar el indice para la matriz derecha
            columna = columna - 3;

            if ("X".equals(derecha_uno[fila][columna])) {
                System.out.println("Este asiento ya esta reservado.");
            } else {
                derecha_uno[fila][columna] = "X";
                asientoReservado = respuesta;
                System.out.println("Asiento reservado correctamente.");
            }
        }
    }
}
