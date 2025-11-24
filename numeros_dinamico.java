import java.util.Scanner;
public class numeros_dinamico {

    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        int[] arr = new int[7];
        System.out.println();
        int aux=0;

        for (int i=0; i< arr.length; i++){
            System.out.println("Porfavor ingresar numeros desordenados :D : ");
            int nombre = lector.nextInt();
            arr[i] =nombre;

        }

        for (int i = 0; i < arr.length; i++)
        {
            System.out.println(i);
            for (int y=i+1; y< arr.length;y++)
            {
                if (arr[i]>arr[y]){
                    aux= arr[i];
                    arr[i]=arr[y];
                    arr[y]=aux;

                }
            }
        }
        System.out.println("\n");
        System.out.println("Números ordenados asendentemente: ");
        for (int i=0; i< arr.length; i++){
            System.out.print(arr[i]);
        }
    }
}
