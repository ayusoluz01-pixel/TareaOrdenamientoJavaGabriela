import java.util.Scanner;

public class letras_dinamico {

    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        String[] arr = new String[7];
        String aux;

        for (int i = 0; i < arr.length; i++) {
            System.out.print("Ingresa una letra: ");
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

        System.out.println("\nLetras ordenadas alfabéticamente:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        lector.close();
    }
}
