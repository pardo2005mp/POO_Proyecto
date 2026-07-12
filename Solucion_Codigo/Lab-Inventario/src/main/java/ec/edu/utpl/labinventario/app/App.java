package ec.edu.utpl.labinventario.app;

import ec.edu.utpl.labinventario.controller.ActivoController;
import ec.edu.utpl.labinventario.repository.sqlite.ConexionSQLite;
import ec.edu.utpl.labinventario.repository.sqlite.InicializadorBaseDatos;
import ec.edu.utpl.labinventario.repository.sqlite.SQLiteActivoRepository;
import ec.edu.utpl.labinventario.service.ActivoService;
import ec.edu.utpl.labinventario.service.MantenimientoService;
import ec.edu.utpl.labinventario.view.VentanaPrincipal;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                Files.createDirectories(Path.of("database"));
                ConexionSQLite conexion = new ConexionSQLite("database/lab_inventario.db");
                new InicializadorBaseDatos(conexion).inicializar();
                SQLiteActivoRepository repository = new SQLiteActivoRepository(conexion);
                ActivoService service = new ActivoService(repository, repository, repository, new MantenimientoService());
                new VentanaPrincipal(new ActivoController(service)).setVisible(true);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage(), "Error de inicio", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
