
package reservas;

public class Cancelar extends ReservarAsiento {

    protected String decision = "";

    public void cancelar() {

        System.out.println("¿Desea cancelar la reservacion?");
        decision = entrada.nextLine().trim();

        if (decision.equalsIgnoreCase("SI")) {

            // Comprobar que exista una reserva propia
            if (!asientoReservado.matches("[A-E][1-6]")) {
                System.out.println("No tiene ninguna reserva.");
                return;
            }

            // Obtener los indices del asiento
            int fila = asientoReservado.charAt(0) - 'A';
            int columna = asientoReservado.charAt(1) - '1';

            // Liberar el asiento
            if (columna < 3) {
                izquierda_dos[fila][columna] = " ";
            } else {
                columna = columna - 3;
                derecha_uno[fila][columna] = " ";
            }

            // Eliminar el registro de la reserva
            asientoReservado = "";

            System.out.println("Su reservacion se cancelo.");

        } else {
            System.out.println("Su reservacion se mantiene.");
        }
    }
}
