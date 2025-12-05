public class PagoPayPal implements MetodoPago, Reembolsable {
    // Atributos
    private String email;
    private String token;

    // Constructor
    public PagoPayPal(String email, String token) {
        this.email = email;
        this.token = token;
    }

    // Getters and Setters
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    // Metodos
    @Override
    public boolean validar() {
        return email != null && email.contains("@");
    }

    @Override
    public boolean procesarPago(double monto, String referencia) {
        if (validar()) {
            System.out.println("💰 Pago procesado: $" + monto + " - Ref: " + referencia);
            return true;
        }
        return false;
    }

    @Override
    public String generarComprobante() {
        return "PAYPAL-" + email + "-TXN-002";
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
        return 180;
    }

    public void mostrarValidaciones() {
        if (validar()) {
            System.out.println("✓ Validación exitosa");
        }
    }
}