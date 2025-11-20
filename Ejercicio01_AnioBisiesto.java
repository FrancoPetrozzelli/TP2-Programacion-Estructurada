import java.util.Scanner;

/**
 * Ejercicio 1: Verificación de Año Bisiesto
 * Un año es bisiesto si:
 * - Es divisible por 4 Y no es divisible por 100
 * - O es divisible por 400
 */
public class Ejercicio01_AnioBisiesto {
    
    public static void main(String[] args) {
        // Crear el objeto Scanner para leer datos del usuario
        Scanner scanner = new Scanner(System.in);
        
        // Solicitar el año al usuario
        System.out.print("Ingrese un año: ");
        int anio = scanner.nextInt();
        
        // Variable para almacenar si es bisiesto
        boolean esBisiesto = false;
        
        // Verificar si es bisiesto usando las reglas
        if (anio % 4 == 0) {  // Si es divisible por 4
            if (anio % 100 == 0) {  // Pero también por 100
                if (anio % 400 == 0) {  // Debe ser divisible por 400
                    esBisiesto = true;
                }
            } else {  // Si no es divisible por 100, es bisiesto
                esBisiesto = true;
            }
        }
        
        // Mostrar el resultado
        if (esBisiesto) {
            System.out.println("El año " + anio + " es bisiesto.");
        } else {
            System.out.println("El año " + anio + " no es bisiesto.");
        }
        
        // Cerrar el scanner
        scanner.close();
    }
}
