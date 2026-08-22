import java.util.Scanner;

public class Ejercicio_4 {
    public static void main(String[] args){
        Scanner leer = new Scanner(System.in);

        System.out.printf("\n Ingrese el numero de telefono con formato prefijo-numero-extension : ");
        String numero = leer.nextLine();

        String[] numero1 = numero.split("-");

        int i;

        for(i=0;i < numero1.length;i++){

            if(i==1){
                System.out.printf(" Tu numero es %s ",numero1[1]);
            }
            
        }
        leer.close();
    }
}
