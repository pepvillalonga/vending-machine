// ModuloInventario - Gestion de productos

public class ModuloInventario {
    
    // Datos de productos (privados)
    private static String[] nombresProductos = {
        "Coca-Cola", "Pepsi", "Agua Mineral", "Zumo de Naranja",
        "Galletas", "Patatas Fritas", "Chocolate", "Sandwich"
    };
    
    private static int[] stockProductos = { 10, 8, 15, 6, 12, 9, 7, 5 };
    
    private static double[] preciosProductos = { 1.50, 1.50, 1.00, 2.00, 1.25, 1.75, 1.80, 3.00 };
    
    // Mostrar productos
    public static void mostrarProductos() {
        System.out.println("\n+========================================================+");
        System.out.println("|              PRODUCTOS DISPONIBLES                     |");
        System.out.println("+========================================================+");
        System.out.println("|  #  |  Producto          |  Precio   |  Stock          |");
        System.out.println("+--------------------------------------------------------+");
        
        for (int i = 0; i < nombresProductos.length; i++) {
            String estadoStock = stockProductos[i] > 0 ? "[" + stockProductos[i] + " uds]" : "AGOTADO";
            System.out.printf("|  %d  |  %-17s |  %.2f EUR |  %-15s|%n", 
                              i + 1, nombresProductos[i], preciosProductos[i], estadoStock);
        }
        
        System.out.println("+========================================================+");
    }
    
    // Verificar stock
    public static boolean verificarStock(int indice) {
        if (!esIndiceValido(indice)) return false;
        return stockProductos[indice] > 0;
    }
    
    // Dispensar producto
    public static boolean dispensarProducto(int indice) {
        if (!esIndiceValido(indice) || !verificarStock(indice)) return false;
        stockProductos[indice]--;
        System.out.println("\n*** " + nombresProductos[indice] + " dispensado correctamente! ***");
        return true;
    }
    
    // Consultar precio
    public static double consultarPrecio(int indice) {
        if (!esIndiceValido(indice)) return -1;
        return preciosProductos[indice];
    }
    
    // Obtener nombre
    public static String obtenerNombre(int indice) {
        if (!esIndiceValido(indice)) return null;
        return nombresProductos[indice];
    }
    
    // Cantidad de productos
    public static int obtenerCantidadProductos() {
        return nombresProductos.length;
    }
    
    // Validar indice
    private static boolean esIndiceValido(int indice) {
        return indice >= 0 && indice < nombresProductos.length;
    }
}
