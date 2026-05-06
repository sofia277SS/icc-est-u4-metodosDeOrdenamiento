public class Shell {

    public static int[] sort(int[] original, boolean asc) {
        int[] arr = original.clone();

        int comparaciones = 0;
        int cambios = 0;
        int iteraciones = 0;

        System.out.println("\n--- METODO SHELL ---");
        imprimirArreglo("Arreglo original", arr);

        int n = arr.length;

        for (int gap = n / 2; gap > 0; gap = gap / 2) {

            for (int i = gap; i < n; i++) {
                int temp = arr[i];
                int j = i;

                iteraciones++;
                System.out.println("\nGap: " + gap + " | Iteracion: " + iteraciones);

                while (j >= gap) {
                    comparaciones++;

                    if (asc) {
                        if (arr[j - gap] > temp) {
                            arr[j] = arr[j - gap];
                            cambios++;
                            j = j - gap;
                        } else {
                            break;
                        }
                    } else {
                        if (arr[j - gap] < temp) {
                            arr[j] = arr[j - gap];
                            cambios++;
                            j = j - gap;
                        } else {
                            break;
                        }
                    }

                    imprimirArreglo("Estado", arr);
                }

                arr[j] = temp;
                imprimirArreglo("Insertando", arr);
            }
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