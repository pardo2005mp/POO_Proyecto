package ec.edu.utpl.labinventario.view;

import ec.edu.utpl.labinventario.model.Activo;
import ec.edu.utpl.labinventario.model.EstadoActivo;
import ec.edu.utpl.labinventario.model.Hardware;
import ec.edu.utpl.labinventario.model.LicenciaSoftware;
import ec.edu.utpl.labinventario.model.Periferico;
import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class DialogoActivo {
    private final JComboBox<String> tipo = new JComboBox<>(new String[]{"Hardware", "Periferico", "LicenciaSoftware"});
    private final JTextField codigo = new JTextField(18);
    private final JTextField nombre = new JTextField(18);
    private final JTextField marca = new JTextField(18);
    private final JTextField modelo = new JTextField(18);
    private final JTextField laboratorio = new JTextField(18);
    private final JComboBox<EstadoActivo> estado = new JComboBox<>(EstadoActivo.values());
    private final JTextField fecha = new JTextField(LocalDate.now().toString(), 18);
    private final JTextField valor = new JTextField(18);
    private final JLabel etiquetaDetalle1 = new JLabel();
    private final JLabel etiquetaDetalle2 = new JLabel();
    private final JTextField detalle1 = new JTextField(18);
    private final JTextField detalle2 = new JTextField(18);
    private int id;

    public Activo mostrar(Component padre, Activo activo) {
        cargar(activo);
        JPanel panel = construirPanel();
        int resultado = JOptionPane.showConfirmDialog(padre, panel,
                activo == null ? "Nuevo activo" : "Editar activo",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (resultado != JOptionPane.OK_OPTION) {
            return null;
        }
        return crearActivo();
    }

    private JPanel construirPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 6, 4, 6);
        c.fill = GridBagConstraints.HORIZONTAL;

        agregar(panel, c, 0, "Tipo", tipo);
        agregar(panel, c, 1, "Codigo", codigo);
        agregar(panel, c, 2, "Nombre", nombre);
        agregar(panel, c, 3, "Marca", marca);
        agregar(panel, c, 4, "Modelo", modelo);
        agregar(panel, c, 5, "Laboratorio", laboratorio);
        agregar(panel, c, 6, "Estado", estado);
        agregar(panel, c, 7, "Fecha yyyy-MM-dd", fecha);
        agregar(panel, c, 8, "Valor de compra", valor);
        agregar(panel, c, 9, etiquetaDetalle1, detalle1);
        agregar(panel, c, 10, etiquetaDetalle2, detalle2);

        tipo.addActionListener(e -> actualizarEtiquetas());
        actualizarEtiquetas();
        return panel;
    }

    private void agregar(JPanel panel, GridBagConstraints c, int fila, String texto, Component campo) {
        agregar(panel, c, fila, new JLabel(texto), campo);
    }

    private void agregar(JPanel panel, GridBagConstraints c, int fila, JLabel etiqueta, Component campo) {
        c.gridx = 0;
        c.gridy = fila;
        c.weightx = 0;
        panel.add(etiqueta, c);
        c.gridx = 1;
        c.weightx = 1;
        panel.add(campo, c);
    }

    private void actualizarEtiquetas() {
        String seleccionado = String.valueOf(tipo.getSelectedItem());
        if ("Hardware".equals(seleccionado)) {
            etiquetaDetalle1.setText("Procesador");
            etiquetaDetalle2.setText("Memoria GB");
        } else if ("Periferico".equals(seleccionado)) {
            etiquetaDetalle1.setText("Categoria");
            etiquetaDetalle2.setText("Conexion");
        } else {
            etiquetaDetalle1.setText("Proveedor");
            etiquetaDetalle2.setText("Numero de usuarios");
        }
    }

    private void cargar(Activo activo) {
        id = 0;
        codigo.setText("");
        nombre.setText("");
        marca.setText("");
        modelo.setText("");
        laboratorio.setText("");
        estado.setSelectedItem(EstadoActivo.OPERATIVO);
        fecha.setText(LocalDate.now().toString());
        valor.setText("");
        detalle1.setText("");
        detalle2.setText("");

        if (activo == null) {
            tipo.setSelectedItem("Hardware");
            return;
        }

        id = activo.getId();
        tipo.setSelectedItem(activo.getTipo());
        codigo.setText(activo.getCodigo());
        nombre.setText(activo.getNombre());
        marca.setText(activo.getMarca());
        modelo.setText(activo.getModelo());
        laboratorio.setText(activo.getLaboratorio());
        estado.setSelectedItem(activo.getEstado());
        fecha.setText(activo.getFechaAdquisicion().toString());
        valor.setText(String.valueOf(activo.getValorCompra()));
        detalle1.setText(activo.getDetalle1());
        detalle2.setText(activo.getDetalle2());
    }

    private Activo crearActivo() {
        String seleccionado = String.valueOf(tipo.getSelectedItem());
        double valorCompra = Double.parseDouble(valor.getText().trim().replace(',', '.'));
        LocalDate fechaAdquisicion = LocalDate.parse(fecha.getText().trim());
        EstadoActivo estadoActivo = (EstadoActivo) estado.getSelectedItem();

        if ("Hardware".equals(seleccionado)) {
            return new Hardware(id, codigo.getText().trim(), nombre.getText().trim(),
                    marca.getText().trim(), modelo.getText().trim(), laboratorio.getText().trim(),
                    estadoActivo, fechaAdquisicion, valorCompra, detalle1.getText().trim(),
                    Integer.parseInt(detalle2.getText().trim()));
        }
        if ("Periferico".equals(seleccionado)) {
            return new Periferico(id, codigo.getText().trim(), nombre.getText().trim(),
                    marca.getText().trim(), modelo.getText().trim(), laboratorio.getText().trim(),
                    estadoActivo, fechaAdquisicion, valorCompra, detalle1.getText().trim(),
                    detalle2.getText().trim());
        }
        return new LicenciaSoftware(id, codigo.getText().trim(), nombre.getText().trim(),
                marca.getText().trim(), modelo.getText().trim(), laboratorio.getText().trim(),
                estadoActivo, fechaAdquisicion, valorCompra, detalle1.getText().trim(),
                Integer.parseInt(detalle2.getText().trim()));
    }
}
