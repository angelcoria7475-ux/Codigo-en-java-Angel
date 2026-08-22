import java.util.Scanner;

public class Ejercicio_2 {
    public static void main(String[] args){
        Scanner leer = new Scanner(System.in);

        System.out.printf("\n Ingrese su nombre completo separando cada palabra por espacio : ");
        String nombre = leer.nextLine();

        System.out.printf("\n %s ",nombre.toUpperCase());
        System.out.printf("\n %s \n",nombre.toLowerCase());
        
        String[] palabras = nombre.split(" ");

        for(int i=0;i<palabras.length;i++){
            palabras[i] = palabras[i].substring(0,1).toUpperCase()
            + palabras[i].substring(1);
            System.out.printf(" %s ",palabras[i]);
        }
        leer.close();
    }
}
