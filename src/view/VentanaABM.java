package view;

import conexion.Conexion;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;


public class VentanaABM extends JDialog {

    public static final String MASCOTAS = "Mascotas";
    public static final String CUIDADORES = "Cuidadores";
    public static final String VETERINARIOS = "Veterinarios";

   
    private static class Campo {
        final String columna;
        final String etiqueta;
        final int largoMaximo;
        final boolean obligatorio;
        final String consultaOpciones;
        JComponent componente;

        Campo(String columna, String etiqueta, int largoMaximo, boolean obligatorio, String consultaOpciones) {
            this.columna = columna;
            this.etiqueta = etiqueta;
            this.largoMaximo = largoMaximo;
            this.obligatorio = obligatorio;
            this.consultaOpciones = consultaOpciones;
        }
    }

    
    private static class Opcion {
        final int id;
        final String texto;

        Opcion(int id, String texto) {
            this.id = id;
            this.texto = texto;
        }

        @Override
        public String toString() {
            return texto;
        }
    }

    private final String tabla;
    private final String columnaId;
    private final String consultaListado;
    private final List<Campo> campos = new ArrayList<>();

    private JTable tblDatos;
    private DefaultTableModel modelo;
    private JLabel lblModo;
    private JButton btnEliminar;

    private int idSeleccionado = -1; 

