import java.util.Scanner;

/**
 * Ejercicio 10: Actualización de stock a partir de venta y recepción de productos
 * Calcula el nuevo stock después de ventas y recepciones
 */
public class Ejercicio10_ActualizarStock {
    
    /**
     * Actualiza el stock después de una venta y recepción
     * @param stockActual El stock actual del producto
     * @param cantidadVendida La cantidad vendida
     * @param cantidadRecibida La cantidad recibida
     * @return El nuevo stock calculado
     */
    public static int actualizarStock(int stockActual, int cantidadVendida, int cantidadRecibida) {
        // Fórmula: NuevoStock = StockActual - CantidadVendida + CantidadRecibida
        int nuevoStock = stockActual - cantidadVendida + cantidadRecibida;
        return nuevoStock;
    }
    
    public static void main(String[] args) {
        // Crear scanner
        Scanner scanner = new Scanner(System.in);
        
        // Solicitar datos al usuario
        System.out.print("Ingrese el stock actual del producto: ");
        int stockActual = scanner.nextInt();
        
        System.out.print("Ingrese la cantidad vendida: ");
        int cantidadVendida = scanner.nextInt();
        
        System.out.print("Ingrese la cantidad recibida: ");
        int cantidadRecibida = scanner.nextInt();
        
        // Llamar al método para calcular el nuevo stock
        int nuevoStock = actualizarStock(stockActual, cantidadVendida, cantidadRecibida);
        
        // Mostrar el resultado
        System.out.println("El nuevo stock del producto es: " + nuevoStock);
        
        // Cerrar scanner
        scanner.close();
    }
}
