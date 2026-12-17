package ayudantia.ejercicio.arriendos.model;

/**
 * Arriendo de auto: se cobra un valor diario.
 * Regla de negocio: 7 días o más tiene 10% de descuento.
 */
public class ArriendoAuto extends Arriendo {
    public static final int DIAS_DESCUENTO = 7;
    public static final double PORCENTAJE_DESCUENTO = 0.10;

    private int valorDiario;

    public ArriendoAuto() {}

    public ArriendoAuto(String codigo, String cliente, int dias, int valorDiario) {
        super(codigo, cliente, dias);
        this.setValorDiario(valorDiario);
    }

    public int getValorDiario() { return this.valorDiario; }

    public void setValorDiario(int nuevoValor) {
        if (nuevoValor > 0) {
            this.valorDiario = nuevoValor;
        } else {
            throw new IllegalArgumentException("El valor diario debe ser mayor a 0.");
        }
    }

    @Override
    public double calcularTotal() {
        double subtotal = (double) this.valorDiario * this.getDias();
        if (this.getDias() >= DIAS_DESCUENTO) {
            subtotal = subtotal * (1 - PORCENTAJE_DESCUENTO);
        }
        return subtotal;
    }

    @Override
    public String toString() {
        return "[Auto] " + super.toString() + " | Valor diario: $" + this.valorDiario;
    }
}
