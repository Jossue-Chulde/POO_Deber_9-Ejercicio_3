public class PagoTransferencia implements MetodoPago, Verificable {
    // Atributos
    private String numeroCuenta;
    private String banco;
    private String titular;
    private String documentoIdentidad;

    // Constructor
    public PagoTransferencia(String numeroCuenta, String banco, String titular, String documentoIdentidad) {
        this.numeroCuenta = numeroCuenta;
        this.banco = banco;
        this.titular = titular;
        this.documentoIdentidad = documentoIdentidad;
    }

    // Getters and Setters
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }


    public String getBanco() {
        return banco;
    }

    public void setBanco(String banco) {
        this.banco = banco;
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
        return numeroCuenta != null && numeroCuenta.matches("\\d{10}");
    }

    @Override
    public boolean procesarPago(double monto, String referencia) {
        if (validar()) {
            System.out.println("🏦 Pago procesado: $" + monto + " - Ref: " + referencia);
            return true;
        }
        return false;
    }

    @Override
    public String generarComprobante() {
        return "TRANSFER-" + numeroCuenta + "-TXN-003";
    }

    @Override
    public boolean verificarIdentidad(String documento) {
        return documentoIdentidad.equals(documento);
    }

    @Override
    public boolean esSeguro() {
        return true;
    }

    public boolean permiteDevoluciones() {
        return false;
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
