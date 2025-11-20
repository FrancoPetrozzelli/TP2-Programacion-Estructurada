/**
 * Ejercicio 12: Modificación de un array de precios y visualización de resultados
 * Muestra un array de precios, modifica uno y vuelve a mostrar
 */
public class Ejercicio12_ArrayPrecios {
    
    public static void main(String[] args) {
        // a. Declarar e inicializar un array con precios de productos
        double[] precios = {199.99, 299.50, 149.75, 399.00, 89.99};
        
        // b. Mostrar los valores originales
        System.out.println("Precios originales:");
        for (double precio : precios) {
            System.out.println("Precio: $" + precio);
        }
        
        // c. Modificar el precio de un producto específico (índice 2)
        precios[2] = 129.99;  // Cambiar el tercer precio
        
        // d. Mostrar los valores modificados
        System.out.println("\nPrecios modificados:");
        for (double precio : precios) {
            System.out.println("Precio: $" + precio);
        }
    }
}
