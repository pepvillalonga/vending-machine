// MaquinaExpendedora - Programa Principal

import java.util.Scanner;

public class MaquinaExpendedora {
    
    private static Scanner scanner = new Scanner(System.in);
    private static boolean ejecutando = true;
    
    // Main
    public static void main(String[] args) {
        mostrarBienvenida();
        while (ejecutando) {
            mostrarMenuPrincipal();
            int opcion = leerOpcion();
            procesarOpcion(opcion);
        }
        mostrarDespedida();
        scanner.close();
    }
    
    // Bienvenida
    private static void mostrarBienvenida() {
        System.out.println();
        System.out.println("+=================================================================+");
        System.out.println("|                                                                 |");
        System.out.println("|   ███╗   ███╗ █████╗  ██████╗ ██╗   ██╗██╗███╗   ██╗ █████╗     |");
        System.out.println("|   ████╗ ████║██╔══██╗██╔═══██╗██║   ██║██║████╗  ██║██╔══██╗    |");
        System.out.println("|   ██╔████╔██║███████║██║   ██║██║   ██║██║██╔██╗ ██║███████║    |");
        System.out.println("|   ██║╚██╔╝██║██╔══██║██║▄▄ ██║██║   ██║██║██║╚██╗██║██╔══██║    |");
        System.out.println("|   ██║ ╚═╝ ██║██║  ██║╚██████╔╝╚██████╔╝██║██║ ╚████║██║  ██║    |");
        System.out.println("|   ╚═╝     ╚═╝╚═╝  ╚═╝ ╚══▀▀═╝  ╚═════╝ ╚═╝╚═╝  ╚═══╝╚═╝  ╚═╝    |");
        System.out.println("|                                                                 |");
        System.out.println("|                 EXPENDEDORA MODULAR v1.0                        |");
        System.out.println("|                                                                 |");
        System.out.println("+=================================================================+");
    }
    
    // Menu principal
    private static void mostrarMenuPrincipal() {
        System.out.println();
        System.out.println("+========================================================+");
        System.out.println("|                   MENU PRINCIPAL                       |");
        System.out.println("+========================================================+");
        System.out.println("|  1. [P] Ver productos disponibles                      |");
        System.out.println("|  2. [$] Insertar dinero                                |");
        System.out.println("|  3. [C] Comprar producto                               |");
        System.out.println("|  4. [D] Solicitar cambio                               |");
        System.out.println("|  5. [X] Salir                                          |");
        System.out.println("+========================================================+");
        System.out.printf("|  Saldo actual: %.2f EUR                                |%n", ModuloMonedero.obtenerSaldo());
        System.out.println("+========================================================+");
        System.out.print("\n>> Seleccione una opcion: ");
    }
    
    // Leer opcion
    private static int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    // Leer cantidad
    private static double leerCantidad() {
        try {
            return Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
        } catch (NumberFormatException e) {
            return -1;
        }
    }
    
    // Procesar opcion
    private static void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1: verProductos(); break;
            case 2: insertarDinero(); break;
            case 3: comprarProducto(); break;
            case 4: solicitarCambio(); break;
            case 5: salir(); break;
            default: System.out.println("\n[X] Opcion no valida. Por favor, seleccione una opcion del 1 al 5.");
        }
    }
    
    // Ver productos
    private static void verProductos() {
        ModuloInventario.mostrarProductos();
    }
    
    // Insertar dinero
    private static void insertarDinero() {
        ModuloMonedero.mostrarOpcionesDinero();
        System.out.print("\n>> Ingrese la cantidad a insertar (0 para cancelar): ");
        double cantidad = leerCantidad();
        
        if (cantidad == 0) {
            System.out.println("\n<< Operacion cancelada.");
            return;
        }
        if (cantidad < 0) {
            System.out.println("\n[X] Cantidad no valida.");
            return;
        }
        ModuloMonedero.insertarDinero(cantidad);
    }
    
    // Comprar producto
    private static void comprarProducto() {
        ModuloInventario.mostrarProductos();
        System.out.print("\n>> Seleccione el numero del producto (0 para cancelar): ");
        int seleccion = leerOpcion();
        
        if (seleccion == 0) {
            System.out.println("\n<< Compra cancelada.");
            return;
        }
        
        int indice = seleccion - 1;
        
        if (indice < 0 || indice >= ModuloInventario.obtenerCantidadProductos()) {
            System.out.println("\n[X] Producto no valido.");
            return;
        }
        
        if (!ModuloInventario.verificarStock(indice)) {
            System.out.println("\n[X] Lo sentimos, este producto esta agotado.");
            return;
        }
        
        String nombreProducto = ModuloInventario.obtenerNombre(indice);
        double precioProducto = ModuloInventario.consultarPrecio(indice);
        
        System.out.printf("%n> Ha seleccionado: %s - %.2f EUR%n", nombreProducto, precioProducto);
        
        if (!ModuloMonedero.verificarDineroSuficiente(precioProducto)) {
            double saldoActual = ModuloMonedero.obtenerSaldo();
            System.out.printf("[X] Saldo insuficiente. Tiene %.2f EUR y necesita %.2f EUR%n", saldoActual, precioProducto);
            System.out.println("    Por favor, inserte mas dinero.");
            return;
        }
        
        System.out.print("\n>> Confirmar compra? (s/n): ");
        String confirmacion = scanner.nextLine().trim().toLowerCase();
        
        if (!confirmacion.equals("s") && !confirmacion.equals("si")) {
            System.out.println("\n<< Compra cancelada.");
            return;
        }
        
        if (ModuloMonedero.procesarPago(precioProducto)) {
            if (ModuloInventario.dispensarProducto(indice)) {
                System.out.println("*** Gracias por su compra! ***");
                ModuloMonedero.mostrarSaldo();
            }
        }
    }
    
    // Solicitar cambio
    private static void solicitarCambio() {
        double saldo = ModuloMonedero.obtenerSaldo();
        
        if (saldo == 0) {
            System.out.println("\n[INFO] No tiene saldo para devolver.");
            return;
        }
        
        System.out.printf("%n[$] Su saldo actual es: %.2f EUR%n", saldo);
        System.out.print(">> Desea recuperar su dinero? (s/n): ");
        String confirmacion = scanner.nextLine().trim().toLowerCase();
        
        if (confirmacion.equals("s") || confirmacion.equals("si")) {
            ModuloMonedero.darCambio();
        } else {
            System.out.println("\n<< Operacion cancelada. Su saldo se mantiene.");
        }
    }
    
    // Salir
    private static void salir() {
        double saldo = ModuloMonedero.obtenerSaldo();
        
        if (saldo > 0) {
            System.out.printf("%n[!] Tiene un saldo de %.2f EUR pendiente.%n", saldo);
            System.out.print(">> Desea recuperar su dinero antes de salir? (s/n): ");
            String confirmacion = scanner.nextLine().trim().toLowerCase();
            
            if (confirmacion.equals("s") || confirmacion.equals("si")) {
                ModuloMonedero.darCambio();
            }
        }
        ejecutando = false;
    }
    
    // Despedida
    private static void mostrarDespedida() {
        System.out.println();
        System.out.println("+========================================================+");
        System.out.println("|                                                        |");
        System.out.println("|     Gracias por usar la Maquina Expendedora!           |");
        System.out.println("|                                                        |");
        System.out.println("|         Programacion Modular - Java Demo               |");
        System.out.println("|                                                        |");
        System.out.println("+========================================================+");
    }
}