    public VentanaABM(Frame ventanaPadre, String entidad) {
        super(ventanaPadre, "Administrar " + entidad.toLowerCase(), true);

        switch (entidad) {
            case MASCOTAS:
                tabla = "mascotas";
                columnaId = "idmascota";
                consultaListado = "SELECT m.idmascota AS 'N°', m.nombre AS 'Nombre', m.especie AS 'Especie', "
                        + "c.nombre AS 'Cuidador' FROM mascotas m "
                        + "JOIN cuidadores c ON c.idcuidador = m.idcuidador ORDER BY m.nombre";
                campos.add(new Campo("nombre", "Nombre:", 50, true, null));
                campos.add(new Campo("especie", "Especie (perro, gato...):", 30, false, null));
                campos.add(new Campo("idcuidador", "Cuidador:", 0, true,
                        "SELECT idcuidador, nombre FROM cuidadores ORDER BY nombre"));
                break;
            case CUIDADORES:
                tabla = "cuidadores";
                columnaId = "idcuidador";
                consultaListado = "SELECT idcuidador AS 'N°', nombre AS 'Nombre', dni AS 'DNI', "
                        + "telefono AS 'Teléfono' FROM cuidadores ORDER BY nombre";
                campos.add(new Campo("nombre", "Nombre y apellido:", 50, true, null));
                campos.add(new Campo("dni", "DNI:", 15, false, null));
                campos.add(new Campo("telefono", "Teléfono:", 30, false, null));
                break;
            case VETERINARIOS:
                tabla = "veterinarios";
                columnaId = "idveterinario";
                consultaListado = "SELECT idveterinario AS 'N°', nombre AS 'Nombre', matricula AS 'Matrícula', "
                        + "telefono AS 'Teléfono' FROM veterinarios ORDER BY nombre";
                campos.add(new Campo("nombre", "Nombre y apellido:", 50, true, null));
                campos.add(new Campo("matricula", "Matrícula:", 20, false, null));
                campos.add(new Campo("telefono", "Teléfono:", 30, false, null));
                break;
            default:
                throw new IllegalArgumentException("Entidad desconocida: " + entidad);
        }

        setSize(760, 440);
        setLocationRelativeTo(ventanaPadre);

        JPanel contenido = new JPanel(new BorderLayout(10, 10));
        contenido.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setContentPane(contenido);

        add(construirPanelTabla(), BorderLayout.CENTER);
        add(construirPanelFormulario(), BorderLayout.EAST);

        cargarOpciones();
        cargarDatos();
        prepararNuevo();
    }

   
    private JScrollPane construirPanelTabla() {
        modelo = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblDatos = new JTable(modelo);
        tblDatos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblDatos.setRowHeight(24);
        tblDatos.setFillsViewportHeight(true);
        tblDatos.getTableHeader().setReorderingAllowed(false);
        tblDatos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarSeleccion();
            }
        });
        return new JScrollPane(tblDatos);
    }

    private JPanel construirPanelFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createTitledBorder("Datos"),
                BorderFactory.createEmptyBorder(4, 8, 8, 8)));
        panel.setPreferredSize(new Dimension(250, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(2, 0, 2, 0);

        lblModo = new JLabel();
        lblModo.setFont(lblModo.getFont().deriveFont(Font.BOLD, 15f));
        panel.add(lblModo, gbc);

        for (Campo campo : campos) {
            campo.componente = campo.consultaOpciones != null ? new JComboBox<Opcion>() : new JTextField();
            gbc.gridy++;
            gbc.insets = new Insets(8, 0, 0, 0);
            panel.add(new JLabel(campo.etiqueta + (campo.obligatorio ? " *" : "")), gbc);
            gbc.gridy++;
            gbc.insets = new Insets(2, 0, 2, 0);
            panel.add(campo.componente, gbc);
        }

        JButton btnGuardar = new JButton("Guardar");
        btnEliminar = new JButton("Eliminar");
        JButton btnNuevo = new JButton("Nuevo");
        btnGuardar.addActionListener(e -> guardar());
        btnEliminar.addActionListener(e -> eliminar());
        btnNuevo.addActionListener(e -> prepararNuevo());

        gbc.gridy++;
        gbc.insets = new Insets(12, 0, 2, 0);
        panel.add(btnGuardar, gbc);
        gbc.insets = new Insets(2, 0, 2, 0);
        gbc.gridy++;
        panel.add(btnEliminar, gbc);
        gbc.gridy++;
        panel.add(btnNuevo, gbc);

        gbc.gridy++;
        panel.add(new JLabel("* obligatorio"), gbc);

        gbc.gridy++;
        gbc.weighty = 1;
        panel.add(Box.createGlue(), gbc);

        return panel;
    }


    private void cargarDatos() {
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(consultaListado);
             ResultSet rs = ps.executeQuery()) {

            ResultSetMetaData meta = rs.getMetaData();
            int cantidadColumnas = meta.getColumnCount();

            String[] nombres = new String[cantidadColumnas];
            for (int i = 0; i < cantidadColumnas; i++) {
                nombres[i] = meta.getColumnLabel(i + 1);
            }
            modelo.setDataVector(new Object[0][], nombres);

            while (rs.next()) {
                Object[] fila = new Object[cantidadColumnas];
                for (int i = 0; i < cantidadColumnas; i++) {
                    fila[i] = rs.getObject(i + 1);
                }
                modelo.addRow(fila);
            }
            tblDatos.getColumnModel().getColumn(0).setMaxWidth(50);

        } catch (SQLException e) {
            mostrarError("Error al leer " + tabla, e);
        }
    }

    
    @SuppressWarnings("unchecked")
    private void cargarOpciones() {
        for (Campo campo : campos) {
            if (campo.consultaOpciones == null) {
                continue;
            }
            JComboBox<Opcion> combo = (JComboBox<Opcion>) campo.componente;
            combo.removeAllItems();
            try (Connection con = Conexion.getConexion();
                 PreparedStatement ps = con.prepareStatement(campo.consultaOpciones);
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    combo.addItem(new Opcion(rs.getInt(1), rs.getString(2)));
                }
            } catch (SQLException e) {
                mostrarError("Error al cargar las opciones de " + campo.etiqueta, e);
            }
        }
    }

    
    private void cargarSeleccion() {
        int fila = tblDatos.getSelectedRow();
        if (fila == -1) {
            return;
        }
        idSeleccionado = ((Number) modelo.getValueAt(fila, 0)).intValue();

        String sql = "SELECT * FROM " + tabla + " WHERE " + columnaId + " = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idSeleccionado);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    for (Campo campo : campos) {
                        if (campo.consultaOpciones != null) {
                            seleccionarOpcion(campo, rs.getInt(campo.columna));
                        } else {
                            String valor = rs.getString(campo.columna);
                            ((JTextField) campo.componente).setText(valor == null ? "" : valor);
                        }
                    }
                }
            }
        } catch (SQLException e) {
            mostrarError("Error al leer el registro", e);
        }

        lblModo.setText("Modificando N° " + idSeleccionado);
        btnEliminar.setEnabled(true);
    }

    @SuppressWarnings("unchecked")
    private void seleccionarOpcion(Campo campo, int id) {
        JComboBox<Opcion> combo = (JComboBox<Opcion>) campo.componente;
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i).id == id) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }

   
    private void prepararNuevo() {
        idSeleccionado = -1;
        tblDatos.clearSelection();
        for (Campo campo : campos) {
            if (campo.componente instanceof JTextField) {
                ((JTextField) campo.componente).setText("");
            } else {
                ((JComboBox<?>) campo.componente).setSelectedIndex(-1);
            }
        }
        lblModo.setText("Nuevo registro");
        btnEliminar.setEnabled(false);
    }

    private void guardar() {
        if (!validar()) {
            return;
        }

        
        StringBuilder sql = new StringBuilder();
        if (idSeleccionado == -1) {
            StringBuilder signos = new StringBuilder();
            sql.append("INSERT INTO ").append(tabla).append(" (");
            for (int i = 0; i < campos.size(); i++) {
                sql.append(i > 0 ? ", " : "").append(campos.get(i).columna);
                signos.append(i > 0 ? ", " : "").append("?");
            }
            sql.append(") VALUES (").append(signos).append(")");
        } else {
            sql.append("UPDATE ").append(tabla).append(" SET ");
            for (int i = 0; i < campos.size(); i++) {
                sql.append(i > 0 ? ", " : "").append(campos.get(i).columna).append(" = ?");
            }
            sql.append(" WHERE ").append(columnaId).append(" = ?");
        }

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql.toString())) {

            int indice = 1;
            for (Campo campo : campos) {
                if (campo.consultaOpciones != null) {
                    Opcion opcion = (Opcion) ((JComboBox<?>) campo.componente).getSelectedItem();
                    ps.setInt(indice++, opcion.id);
                } else {
                    String texto = ((JTextField) campo.componente).getText().trim();
                    if (texto.isEmpty()) {
                        ps.setNull(indice++, Types.VARCHAR);
                    } else {
                        ps.setString(indice++, texto);
                    }
                }
            }
            if (idSeleccionado != -1) {
                ps.setInt(indice, idSeleccionado);
            }

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Datos guardados correctamente.");
            cargarDatos();
            prepararNuevo();

        } catch (SQLIntegrityConstraintViolationException e) {
            JOptionPane.showMessageDialog(this, "Ya existe un registro con esos datos.",
                    "Registro repetido", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            mostrarError("Error al guardar", e);
        }
    }

    private void eliminar() {
        if (idSeleccionado == -1) {
            return;
        }
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Seguro que querés eliminar el registro N° " + idSeleccionado + "?",
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        String sql = "DELETE FROM " + tabla + " WHERE " + columnaId + " = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idSeleccionado);
            ps.executeUpdate();
            cargarDatos();
            prepararNuevo();
        } catch (SQLIntegrityConstraintViolationException e) {
           
            JOptionPane.showMessageDialog(this,
                    "No se puede eliminar porque hay otros datos que dependen de este registro.",
                    "No se puede eliminar", JOptionPane.WARNING_MESSAGE);
        } catch (SQLException e) {
            mostrarError("Error al eliminar", e);
        }
    }

    private boolean validar() {
        for (Campo campo : campos) {
            if (campo.consultaOpciones != null) {
                if (campo.obligatorio && ((JComboBox<?>) campo.componente).getSelectedItem() == null) {
                    advertir("Elegí una opción en \"" + quitarDosPuntos(campo.etiqueta) + "\".", campo);
                    return false;
                }
            } else {
                String texto = ((JTextField) campo.componente).getText().trim();
                if (campo.obligatorio && texto.isEmpty()) {
                    advertir("El campo \"" + quitarDosPuntos(campo.etiqueta) + "\" es obligatorio.", campo);
                    return false;
                }
                if (texto.length() > campo.largoMaximo) {
                    advertir("El campo \"" + quitarDosPuntos(campo.etiqueta) + "\" admite como máximo "
                            + campo.largoMaximo + " caracteres.", campo);
                    return false;
                }
            }
        }
        return true;
    }

    private void advertir(String mensaje, Campo campo) {
        JOptionPane.showMessageDialog(this, mensaje, "Dato inválido", JOptionPane.WARNING_MESSAGE);
        campo.componente.requestFocusInWindow();
    }

    private String quitarDosPuntos(String etiqueta) {
        return etiqueta.endsWith(":") ? etiqueta.substring(0, etiqueta.length() - 1) : etiqueta;
    }

    private void mostrarError(String titulo, SQLException e) {
        JOptionPane.showMessageDialog(this, titulo + ":\n" + e.getMessage(),
                "Error de base de datos", JOptionPane.ERROR_MESSAGE);
    }
}
