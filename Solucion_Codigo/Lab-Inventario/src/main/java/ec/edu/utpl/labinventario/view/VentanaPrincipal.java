package ec.edu.utpl.labinventario.view;

import ec.edu.utpl.labinventario.controller.ActivoController;
import ec.edu.utpl.labinventario.model.Activo;
import ec.edu.utpl.labinventario.repository.ResumenLaboratorio;
import ec.edu.utpl.labinventario.repository.ResumenTipo;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class VentanaPrincipal extends JFrame {
    private final ActivoController controller;
    private final DefaultTableModel modeloActivos;
    private final DefaultTableModel modeloTipos;
    private final DefaultTableModel modeloLaboratorios;
    private final JTable tablaActivos;
    private final JTextField textoBuscar;
    private List<Activo> activosActuales = new ArrayList<>();

    public VentanaPrincipal(ActivoController controller) {
        this.controller = controller;
        this.modeloActivos = new DefaultTableModel(new Object[]{
            "Id", "Codigo", "Tipo", "Nombre", "Marca", "Modelo", "Laboratorio",
            "Estado", "Valor", "Mantenimiento"
        }, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        this.modeloTipos = new DefaultTableModel(new Object[]{"Tipo", "Cantidad", "Valor total"}, 0);
        this.modeloLaboratorios = new DefaultTableModel(new Object[]{"Laboratorio", "Cantidad", "Costo mantenimiento"}, 0);
        this.tablaActivos = new JTable(modeloActivos);
        this.textoBuscar = new JTextField(22);
        configurarVentana();
        cargarActivos("");
        cargarReportes();
    }

    private void configurarVentana() {
        setTitle("Lab-Inventario | Gestion de activos de laboratorio");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1180, 680);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel titulo = new JLabel("  Lab-Inventario");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 24));
        add(titulo, BorderLayout.NORTH);

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.addTab("Activos", crearPanelActivos());
        pestanas.addTab("Reportes", crearPanelReportes());
        add(pestanas, BorderLayout.CENTER);
    }

    private JPanel crearPanelActivos() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel herramientas = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton nuevo = new JButton("Nuevo");
        JButton editar = new JButton("Editar");
        JButton eliminar = new JButton("Eliminar");
        JButton actualizar = new JButton("Actualizar");
        JButton exportar = new JButton("Exportar CSV");
        JButton buscar = new JButton("Buscar");

        herramientas.add(nuevo);
        herramientas.add(editar);
        herramientas.add(eliminar);
        herramientas.add(actualizar);
        herramientas.add(exportar);
        herramientas.add(new JLabel("Buscar"));
        herramientas.add(textoBuscar);
        herramientas.add(buscar);

        tablaActivos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaActivos.setAutoCreateRowSorter(true);
        panel.add(herramientas, BorderLayout.NORTH);
        panel.add(new JScrollPane(tablaActivos), BorderLayout.CENTER);

        nuevo.addActionListener(e -> abrirFormulario(null));
        editar.addActionListener(e -> editarSeleccionado());
        eliminar.addActionListener(e -> eliminarSeleccionado());
        actualizar.addActionListener(e -> {
            cargarActivos(textoBuscar.getText());
            cargarReportes();
        });
        exportar.addActionListener(e -> exportarCsv());
        buscar.addActionListener(e -> cargarActivos(textoBuscar.getText()));
        textoBuscar.addActionListener(e -> cargarActivos(textoBuscar.getText()));
        return panel;
    }

    private JPanel crearPanelReportes() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JTabbedPane reportes = new JTabbedPane();
        JTable tablaTipos = new JTable(modeloTipos);
        JTable tablaLaboratorios = new JTable(modeloLaboratorios);
        reportes.addTab("Resumen por tipo", new JScrollPane(tablaTipos));
        reportes.addTab("Mantenimiento por laboratorio", new JScrollPane(tablaLaboratorios));
        JButton recargar = new JButton("Recargar reportes");
        recargar.addActionListener(e -> cargarReportes());
        panel.add(recargar, BorderLayout.NORTH);
        panel.add(reportes, BorderLayout.CENTER);
        return panel;
    }

    private void cargarActivos(String filtro) {
        try {
            activosActuales = controller.buscar(filtro);
            modeloActivos.setRowCount(0);
            for (Activo activo : activosActuales) {
                modeloActivos.addRow(new Object[]{
                    activo.getId(), activo.getCodigo(), activo.getTipo(), activo.getNombre(),
                    activo.getMarca(), activo.getModelo(), activo.getLaboratorio(),
                    activo.getEstado(), String.format("$%.2f", activo.getValorCompra()),
                    String.format("$%.2f", controller.costoMantenimiento(activo))
                });
            }
        } catch (SQLException e) {
            mostrarError(e);
        }
    }

    private void cargarReportes() {
        try {
            modeloTipos.setRowCount(0);
            for (ResumenTipo resumen : controller.reportePorTipo()) {
                modeloTipos.addRow(new Object[]{resumen.getTipo(), resumen.getCantidad(), String.format("$%.2f", resumen.getValorTotal())});
            }
            modeloLaboratorios.setRowCount(0);
            for (ResumenLaboratorio resumen : controller.reportePorLaboratorio()) {
                modeloLaboratorios.addRow(new Object[]{resumen.getLaboratorio(), resumen.getCantidad(), String.format("$%.2f", resumen.getCostoMantenimiento())});
            }
        } catch (SQLException e) {
            mostrarError(e);
        }
    }

    private void abrirFormulario(Activo activo) {
        try {
            Activo resultado = new DialogoActivo().mostrar(this, activo);
            if (resultado != null) {
                controller.guardar(resultado);
                cargarActivos(textoBuscar.getText());
                cargarReportes();
                JOptionPane.showMessageDialog(this, "Activo guardado correctamente");
            }
        } catch (Exception e) {
            mostrarError(e);
        }
    }

    private void editarSeleccionado() {
        int fila = tablaActivos.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un activo");
            return;
        }
        int filaModelo = tablaActivos.convertRowIndexToModel(fila);
        abrirFormulario(activosActuales.get(filaModelo));
    }

    private void eliminarSeleccionado() {
        int fila = tablaActivos.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Seleccione un activo");
            return;
        }
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "Desea eliminar el activo seleccionado?", "Confirmar",
                JOptionPane.YES_NO_OPTION);
        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            int filaModelo = tablaActivos.convertRowIndexToModel(fila);
            controller.eliminar(activosActuales.get(filaModelo).getId());
            cargarActivos(textoBuscar.getText());
            cargarReportes();
        } catch (Exception e) {
            mostrarError(e);
        }
    }

    private void exportarCsv() {
        JFileChooser selector = new JFileChooser();
        selector.setSelectedFile(new File("reporte_activos.csv"));
        if (selector.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(selector.getSelectedFile()))) {
            writer.write("id,codigo,tipo,nombre,marca,modelo,laboratorio,estado,valor_compra,costo_mantenimiento");
            writer.newLine();
            for (Activo activo : activosActuales) {
                writer.write(String.format("%d,%s,%s,%s,%s,%s,%s,%s,%.2f,%.2f",
                        activo.getId(), limpiar(activo.getCodigo()), limpiar(activo.getTipo()),
                        limpiar(activo.getNombre()), limpiar(activo.getMarca()), limpiar(activo.getModelo()),
                        limpiar(activo.getLaboratorio()), activo.getEstado(), activo.getValorCompra(),
                        controller.costoMantenimiento(activo)));
                writer.newLine();
            }
            JOptionPane.showMessageDialog(this, "Reporte exportado correctamente");
        } catch (IOException e) {
            mostrarError(e);
        }
    }

    private String limpiar(String texto) {
        return texto == null ? "" : texto.replace(',', ' ');
    }

    private void mostrarError(Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }
}
