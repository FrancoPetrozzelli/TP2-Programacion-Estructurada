import java.util.Scanner;

/**
 * Ejercicio 2: Determinar el Mayor de Tres Números
 * Pide tres números y determina cuál es el mayor
 */
public class Ejercicio02_MayorDeTres {
    
    public static void main(String[] args) {
        // Crear el scanner para leer entrada
        Scanner scanner = new Scanner(System.in);
        
        // Solicitar los tres números
        System.out.print("Ingrese el primer número: ");
        int num1 = scanner.nextInt();
        
        System.out.print("Ingrese el segundo número: ");
        int num2 = scanner.nextInt();
        
        System.out.print("Ingrese el tercer número: ");
        int num3 = scanner.nextInt();
        
        // Variable para guardar el mayor
        int mayor = num1;  // Asumir que el primero es el mayor
        
        // Comparar con el segundo número
        if (num2 > mayor) {
            mayor = num2;
        }
        
        // Comparar con el tercer número
        if (num3 > mayor) {
            mayor = num3;
        }
        
        // Mostrar el resultado
        System.out.println("El mayor es: " + mayor);
        
        // Cerrar el scanner
        scanner.close();
    }
}
