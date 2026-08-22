import java.util.Scanner;

public class Ejercicio_6 {
    public static void main(String [] args){
        Scanner leer = new Scanner(System.in);

        System.out.printf("\n Ingrese una frase : ");
        String frase = leer.nextLine();
        char vocal;

        System.out.printf(" \n Ingrese una vocal : ");
        do{
            vocal = leer.next().charAt(0);
            vocal = Character.toLowerCase(vocal);
            if (vocal !='a' && vocal != 'e' && vocal !='i' && vocal != 'o' && vocal!='u') {
                System.out.printf("\n la vocal ingresada no es valida, volver a ingresar \n ");
            }
        }while(vocal !='a' && vocal != 'e' && vocal !='i' && vocal != 'o' && vocal!='u');

        frase = frase.replace(vocal,Character.toUpperCase(vocal));

        System.out.printf("\n %s ",frase);
        leer.close();

        }
    }
