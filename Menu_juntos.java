import java.util.Scanner;

public class Menu_juntos {

    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        int opcion;

        System.out.println("Bienvenido a la app para ordenar números o letras.");
        System.out.println("1. Ordenar números ascendentemente");
        System.out.println("2. Ordenar palabras alfabéticamente");
        System.out.println("3. Salir");
        System.out.print("Seleccione una opción: ");
        opcion = lector.nextInt();
        lector.nextLine();

        switch (opcion) {
            case 1:
                ordenarNumeros(lector);
                break;
            case 2:
                ordenarLetras(lector);
                break;
            case 3:
                System.out.println("Saliendo...");
                break;
            default:
                System.out.println("Opción no válida.");
        }

        lector.close();
    }

    public static void ordenarNumeros(Scanner lector) {
        int[] arr = new int[7];
        int aux;

        for (int i = 0; i < arr.length; i++) {
            System.out.print("Ingresa un número: ");
            arr[i] = lector.nextInt();
        }

        for (int i = 0; i < arr.length; i++) {
            for (int y = i + 1; y < arr.length; y++) {
                if (arr[i] > arr[y]) {
                    aux = arr[i];
                    arr[i] = arr[y];
                    arr[y] = aux;
                }
            }
        }

        System.out.println("Números ordenados:");
        for (int n : arr) {
            System.out.print(n + " ");
        }
    }

    public static void ordenarLetras(Scanner lector) {
        String[] arr = new String[7];
        String aux;

        for (int i = 0; i < arr.length; i++) {
            System.out.print("Ingresa una palabra: ");
            arr[i] = lector.nextLine();
        }

        for (int i = 0; i < arr.length; i++) {
            for (int y = i + 1; y < arr.length; y++) {
                if (arr[i].compareToIgnoreCase(arr[y]) > 0) {
                    aux = arr[i];
                    arr[i] = arr[y];
                    arr[y] = aux;
                }
            }
        }

        System.out.println("Palabras ordenadas:");
        for (String palabra : arr) {
            System.out.print(palabra + " ");
        }
    }
}
