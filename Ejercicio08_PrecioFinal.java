import java.util.Scanner;

/**
 * Ejercicio 8: Cálculo del Precio Final con impuesto y descuento
 * Calcula el precio final aplicando impuesto y descuento
 */
public class Ejercicio08_PrecioFinal {
    
    /**
     * Método que calcula el precio final de un producto
     * @param precioBase El precio base del producto
     * @param impuesto El porcentaje de impuesto (ej: 10 para 10%)
     * @param descuento El porcentaje de descuento (ej: 5 para 5%)
     * @return El precio final calculado
     */
    public static double calcularPrecioFinal(double precioBase, double impuesto, double descuento) {
        // Convertir porcentajes a decimales
        double impuestoDecimal = impuesto / 100;
        double descuentoDecimal = descuento / 100;
        
        // Aplicar la fórmula
        double precioFinal = precioBase + (precioBase * impuestoDecimal) - (precioBase * descuentoDecimal);
        
        return precioFinal;
    }
    
    public static void main(String[] args) {
        // Crear scanner
        Scanner scanner = new Scanner(System.in);
        
        // Solicitar datos al usuario
        System.out.print("Ingrese el precio base del producto: ");
        double precio = scanner.nextDouble();
        
        System.out.print("Ingrese el impuesto en porcentaje (Ejemplo: 10 para 10%): ");
        double impuesto = scanner.nextDouble();
        
        System.out.print("Ingrese el descuento en porcentaje (Ejemplo: 5 para 5%): ");
        double descuento = scanner.nextDouble();
        
        // Llamar al método y obtener el resultado
        double precioFinal = calcularPrecioFinal(precio, impuesto, descuento);
        
        // Mostrar el resultado
        System.out.println("El precio final del producto es: " + precioFinal);
        
        // Cerrar scanner
        scanner.close();
    }
}
