import java.util.Scanner;

/**
 * Ejercicio 6: Contador de Positivos, Negativos y Ceros (for)
 * Cuenta cuántos números positivos, negativos y ceros ingresa el usuario
 */
public class Ejercicio06_ContadorNumeros {
    
    public static void main(String[] args) {
        // Crear scanner
        Scanner scanner = new Scanner(System.in);
        
        // Contadores
        int positivos = 0;
        int negativos = 0;
        int ceros = 0;
        
        // Bucle for para pedir exactamente 10 números
        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el número " + i + ": ");
            int numero = scanner.nextInt();
            
            // Clasificar el número
            if (numero > 0) {
                positivos++;  // Incrementar contador de positivos
            } else if (numero < 0) {
                negativos++;  // Incrementar contador de negativos
            } else {
                ceros++;  // Incrementar contador de ceros
            }
        }
        
        // Mostrar resultados
        System.out.println("\nResultados:");
        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
        System.out.println("Ceros: " + ceros);
        
        // Cerrar scanner
        scanner.close();
    }
}
