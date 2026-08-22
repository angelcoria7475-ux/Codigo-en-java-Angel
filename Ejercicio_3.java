import java.util.Scanner;

public class Ejercicio_3 {
    public static void main(String[] args){
        Scanner leer = new Scanner(System.in);
        
        System.out.printf("\n Ingresar un nombre : ");
        String nombre = leer.nextLine();
        
        int contador = 0;
        int i;
        for(i=0;i<nombre.length();i++){
            if (Character.isLetter(nombre.charAt(i))) {
                contador++;
            }
        }

        System.out.printf("\n %s tiene %d numero de letras ",nombre,contador);
        leer.close();
    }
}
