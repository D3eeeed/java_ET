package ayudantia.ejercicio.arriendos.model;

import ayudantia.ejercicio.arriendos.dao.ArriendoDAO;

import java.sql.SQLException;
import java.util.List;

/**
 * Clase base de todos los arriendos. Es abstracta: cada tipo de arriendo
 * define cómo se calcula su total (interfaz ICalculable).
 */
public abstract class Arriendo implements ICalculable {
    private String codigo;
    private String cliente;
    private int dias;

    public Arriendo() {}

    public Arriendo(String codigo, String cliente, int dias) {
        this.setCodigo(codigo);
        this.setCliente(cliente);
        this.setDias(dias);
    }

    public String getCodigo() { return this.codigo; }
    public String getCliente() { return this.cliente; }
    public int getDias() { return this.dias; }

    public void setCodigo(String nuevoCodigo) {
        if (nuevoCodigo != null && nuevoCodigo.trim().length() >= 3
                && nuevoCodigo.trim().length() <= 7) {
            this.codigo = nuevoCodigo.trim();
        } else {
            throw new IllegalArgumentException("El código debe tener entre 3 y 7 caracteres.");
        }
    }

    public void setCliente(String nuevoCliente) {
        if (nuevoCliente != null && !nuevoCliente.isBlank()
                && nuevoCliente.trim().length() <= 60) {
            this.cliente = nuevoCliente.trim();
        } else {
            throw new IllegalArgumentException("El cliente es obligatorio (máximo 60 caracteres).");
        }
    }

    public void setDias(int nuevosDias) {
        if (nuevosDias > 0) {
            this.dias = nuevosDias;
        } else {
            throw new IllegalArgumentException("Los días deben ser mayores a 0.");
        }
    }

    /* Dos arriendos son iguales si tienen el mismo código */
    @Override
    public boolean equals(Object o) {
        if (o instanceof Arriendo a) {
            return a.getCodigo().equalsIgnoreCase(this.codigo);
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.codigo == null ? 0 : this.codigo.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        return "Código: " + this.codigo + " | Cliente: " + this.cliente
                + " | Días: " + this.dias + " | Total: $" + this.calcularTotal();
    }

    /* ---------- Persistencia: delega en el DAO ---------- */

    public static List<Arriendo> listar() throws SQLException {
        ArriendoDAO dao = new ArriendoDAO();
        return dao.read();
    }

    public void crear() throws SQLException {
        ArriendoDAO dao = new ArriendoDAO();
        dao.create(this);
    }

    public void actualizar() throws SQLException {
        ArriendoDAO dao = new ArriendoDAO();
        dao.update(this);
    }

    public void eliminar() throws SQLException {
        ArriendoDAO dao = new ArriendoDAO();
        dao.delete(this);
    }
}
