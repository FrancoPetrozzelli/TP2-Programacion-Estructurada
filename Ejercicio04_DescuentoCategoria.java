import java.util.Scanner;

/**
 * Ejercicio 4: Calculadora de Descuento según categoría
 * Aplica descuentos según la categoría del producto (A, B o C)
 */
public class Ejercicio04_DescuentoCategoria {
    
    public static void main(String[] args) {
        // Crear scanner
        Scanner scanner = new Scanner(System.in);
        
        // Solicitar precio del producto
        System.out.print("Ingrese el precio del producto: ");
        double precio = scanner.nextDouble();
        
        // Solicitar categoría
        System.out.print("Ingrese la categoría del producto (A, B o C): ");
        char categoria = scanner.next().toUpperCase().charAt(0);
        
        // Variable para el descuento
        double porcentajeDescuento = 0;
        
        // Determinar el descuento según la categoría
        if (categoria == 'A') {
            porcentajeDescuento = 0.10;  // 10%
        } else if (categoria == 'B') {
            porcentajeDescuento = 0.15;  // 15%
        } else if (categoria == 'C') {
            porcentajeDescuento = 0.20;  // 20%
        } else {
            System.out.println("Categoría inválida");
            scanner.close();
            return;
        }
        
        // Calcular el descuento y precio final
        double descuento = precio * porcentajeDescuento;
        double precioFinal = precio - descuento;
        
        // Mostrar resultados
        System.out.println("Descuento aplicado: " + (int)(porcentajeDescuento * 100) + "%");
        System.out.println("Precio final: " + precioFinal);
        
        // Cerrar scanner
        scanner.close();
    }
}
