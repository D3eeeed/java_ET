package ayudantia.ejercicio.arriendos.dao;

import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Contrato CRUD genérico: Create, Read, Update, Delete.
 * @param <T> tipo de objeto que se persiste
 */
public interface ICrudable<T> {
    void create(T t) throws SQLException;
    ArrayList<T> read() throws SQLException;
    void update(T t) throws SQLException;
    void delete(T t) throws SQLException;
}
