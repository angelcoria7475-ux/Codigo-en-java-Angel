import java.util.Scanner;

public class Ejercicio_9 {
    public static void main(String[] args){
        Scanner leer = new Scanner(System.in);
        
        System.out.printf("\n Ingrese la fecha de nacimiento en formato AAAA/MM/DD : ");
        String fecha = leer.nextLine();

        String[] auxiliar = fecha.split("/");
        System.out.printf("\n Año : %s \n Mes : %s \n Dia : %s",auxiliar[0],auxiliar[1],auxiliar[2]);
        leer.close();
    }
}
