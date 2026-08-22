import java.util.Scanner;

public class Ejercicio_7 {
    public static void main(String[] args){
        Scanner leer = new Scanner(System.in);
        System.out.printf(" \n Ingrese su correo electronico : ");
        String correoEle = leer.nextLine();

        String[] Aux =  correoEle.split("@");

        System.out.printf("%s@argentina.ar",Aux[0]);
        leer.close();
    }
    
}
