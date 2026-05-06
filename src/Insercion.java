public class Insercion {

    public static int[] sort(int[] original, boolean asc) {
        int[] arr = original.clone();

        int comparaciones = 0;
        int cambios = 0;
        int iteraciones = 0;

        System.out.println("\n--- METODO INSERCION ---");
        imprimirArreglo("Arreglo original", arr);

        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            iteraciones++;
            System.out.println("\nIteracion " + iteraciones);

            while (j >= 0) {
                comparaciones++;

                if (asc) {
                    if (arr[j] > key) {
                        arr[j + 1] = arr[j];
                        cambios++;
                        j--;
                    } else {
                        break;
                    }
                } else {
                    if (arr[j] < key) {
                        arr[j + 1] = arr[j];
                        cambios++;
                        j--;
                    } else {
                        break;
                    }
                }

                imprimirArreglo("Estado", arr);
            }

            arr[j + 1] = key;
            imprimirArreglo("Insertando", arr);
        }

        imprimirArreglo("\nArreglo ordenado", arr);
        System.out.println("COMPARACIONES = " + comparaciones);
        System.out.println("CAMBIOS = " + cambios);
        System.out.println("ITERACIONES = " + iteraciones);

        return new int[]{comparaciones, cambios, iteraciones};
    }

    private static void imprimirArreglo(String mensaje, int[] arr) {
        System.out.print(mensaje + ": ");
        for (int n : arr) {
            System.out.print(n + " ");
        }
        System.out.println();
    }
}