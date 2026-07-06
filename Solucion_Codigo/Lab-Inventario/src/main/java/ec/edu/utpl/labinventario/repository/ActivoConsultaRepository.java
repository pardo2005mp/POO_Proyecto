package ec.edu.utpl.labinventario.repository;

import ec.edu.utpl.labinventario.model.Activo;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface ActivoConsultaRepository {
    List<Activo> listar() throws SQLException;

    Optional<Activo> buscarPorId(int id) throws SQLException;

    List<Activo> buscar(String texto) throws SQLException;
}
