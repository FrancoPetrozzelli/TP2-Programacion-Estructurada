import java.util.Scanner;

/**
 * Ejercicio 5: Suma de Números Pares (while)
 * Suma solo los números pares hasta que el usuario ingrese 0
 */
public class Ejercicio05_SumaPares {
    
    public static void main(String[] args) {
        // Crear scanner
        Scanner scanner = new Scanner(System.in);
        
        // Variable para la suma de pares
        int sumaPares = 0;
        
        // Variable para el número ingresado
        int numero;
        
        // Bucle while que continúa hasta que se ingrese 0
        do {
            System.out.print("Ingrese un número (0 para terminar): ");
            numero = scanner.nextInt();
            
            // Si el número es par y no es 0, sumarlo
            if (numero != 0 && numero % 2 == 0) {
                sumaPares += numero;  // Equivalente a: sumaPares = sumaPares + numero
            }
            
        } while (numero != 0);  // Repetir mientras no sea 0
        
        // Mostrar el resultado
        System.out.println("La suma de los números pares es: " + sumaPares);
        
        // Cerrar scanner
        scanner.close();
    }
}
