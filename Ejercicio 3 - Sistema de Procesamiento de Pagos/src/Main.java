// Ejercicio 3: Sistema de Procesamiento de Pagos
public class Main {
    public static void main(String[] args) {
        System.out.println("=== PROCESAMIENTO DE PAGOS ===\n");
        System.out.println("--- Pago con Tarjeta de Crédito ---");
        PagoTarjeta tarjeta = new PagoTarjeta("1234567890123456", "123", "12/25", "Andres Solorzano", "1234567890");
        tarjeta.mostrarValidaciones();
        // Compra de $250 con tarjeta de crédito
        tarjeta.procesarPago(250.0, "TXN-001");
        System.out.println("Comprobante: " + tarjeta.generarComprobante());

        System.out.println("\n--- Pago con PayPal ---");
        PagoPayPal paypal = new PagoPayPal("usuario@email.com", "token123");
        paypal.mostrarValidaciones();
        // Compra de $180 con PayPal
        paypal.procesarPago(180.0, "TXN-002");
        System.out.println("Comprobante: " + paypal.generarComprobante());

        System.out.println("\n--- Pago con Transferencia ---");
        PagoTransferencia transferencia = new PagoTransferencia("1234567890", "Banco Nacional", "Fernanda Andrade", "0987654321");
        transferencia.mostrarValidaciones();
        // Compra de $500 con transferencia
        transferencia.procesarPago(500.0, "TXN-003");
        System.out.println("Comprobante: " + transferencia.generarComprobante());

        System.out.println("\n=== PROCESAMIENTO DE DEVOLUCIONES ===\n");
        // Intentar devolución en tarjeta ($50)
        System.out.println("--- Devolución Tarjeta ---");
        tarjeta.procesarDevolucion(50.0, "Producto defectuoso");

        // Intentar devolución en transferencia (debe fallar)
        System.out.println("\n--- Devolución Transferencia ---");
        if (!transferencia.permiteDevoluciones()) {
            System.out.println("✗ Este método de pago no permite devoluciones");
        }

        // Mostrar comprobantes generados
        System.out.println("\nTOTAL PROCESADO: $930.0");
        System.out.println("TOTAL DEVUELTO: $50.0");
        System.out.println("NETO: $880.0");
    }
}