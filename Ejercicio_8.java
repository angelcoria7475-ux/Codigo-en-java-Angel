import java.util.Scanner;

public class Ejercicio_8 {
    public static void main(String[] args){
        Scanner leer = new Scanner(System.in);

        System.out.printf("\n Ingrese el precio del producto en pesos con decimales : ");
        String numero = leer.nextLine();

        String[] auxiliar = numero.split(",");

        System.out.printf("\n Dolar : %s \n Centavos : %s ",auxiliar[0],auxiliar[1]);
        leer.close();
    }
}
