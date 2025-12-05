public interface Reembolsable {
    boolean procesarDevolucion(double monto, String motivo);
    int diasParaDevolucion(); // días permitidos para devolución
}
