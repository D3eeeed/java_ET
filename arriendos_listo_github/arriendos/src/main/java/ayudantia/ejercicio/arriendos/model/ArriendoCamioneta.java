package ayudantia.ejercicio.arriendos.model;

/**
 * Arriendo de camioneta: valor diario fijo y seguro opcional por día.
 * (No se persiste en la versión base del ejercicio: ver Desafío 1 de la guía).
 */
public class ArriendoCamioneta extends Arriendo {
    public static final int VALOR_DIARIO = 55000;
    public static final int SEGURO_DIARIO = 9000;

    private boolean conSeguro;

    public ArriendoCamioneta() {}

    public ArriendoCamioneta(String codigo, String cliente, int dias, boolean conSeguro) {
        super(codigo, cliente, dias);
        this.setConSeguro(conSeguro);
    }

    public boolean getConSeguro() { return this.conSeguro; }

    public void setConSeguro(boolean conSeguro) {
        this.conSeguro = conSeguro;
    }

    @Override
    public double calcularTotal() {
        double total = (double) VALOR_DIARIO * this.getDias();
        if (this.conSeguro) {
            total = total + (double) SEGURO_DIARIO * this.getDias();
        }
        return total;
    }

    @Override
    public String toString() {
        return "[Camioneta] " + super.toString() + " | Seguro: " + (this.conSeguro ? "Sí" : "No");
    }
}
