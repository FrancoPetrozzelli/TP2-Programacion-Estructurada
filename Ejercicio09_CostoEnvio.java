import java.util.Scanner;

/**
 * Ejercicio 9: Composición de funciones para calcular costo de envío y total de compra
 * Calcula el costo de envío según la zona y el peso, y el total de la compra
 */
public class Ejercicio09_CostoEnvio {
    
    /**
     * Calcula el costo de envío según el peso y la zona
     * @param peso El peso del paquete en kg
     * @param zona La zona de envío (Nacional o Internacional)
     * @return El costo de envío calculado
     */
    public static double calcularCostoEnvio(double peso, String zona) {
        double costoPorKg;
        
        // Determinar el costo por kg según la zona
        if (zona.equalsIgnoreCase("Nacional")) {
            costoPorKg = 5.0;  // $5 por kg
        } else if (zona.equalsIgnoreCase("Internacional")) {
            costoPorKg = 10.0;  // $10 por kg
        } else {
            System.out.println("Zona inválida");
            return 0;
        }
        
        // Calcular el costo total de envío
        return peso * costoPorKg;
    }
    
    /**
     * Calcula el total de la compra incluyendo el envío
     * @param precioProducto El precio del producto
     * @param costoEnvio El costo de envío
     * @return El total a pagar
     */
    public static double calcularTotalCompra(double precioProducto, double costoEnvio) {
        return precioProducto + costoEnvio;
    }
    
    public static void main(String[] args) {
        // Crear scanner
        Scanner scanner = new Scanner(System.in);
        
        // Solicitar datos
        System.out.print("Ingrese el precio del producto: ");
        double precio = scanner.nextDouble();
        
        System.out.print("Ingrese el peso del paquete en kg: ");
        double peso = scanner.nextDouble();
        
        scanner.nextLine(); // Limpiar el buffer
        
        System.out.print("Ingrese la zona de envío (Nacional/Internacional): ");
        String zona = scanner.nextLine();
        
        // Calcular el costo de envío
        double costoEnvio = calcularCostoEnvio(peso, zona);
        
        // Calcular el total usando composición de funciones
        double total = calcularTotalCompra(precio, costoEnvio);
        
        // Mostrar resultados
        System.out.println("El costo de envío es: " + costoEnvio);
        System.out.println("El total a pagar es: " + total);
        
        // Cerrar scanner
        scanner.close();
    }
}
