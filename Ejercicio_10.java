import java.util.Scanner;

public class Ejercicio_10 {
    public static void main(String[] args){
        Scanner leer = new Scanner(System.in);

        System.out.printf("\n Ingrese los productos del carrito de compras separados por una coma (,) : ");
        String productosCompras = leer.nextLine();

        String[] auxiliar = productosCompras.split(",");

        int i;
        for(i=0;i<auxiliar.length;i++){
            System.out.printf("\n %s",auxiliar[i]);
        }
        leer.close();
  }
}