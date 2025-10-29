//Autor Emmanuel Alvarez
import java.util.Scanner;
public class Cadenas{
    public static void main(String[] args){
        Scanner almacenar = new Scanner(System.in);
        System.out.println("Escribe tu nombre: ");
        String nombre = almacenar.nextLine();
        
        System.out.println("Escribe tus apellidos: ");
        String apellidos = almacenar.nextLine();
        System.out.println("Prueba exitosa");

        System.out.println("Tu nombre completo es: " + nombre + " " + apellidos);
    }
}

//Hekooaedad