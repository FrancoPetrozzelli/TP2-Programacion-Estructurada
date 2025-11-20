/**
 * Ejercicio 13: Impresión recursiva de arrays antes y después de modificar un elemento
 * Usa recursividad para mostrar los elementos del array
 */
public class Ejercicio13_RecursividadArray {
    
    /**
     * Método recursivo para imprimir un array
     * @param array El array a imprimir
     * @param indice El índice actual (empieza en 0)
     */
    public static void imprimirArrayRecursivo(double[] array, int indice) {
        // Caso base: si llegamos al final del array, terminar
        if (indice >= array.length) {
            return;
        }
        
        // Imprimir el elemento actual
        System.out.println("Precio: $" + array[indice]);
        
        // Llamada recursiva para el siguiente elemento
        imprimirArrayRecursivo(array, indice + 1);
    }
    
    public static void main(String[] args) {
        // a. Declarar e inicializar un array con precios de productos
        double[] precios = {199.99, 299.50, 149.75, 399.00, 89.99};
        
        // b. Usar función recursiva para mostrar los precios originales
        System.out.println("Precios originales:");
        imprimirArrayRecursivo(precios, 0);
        
        // c. Modificar el precio de un producto específico
        precios[2] = 129.99;  // Cambiar el tercer precio (índice 2)
        
        // d. Usar función recursiva para mostrar los valores modificados
        System.out.println("\nPrecios modificados:");
        imprimirArrayRecursivo(precios, 0);
    }
}
