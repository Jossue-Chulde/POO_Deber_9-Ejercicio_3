public class PagoTarjeta implements MetodoPago, Reembolsable, Verificable {
    // Atributos
    private String numeroTarjeta;
    private String cvv;
    private String fechaExpiracion;
    private String titular;
    private String documentoIdentidad;

    // Constructor
    public PagoTarjeta(String numeroTarjeta, String cvv, String fechaExpiracion, String titular, String documentoIdentidad) {
        this.numeroTarjeta = numeroTarjeta;
        this.cvv = cvv;
        this.fechaExpiracion = fechaExpiracion;
        this.titular = titular;
        this.documentoIdentidad = documentoIdentidad;
    }
    // Getters and Setters
    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }

    public void setNumeroTarjeta(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    // Metodos
    @Override
    public boolean validar() {
        if (cvv == null || cvv.length() != 3 || !cvv.matches("\\d{3}")) {
            return false;
        }
        return true;
    }

    @Override
    public boolean procesarPago(double monto, String referencia) {
        if (validar()) {
            System.out.println("💳 Pago procesado: $" + monto + " - Ref: " + referencia);
            return true;
        }
        return false;
    }

    @Override
    public String generarComprobante() {
        String ultimosCuatro = numeroTarjeta.length() >= 4 ?
                numeroTarjeta.substring(numeroTarjeta.length() - 4) : "0000";
        return "TARJETA-xxxx-" + ultimosCuatro + "-TXN-001";
    }

    @Override
    public boolean procesarDevolucion(double monto, String motivo) {
        System.out.println("✓ Devolución procesada: $" + monto);
        System.out.println("Motivo: " + motivo);
        System.out.println("Días permitidos: " + diasParaDevolucion() + " días");
        return true;
    }

    @Override
    public int diasParaDevolucion() {
        return 30;
    }

    @Override
    public boolean verificarIdentidad(String documento) {
        return documentoIdentidad.equals(documento);
    }

    @Override
    public boolean esSeguro() {
        return true;
    }

    public void mostrarValidaciones() {
        if (validar()) {
            System.out.println("✓ Validación exitosa");
        }

        if (verificarIdentidad(documentoIdentidad)) {
            System.out.println("✓ Identidad verificada: CI " + documentoIdentidad);
        }

        if (esSeguro()) {
            System.out.println("✓ Método de pago seguro");
        }
    }
}