import java.util.Scanner;

/**
 * Ejercicio 7: Validación de Nota entre 0 y 10 (do-while)
 * Solicita una nota hasta que sea válida (entre 0 y 10)
 */
public class Ejercicio07_ValidacionNota {
    
    public static void main(String[] args) {
        // Crear scanner
        Scanner scanner = new Scanner(System.in);
        
        // Variable para la nota
        int nota;
        
        // Bucle do-while: se ejecuta al menos una vez
        do {
            System.out.print("Ingrese una nota (0-10): ");
            nota = scanner.nextInt();
            
            // Validar si la nota está fuera del rango
            if (nota < 0 || nota > 10) {
                System.out.println("Error: Nota inválida. Ingrese una nota entre 0 y 10.");
            }
            
        } while (nota < 0 || nota > 10);  // Repetir si la nota no es válida
        
        // Si llegamos aquí, la nota es válida
        System.out.println("Nota guardada correctamente.");
        
        // Cerrar scanner
        scanner.close();
    }
}
