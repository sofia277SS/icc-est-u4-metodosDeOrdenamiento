import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arreglo = {12, -7, 25, 0, -15, 33, 19, -22, 5, 48, -3};

        int opcion;

        do {
            System.out.println("\n==== PROGRAMA DE ORDENAMIENTO ====");
            System.out.println("1. Ejecutar ordenamientos");
            System.out.println("2. Salir");

            while (!sc.hasNextInt()) {
                System.out.println("Ingrese un numero valido:");
                sc.next();
            }

            opcion = sc.nextInt();

            switch (opcion) {
                case 1:

                    boolean ascInsercion = leerBoolean(sc, "¿Insercion ascendente? (true/false): ");
                    boolean ascShell = leerBoolean(sc, "¿Shell ascendente? (true/false): ");

                    // 👇 YA CAMBIADO
                    Insercion.sort(arreglo, ascInsercion);
                    Shell.sort(arreglo, ascShell);

                    break;

                case 2:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 2);

        sc.close();
    }

    private static boolean leerBoolean(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String input = sc.next();

            if (input.equalsIgnoreCase("true")) return true;
            if (input.equalsIgnoreCase("false")) return false;

            System.out.println("Ingrese 'true' o 'false'.");
        }
    }
}