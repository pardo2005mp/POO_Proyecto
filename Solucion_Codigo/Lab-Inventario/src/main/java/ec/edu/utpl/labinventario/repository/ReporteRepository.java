package ec.edu.utpl.labinventario.repository;

import java.sql.SQLException;
import java.util.List;

public interface ReporteRepository {
    List<ResumenTipo> resumenPorTipo() throws SQLException;
}
