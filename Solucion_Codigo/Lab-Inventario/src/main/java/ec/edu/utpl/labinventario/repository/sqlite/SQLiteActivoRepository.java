package ec.edu.utpl.labinventario.repository.sqlite;

import ec.edu.utpl.labinventario.model.Activo;
import ec.edu.utpl.labinventario.model.EstadoActivo;
import ec.edu.utpl.labinventario.model.Hardware;
import ec.edu.utpl.labinventario.model.LicenciaSoftware;
import ec.edu.utpl.labinventario.model.Periferico;
import ec.edu.utpl.labinventario.repository.ActivoComandoRepository;
import ec.edu.utpl.labinventario.repository.ActivoConsultaRepository;
import ec.edu.utpl.labinventario.repository.ReporteRepository;
import ec.edu.utpl.labinventario.repository.ResumenTipo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SQLiteActivoRepository implements ActivoConsultaRepository, ActivoComandoRepository, ReporteRepository {
    private final ConexionSQLite conexion;

    public SQLiteActivoRepository(ConexionSQLite conexion) {
        this.conexion = conexion;
    }

    @Override
    public List<Activo> listar() throws SQLException {
        String sql = "select * from activos order by id";
        List<Activo> activos = new ArrayList<>();
        try (Connection cn = conexion.conectar(); Statement st = cn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                activos.add(mapear(rs));
            }
        }
        return activos;
    }

    @Override
    public Optional<Activo> buscarPorId(int id) throws SQLException {
        String sql = "select * from activos where id = ?";
        try (Connection cn = conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapear(rs));
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Activo> buscar(String texto) throws SQLException {
        String sql = "select * from activos where lower(codigo) like ? or lower(nombre) like ? "
                + "or lower(marca) like ? or lower(laboratorio) like ? order by id";
        String valor = "%" + texto.toLowerCase() + "%";
        List<Activo> activos = new ArrayList<>();
        try (Connection cn = conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            for (int i = 1; i <= 4; i++) {
                ps.setString(i, valor);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    activos.add(mapear(rs));
                }
            }
        }
        return activos;
    }

    @Override
    public Activo guardar(Activo activo) throws SQLException {
        String sql = "insert into activos(tipo,codigo,nombre,marca,modelo,laboratorio,estado,fecha_adquisicion,valor_compra,detalle1,detalle2) values(?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection cn = conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            cargarParametros(ps, activo);
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    activo.setId(rs.getInt(1));
                }
            }
        }
        return activo;
    }

    @Override
    public void actualizar(Activo activo) throws SQLException {
        String sql = "update activos set tipo=?,codigo=?,nombre=?,marca=?,modelo=?,laboratorio=?,estado=?,fecha_adquisicion=?,valor_compra=?,detalle1=?,detalle2=? where id=?";
        try (Connection cn = conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            cargarParametros(ps, activo);
            ps.setInt(12, activo.getId());
            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(int id) throws SQLException {
        String sql = "delete from activos where id = ?";
        try (Connection cn = conexion.conectar(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    @Override
    public List<ResumenTipo> resumenPorTipo() throws SQLException {
        String sql = "select tipo, count(*) cantidad, sum(valor_compra) valor_total from activos group by tipo order by tipo";
        List<ResumenTipo> resumen = new ArrayList<>();
        try (Connection cn = conexion.conectar(); Statement st = cn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                resumen.add(new ResumenTipo(rs.getString("tipo"), rs.getInt("cantidad"), rs.getDouble("valor_total")));
            }
        }
        return resumen;
    }

    private void cargarParametros(PreparedStatement ps, Activo activo) throws SQLException {
        ps.setString(1, activo.getTipo());
        ps.setString(2, activo.getCodigo());
        ps.setString(3, activo.getNombre());
        ps.setString(4, activo.getMarca());
        ps.setString(5, activo.getModelo());
        ps.setString(6, activo.getLaboratorio());
        ps.setString(7, activo.getEstado().name());
        ps.setString(8, activo.getFechaAdquisicion().toString());
        ps.setDouble(9, activo.getValorCompra());
        ps.setString(10, activo.getDetalle1());
        ps.setString(11, activo.getDetalle2());
    }

    private Activo mapear(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String tipo = rs.getString("tipo");
        String codigo = rs.getString("codigo");
        String nombre = rs.getString("nombre");
        String marca = rs.getString("marca");
        String modelo = rs.getString("modelo");
        String laboratorio = rs.getString("laboratorio");
        EstadoActivo estado = EstadoActivo.valueOf(rs.getString("estado"));
        LocalDate fecha = LocalDate.parse(rs.getString("fecha_adquisicion"));
        double valor = rs.getDouble("valor_compra");
        String detalle1 = rs.getString("detalle1");
        String detalle2 = rs.getString("detalle2");

        if ("Hardware".equals(tipo)) {
            return new Hardware(id, codigo, nombre, marca, modelo, laboratorio, estado, fecha, valor, detalle1, Integer.parseInt(detalle2));
        }
        if ("Periferico".equals(tipo)) {
            return new Periferico(id, codigo, nombre, marca, modelo, laboratorio, estado, fecha, valor, detalle1, detalle2);
        }
        if ("LicenciaSoftware".equals(tipo)) {
            return new LicenciaSoftware(id, codigo, nombre, marca, modelo, laboratorio, estado, fecha, valor, detalle1, Integer.parseInt(detalle2));
        }
        throw new SQLException("Tipo de activo no soportado: " + tipo);
    }
}
