import java.util.Scanner;

public class Ejercicio_5 {
  public static void main(String[] args){
    Scanner leer = new Scanner(System.in);

    System.out.printf("\n Ingrese una frase : ");
    String frase = leer.nextLine();

    String auxiliar = "";
    int i = 0;
    for(i=0;i<frase.length();i++){
        auxiliar+= frase.charAt(frase.length()-1-i);
    }

    System.out.printf("\n %s ",auxiliar);
    leer.close();
  }   
}
