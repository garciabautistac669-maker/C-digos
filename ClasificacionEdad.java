/**
 * @since 25/11/2025
 * @author CARLOS GERARDO GARCIA BAUTISTA
 */
import java.util.Scanner;
public class ClasificacionEdad {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        int edad;
        
        System.out.print("Ingresa tu edad: ");
        edad = entrada.nextInt();
        
        if (edad >= 0 && edad <= 12) {
            System.out.println("Niño");
        } else if (edad >= 13 && edad <= 17) {
            System.out.println("Adolescente");
        } else if (edad >= 18) {
            System.out.println("Adulto");
        }
    }
}