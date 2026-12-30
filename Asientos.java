package reservas;

public class Asientos {

    String derecha_uno[][] = new String[5][3];
    String izquierda_dos[][] = new String[5][3];

    public void AsientosDisponibles() {

        // Llenado de la primera matriz
        for (int i = 0; i < derecha_uno.length; i++) {
            for (int j = 0; j < derecha_uno[i].length; j++) {

                int aleatorio = (int) (Math.random() * 5);

                if (aleatorio < 3) {
                    derecha_uno[i][j] = "X";
                } else {
                    derecha_uno[i][j] = " ";
                }
            }
        }

        // Llenado de la segunda matriz
        for (int i = 0; i < izquierda_dos.length; i++) {
            for (int j = 0; j < izquierda_dos[i].length; j++) {

                int aleatorio = (int) (Math.random() * 5);

                if (aleatorio < 3) {
                    izquierda_dos[i][j] = "X";
                } else {
                    izquierda_dos[i][j] = " ";
                }
            }
        }

        // Identificación de las filas
        String filas[] = {"A", "B", "C", "D", "E"};

        // Mostrar los asientos
        System.out.println("Estos son los asientos disponibles");
        System.out.println();
        System.out.println("     PANTALLA DEL CINE");
        System.out.println();
        System.out.println("    1  2  3     4  5  6");

        for (int i = 0; i < 5; i++) {

            System.out.print(filas[i] + "  ");

            // Asientos de la izquierda
            for (int j = 0; j < 3; j++) {
                System.out.print("[" + izquierda_dos[i][j] + "]");
            }

            // Pasillo central
            System.out.print("   ");

            // Asientos de la derecha
            for (int j = 0; j < 3; j++) {
                System.out.print("[" + derecha_uno[i][j] + "]");
            }

            System.out.println();
        }

        System.out.println();
        System.out.println("[X] Asiento ocupado");
        System.out.println("[ ] Asiento disponible");
    }
}
