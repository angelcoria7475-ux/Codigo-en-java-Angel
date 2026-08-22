import java.util.Scanner;

public class Ejercicio_1 {
    public static void main(String[] args){
        Scanner leer = new Scanner(System.in);

        System.out.printf("\n Ingrese un nombre : ");
        String nombre = leer.nextLine();

        System.out.printf("\n Ingrese un numero entero : ");
        int numero = leer.nextInt();

        int i;
        for(i=0;i<numero;i++){
            System.out.println(" "+nombre);
        }
        leer.close();
    }
}
