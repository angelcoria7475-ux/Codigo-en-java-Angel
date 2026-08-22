import java.util.Scanner;

public class Ejercicio_11 {
    public static void main(String[] args){
        Scanner leer = new Scanner(System.in);
        
        System.out.printf("\n Ingrese el nombre del producto : ");
        String nombre = leer.nextLine();

        System.out.printf("\n Ingrese el precio del producto : ");
        double precio = leer.nextInt();

        System.out.printf("\n ingrese el numero de unidades : ");
        int unidades = leer.nextInt();

        double total = precio * (double) unidades;

        System.out.printf("\n nombre : %-10s || precioUnitario : %09.2f || numeroUnidades : %03d || total : %.2f ",nombre,precio,unidades,total);
        leer.close();

    }
}
