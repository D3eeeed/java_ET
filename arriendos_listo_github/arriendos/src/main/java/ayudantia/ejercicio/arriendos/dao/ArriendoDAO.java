package ayudantia.ejercicio.arriendos.dao;

import ayudantia.ejercicio.arriendos.config.Conexion;
import ayudantia.ejercicio.arriendos.model.Arriendo;
import ayudantia.ejercicio.arriendos.model.ArriendoAuto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * DAO (Data Access Object): única clase que escribe SQL sobre la tabla arriendo.
 */
public class ArriendoDAO implements ICrudable<Arriendo> {

    /**
     * Inserta el registro en la tabla
     * @param t objeto que será persistido
     */
    @Override
    public void create(Arriendo t) throws SQLException {
        ArriendoAuto auto = (ArriendoAuto) t;
        String sql = "INSERT INTO arriendo (codigo, cliente, dias, valorDiario) VALUES (?,?,?,?)";

        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            /* Prepara los parámetros de la sentencia SQL (en orden de los ?) */
            ps.setString(1, auto.getCodigo());
            ps.setString(2, auto.getCliente());
            ps.setInt(3, auto.getDias());
            ps.setInt(4, auto.getValorDiario());
            /* Ejecuta la sentencia */
            ps.executeUpdate();
        }
    }

    /**
     * Retorna la colección con los registros rescatados de la base de datos
     * @return colección de arriendos
     */
    @Override
    public ArrayList<Arriendo> read() throws SQLException {
        ArrayList<Arriendo> arriendos = new ArrayList<>();
        String sql = "SELECT codigo, cliente, dias, valorDiario FROM arriendo ORDER BY codigo";

        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            /* Recorre el resultado de la consulta, fila por fila */
            while (rs.next()) {
                String codigo = rs.getString("codigo");
                String cliente = rs.getString("cliente");
                int dias = rs.getInt("dias");
                int valorDiario = rs.getInt("valorDiario");

                /* Crea el objeto y lo agrega a la colección */
                arriendos.add(new ArriendoAuto(codigo, cliente, dias, valorDiario));
            }
        }
        return arriendos;
    }

    /**
     * Actualiza el registro usando los datos del objeto (la clave es el código)
     * @param t objeto que será actualizado
     */
    @Override
    public void update(Arriendo t) throws SQLException {
        ArriendoAuto auto = (ArriendoAuto) t;
        String sql = "UPDATE arriendo SET cliente = ?, dias = ?, valorDiario = ? WHERE codigo = ?";

        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, auto.getCliente());
            ps.setInt(2, auto.getDias());
            ps.setInt(3, auto.getValorDiario());
            ps.setString(4, auto.getCodigo());
            ps.executeUpdate();
        }
    }

    /**
     * Elimina el registro
     * @param t objeto que se elimina
     */
    @Override
    public void delete(Arriendo t) throws SQLException {
        String sql = "DELETE FROM arriendo WHERE codigo = ?";

        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, t.getCodigo());
            ps.executeUpdate();
        }
    }
}
