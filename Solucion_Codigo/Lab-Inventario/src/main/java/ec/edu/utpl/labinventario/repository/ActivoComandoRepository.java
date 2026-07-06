package ec.edu.utpl.labinventario.repository;

import ec.edu.utpl.labinventario.model.Activo;
import java.sql.SQLException;

public interface ActivoComandoRepository {
    Activo guardar(Activo activo) throws SQLException;

    void actualizar(Activo activo) throws SQLException;

    void eliminar(int id) throws SQLException;
}
