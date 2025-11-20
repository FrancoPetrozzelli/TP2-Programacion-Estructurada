import java.util.Scanner;

/**
 * Ejercicio 11: Cálculo de descuento especial usando variable global
 * Usa una variable global para calcular un descuento fijo del 10%
 */
public class Ejercicio11_DescuentoEspecial {
    
    // Variable global (static) - descuento fijo del 10%
    public static final double DESCUENTO_ESPECIAL = 0.10;
    
    /**
     * Calcula el descuento especial usando la variable global
     * @param precio El precio del producto
     */
    public static void calcularDescuentoEspecial(double precio) {
        // Variable local para el descuento aplicado
        double descuentoAplicado = precio * DESCUENTO_ESPECIAL;
        
        // Calcular el precio final
        double precioFinal = precio - descuentoAplicado;
        
        // Mostrar resultados
        System.out.println("El descuento especial aplicado es: " + descuentoAplicado);
        System.out.println("El precio final con descuento es: " + precioFinal);
    }
    
    public static void main(String[] args) {
        // Crear scanner
        Scanner scanner = new Scanner(System.in);
        
        // Solicitar el precio
        System.out.print("Ingrese el precio del producto: ");
        double precio = scanner.nextDouble();
        
        // Llamar al método
        calcularDescuentoEspecial(precio);
        
        // Cerrar scanner
        scanner.close();
    }
}
