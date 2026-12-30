package reservas;

import java.util.Scanner;

public class Consultar extends Cancelar {

    String reserva = "";
    Scanner entrada = new Scanner(System.in);

    public void Consulta() {

        System.out.println(" ¿Desea consultar el estado de su reserva?");
        reserva = entrada.nextLine();

        if (reserva.equalsIgnoreCase("SI")) {
            if (asientoReservado.matches("[A-E][1-6]")) {
                System.out.println("el estado de su reserva es " + asientoReservado);
                return;

            }

        }

    }
}
