// ModuloMonedero - Gestion del dinero

public class ModuloMonedero {
    
    // Datos del monedero (privados)
    private static double dineroInsertado = 0.0;
    private static double dineroTotal = 100.0;
    private static final double[] MONEDAS_VALIDAS = {0.10, 0.20, 0.50, 1.00, 2.00};
    private static final double[] BILLETES_VALIDOS = {5.00, 10.00, 20.00};
    
    // Mostrar opciones de dinero
    public static void mostrarOpcionesDinero() {
        System.out.println("\n+========================================================+");
        System.out.println("|                  INSERTAR DINERO                       |");
        System.out.println("+========================================================+");
        System.out.println("|  Monedas: 0.10, 0.20, 0.50, 1.00, 2.00 EUR             |");
        System.out.println("|  Billetes: 5.00, 10.00, 20.00 EUR                      |");
        System.out.println("+--------------------------------------------------------+");
        System.out.printf("|  Saldo actual: %.2f EUR                                |%n", dineroInsertado);
        System.out.println("+========================================================+");
    }
    
    // Insertar dinero
    public static boolean insertarDinero(double cantidad) {
        if (!esMonedaValida(cantidad) && !esBilleteValido(cantidad)) {
            System.out.println("\n[X] Cantidad no valida. Por favor, inserte monedas o billetes aceptados.");
            return false;
        }
        dineroInsertado += cantidad;
        dineroTotal += cantidad;
        System.out.printf("%n[OK] Se ha insertado %.2f EUR. Saldo actual: %.2f EUR%n", cantidad, dineroInsertado);
        return true;
    }
    
    // Procesar pago
    public static boolean procesarPago(double precio) {
        if (dineroInsertado < precio) {
            System.out.printf("%n[X] Saldo insuficiente. Necesita %.2f EUR mas.%n", (precio - dineroInsertado));
            return false;
        }
        dineroInsertado -= precio;
        System.out.printf("%n[PAGO] Pago procesado: %.2f EUR. Saldo restante: %.2f EUR%n", precio, dineroInsertado);
        return true;
    }
    
    // Dar cambio
    public static double darCambio() {
        double cambio = dineroInsertado;
        
        if (cambio > 0) {
            if (cambio <= dineroTotal - cambio) {
                dineroTotal -= cambio;
                dineroInsertado = 0;
                System.out.printf("%n[CAMBIO] Devolviendo cambio: %.2f EUR%n", cambio);
                mostrarDesgloseCambio(cambio);
            } else {
                System.out.println("\n[!] La maquina no tiene suficiente cambio. Contacte al operador.");
                return 0;
            }
        } else {
            System.out.println("\n[INFO] No hay saldo para devolver.");
        }
        return cambio;
    }
    
    // Verificar dinero suficiente
    public static boolean verificarDineroSuficiente(double precio) {
        return dineroInsertado >= precio;
    }
    
    // Obtener saldo
    public static double obtenerSaldo() {
        return dineroInsertado;
    }
    
    // Mostrar saldo
    public static void mostrarSaldo() {
        System.out.printf("%n[$] Su saldo actual es: %.2f EUR%n", dineroInsertado);
    }
    
    // Validar moneda
    private static boolean esMonedaValida(double cantidad) {
        for (double moneda : MONEDAS_VALIDAS) {
            if (Math.abs(cantidad - moneda) < 0.001) return true;
        }
        return false;
    }
    
    // Validar billete
    private static boolean esBilleteValido(double cantidad) {
        for (double billete : BILLETES_VALIDOS) {
            if (Math.abs(cantidad - billete) < 0.001) return true;
        }
        return false;
    }
    
    // Mostrar desglose del cambio
    private static void mostrarDesgloseCambio(double cambio) {
        System.out.println("   Desglose del cambio:");
        double restante = cambio;
        
        for (int i = BILLETES_VALIDOS.length - 1; i >= 0; i--) {
            int cantidad = (int) (restante / BILLETES_VALIDOS[i]);
            if (cantidad > 0) {
                System.out.printf("   - %d billete(s) de %.2f EUR%n", cantidad, BILLETES_VALIDOS[i]);
                restante -= cantidad * BILLETES_VALIDOS[i];
                restante = Math.round(restante * 100.0) / 100.0;
            }
        }
        
        for (int i = MONEDAS_VALIDAS.length - 1; i >= 0; i--) {
            int cantidad = (int) (restante / MONEDAS_VALIDAS[i]);
            if (cantidad > 0) {
                System.out.printf("   - %d moneda(s) de %.2f EUR%n", cantidad, MONEDAS_VALIDAS[i]);
                restante -= cantidad * MONEDAS_VALIDAS[i];
                restante = Math.round(restante * 100.0) / 100.0;
            }
        }
    }
}
