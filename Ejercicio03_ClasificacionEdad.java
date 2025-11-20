import java.util.Scanner;

/**
 * Ejercicio 3: Clasificación de Edad
 * Clasifica la edad en: Niño, Adolescente, Adulto o Adulto mayor
 */
public class Ejercicio03_ClasificacionEdad {
    
    public static void main(String[] args) {
        // Crear scanner para leer la edad
        Scanner scanner = new Scanner(System.in);
        
        // Solicitar la edad
        System.out.print("Ingrese su edad: ");
        int edad = scanner.nextInt();
        
        // Variable para la clasificación
        String clasificacion;
        
        // Clasificar según rangos de edad
        if (edad < 12) {
            clasificacion = "Niño";
        } else if (edad >= 12 && edad <= 17) {
            clasificacion = "Adolescente";
        } else if (edad >= 18 && edad <= 59) {
            clasificacion = "Adulto";
        } else {  // 60 o más
            clasificacion = "Adulto mayor";
        }
        
        // Mostrar el resultado
        System.out.println("Eres un " + clasificacion + ".");
        
        // Cerrar scanner
        scanner.close();
    }
}
