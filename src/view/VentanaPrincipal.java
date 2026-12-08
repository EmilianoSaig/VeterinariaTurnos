package view;

import conexion.Conexion;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VentanaPrincipal extends javax.swing.JFrame {

    private static final String ESTADO_ACTIVO = "ACTIVO";
    private static final String ESTADO_CANCELADO = "CANCELADO";

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

    private static final int COL_ID = 0;
    private static final int COL_FECHA = 1;
    private static final int COL_HORA = 2;
    private static final int COL_MASCOTA = 3;
    private static final int COL_CUIDADOR = 4;
    private static final int COL_VETERINARIO = 5;
    private static final int COL_ESTADO = 6;

    private static final Color COLOR_ACTIVO = new Color(30, 130, 60);
    private static final Color COLOR_CANCELADO = new Color(180, 40, 40);
    private static final Color FONDO_CANCELADO = new Color(245, 245, 245);

   
    private DefaultTableModel modelo;
    private int idSeleccionado = -1;

    // Los combos muestran texto, pero en la tabla turnos se guarda el id.
    // Estos mapas traducen el texto que se ve en el combo al id de la base.
    // Mascota se muestra como "Rocky (Juan Perez)" porque puede haber dos
    // mascotas con el mismo nombre que sean de distintos cuidadores.
    private final Map<String, Integer> idsMascotas = new HashMap<>();
    private final Map<String, Integer> idsVeterinarios = new HashMap<>();

    public VentanaPrincipal() {
        initComponents();       
        configurarComponentes(); 
        cargarOpcionesCombos();
        cargarTurnos();
        prepararNuevoTurno();
    }

    
    private void configurarComponentes() {
       
        pack();
        Rectangle pantalla = GraphicsEnvironment.getLocalGraphicsEnvironment().getMaximumWindowBounds();
        int ancho = Math.min(Math.max(getWidth(), 1050), pantalla.width);
        int alto = Math.min(getHeight(), pantalla.height); // sin pasarse de la pantalla
        setSize(ancho, alto);
        setMinimumSize(new Dimension(900, alto));
        setLocationRelativeTo(null);

        
        modelo = (DefaultTableModel) tblTurnos.getModel();
        tblTurnos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblTurnos.setDefaultRenderer(Object.class, new RenderTurnos());
        tblTurnos.getColumnModel().getColumn(COL_ID).setPreferredWidth(40);
        tblTurnos.getColumnModel().getColumn(COL_FECHA).setPreferredWidth(90);
        tblTurnos.getColumnModel().getColumn(COL_HORA).setPreferredWidth(60);
        tblTurnos.getColumnModel().getColumn(COL_ESTADO).setPreferredWidth(90);

       
        tblTurnos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarSeleccionEnFormulario();
            }
        });

        spnFecha.setModel(new SpinnerDateModel());
        spnFecha.setEditor(new JSpinner.DateEditor(spnFecha, "dd/MM/yyyy"));
        spnHora.setModel(new SpinnerDateModel());
        spnHora.setEditor(new JSpinner.DateEditor(spnHora, "HH:mm"));

        // Mascota y veterinario se eligen de la lista (vienen de sus tablas).
        // Para agregar nuevos se usa el menú Administrar.
        cboMascota.setEditable(false);
        cboVeterinario.setEditable(false);
        // El cuidador no se elige: es el dueño de la mascota (mascotas.idcuidador).
        cboCuidador.setEditable(false);
        cboCuidador.setEnabled(false);
        lblCuidador.setText("Cuidador (dueño de la mascota):");

     
        java.net.URL urlLogo = getClass().getResource("/conexion/logovet.png");
        if (urlLogo != null) {
            Image logo = new ImageIcon(urlLogo).getImage()
                    .getScaledInstance(130, 130, Image.SCALE_SMOOTH);
            lblLogo.setIcon(new ImageIcon(logo));
            lblLogo.setText("");
            lblLogo.setHorizontalAlignment(SwingConstants.CENTER);
        }
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlBusqueda = new javax.swing.JPanel();
        lblBuscarMascota = new javax.swing.JLabel();
        txtBuscarMascota = new javax.swing.JTextField();
        lblBuscarCuidador = new javax.swing.JLabel();
        txtBuscarCuidador = new javax.swing.JTextField();
        lblBuscarEstado = new javax.swing.JLabel();
        cboFiltroEstado = new javax.swing.JComboBox<>();
        btnBuscar = new javax.swing.JButton();
        btnVerTodos = new javax.swing.JButton();
        scrTurnos = new javax.swing.JScrollPane();
        tblTurnos = new javax.swing.JTable();
        pnlFormulario = new javax.swing.JPanel();
        lblModo = new javax.swing.JLabel();
        lblAyuda = new javax.swing.JLabel();
        lblMascota = new javax.swing.JLabel();
        cboMascota = new javax.swing.JComboBox<>();
        lblCuidador = new javax.swing.JLabel();
        cboCuidador = new javax.swing.JComboBox<>();
        lblVeterinario = new javax.swing.JLabel();
        cboVeterinario = new javax.swing.JComboBox<>();
        lblFechaHora = new javax.swing.JLabel();
        spnFecha = new javax.swing.JSpinner();
        spnHora = new javax.swing.JSpinner();
        btnGuardar = new javax.swing.JButton();
        btnCancelarTurno = new javax.swing.JButton();
        btnNuevo = new javax.swing.JButton();
        lblLogo = new javax.swing.JLabel();
        lblEstado = new javax.swing.JLabel();
        barraMenu = new javax.swing.JMenuBar();
        menuArchivo = new javax.swing.JMenu();
        itemNuevo = new javax.swing.JMenuItem();
        itemActualizar = new javax.swing.JMenuItem();
        sepArchivo = new javax.swing.JPopupMenu.Separator();
        itemSalir = new javax.swing.JMenuItem();
        menuAdministrar = new javax.swing.JMenu();
        itemMascotas = new javax.swing.JMenuItem();
        itemCuidadores = new javax.swing.JMenuItem();
        itemVeterinarios = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Sistema de Turnos - Veterinaria");
        getContentPane().setLayout(new java.awt.BorderLayout(10, 10));

        pnlBusqueda.setBorder(javax.swing.BorderFactory.createTitledBorder("Buscar turnos"));
        pnlBusqueda.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 8, 4));

        lblBuscarMascota.setText("Mascota:");
        pnlBusqueda.add(lblBuscarMascota);

        txtBuscarMascota.setColumns(12);
        txtBuscarMascota.addActionListener(this::txtBuscarMascotaActionPerformed);
        pnlBusqueda.add(txtBuscarMascota);

        lblBuscarCuidador.setText("Cuidador:");
        pnlBusqueda.add(lblBuscarCuidador);

        txtBuscarCuidador.setColumns(12);
        txtBuscarCuidador.addActionListener(this::txtBuscarCuidadorActionPerformed);
        pnlBusqueda.add(txtBuscarCuidador);

        lblBuscarEstado.setText("Estado:");
        pnlBusqueda.add(lblBuscarEstado);

        cboFiltroEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Todos", "Solo activos", "Solo cancelados" }));
        cboFiltroEstado.addActionListener(this::cboFiltroEstadoActionPerformed);
        pnlBusqueda.add(cboFiltroEstado);

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);
        pnlBusqueda.add(btnBuscar);

        btnVerTodos.setText("Ver todos");
        btnVerTodos.addActionListener(this::btnVerTodosActionPerformed);
        pnlBusqueda.add(btnVerTodos);

        getContentPane().add(pnlBusqueda, java.awt.BorderLayout.NORTH);

        scrTurnos.setBorder(javax.swing.BorderFactory.createTitledBorder("Turnos (hacé clic en uno para verlo o modificarlo)"));

        tblTurnos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N°", "Fecha", "Hora", "Mascota", "Cuidador", "Veterinario", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblTurnos.setFillsViewportHeight(true);
        tblTurnos.setRowHeight(24);
        tblTurnos.getTableHeader().setReorderingAllowed(false);
        scrTurnos.setViewportView(tblTurnos);

        getContentPane().add(scrTurnos, java.awt.BorderLayout.CENTER);

        pnlFormulario.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del turno"));

        lblModo.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblModo.setText("Nuevo turno");

        lblAyuda.setForeground(new java.awt.Color(128, 128, 128));
        lblAyuda.setText("Completá los datos y presioná Guardar.");

        lblMascota.setText("Mascota:");

        cboMascota.setEditable(true);
        cboMascota.addActionListener(this::cboMascotaActionPerformed);

        lblCuidador.setText("Cuidador:");

        cboCuidador.setEditable(true);

        lblVeterinario.setText("Veterinario:");

        cboVeterinario.setEditable(true);
        cboVeterinario.addActionListener(this::cboVeterinarioActionPerformed);

        lblFechaHora.setText("Fecha (dd/mm/aaaa)  y  hora (hh:mm):");

        btnGuardar.setText("Guardar turno");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);

        btnCancelarTurno.setText("Cancelar turno");
        btnCancelarTurno.addActionListener(this::btnCancelarTurnoActionPerformed);

        btnNuevo.setText("Nuevo turno");
        btnNuevo.addActionListener(this::btnNuevoActionPerformed);

        lblLogo.setText("jLabel1");

        javax.swing.GroupLayout pnlFormularioLayout = new javax.swing.GroupLayout(pnlFormulario);
        pnlFormulario.setLayout(pnlFormularioLayout);
        pnlFormularioLayout.setHorizontalGroup(
            pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormularioLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblModo, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                    .addComponent(lblAyuda, javax.swing.GroupLayout.DEFAULT_SIZE, 260, Short.MAX_VALUE)
                    .addComponent(lblMascota)
                    .addComponent(cboMascota, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblCuidador)
                    .addComponent(cboCuidador, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblVeterinario)
                    .addComponent(cboVeterinario, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblFechaHora)
                    .addGroup(pnlFormularioLayout.createSequentialGroup()
                        .addComponent(spnFecha, javax.swing.GroupLayout.DEFAULT_SIZE, 130, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(spnHora, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE))
                    .addComponent(btnGuardar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnCancelarTurno, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnNuevo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(pnlFormularioLayout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pnlFormularioLayout.setVerticalGroup(
            pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormularioLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblModo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblAyuda)
                .addGap(18, 18, 18)
                .addComponent(lblMascota)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cboMascota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblCuidador)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cboCuidador, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblVeterinario)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cboVeterinario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblFechaHora)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnlFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(spnFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spnHora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(btnGuardar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnCancelarTurno)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnNuevo)
                .addGap(43, 43, 43)
                .addComponent(lblLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(56, Short.MAX_VALUE))
        );

        getContentPane().add(pnlFormulario, java.awt.BorderLayout.EAST);

        lblEstado.setText(" ");
        getContentPane().add(lblEstado, java.awt.BorderLayout.SOUTH);

        menuArchivo.setText("Archivo");

        itemNuevo.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_N, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        itemNuevo.setText("Nuevo turno");
        itemNuevo.addActionListener(this::itemNuevoActionPerformed);
        menuArchivo.add(itemNuevo);

        itemActualizar.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_F5, 0));
        itemActualizar.setText("Actualizar tabla");
        itemActualizar.addActionListener(this::itemActualizarActionPerformed);
        menuArchivo.add(itemActualizar);
        menuArchivo.add(sepArchivo);

        itemSalir.setText("Salir");
        itemSalir.addActionListener(this::itemSalirActionPerformed);
        menuArchivo.add(itemSalir);

        barraMenu.add(menuArchivo);

        menuAdministrar.setText("Administrar");

        itemMascotas.setText("Mascotas");
        itemMascotas.addActionListener(this::itemMascotasActionPerformed);
        menuAdministrar.add(itemMascotas);

        itemCuidadores.setText("Cuidadores");
        itemCuidadores.addActionListener(this::itemCuidadoresActionPerformed);
        menuAdministrar.add(itemCuidadores);

        itemVeterinarios.setText("Veterinarios");
        itemVeterinarios.addActionListener(this::itemVeterinariosActionPerformed);
        menuAdministrar.add(itemVeterinarios);

        barraMenu.add(menuAdministrar);

        setJMenuBar(barraMenu);

        pack();
    }// </editor-fold>//GEN-END:initComponents

 
    private void txtBuscarMascotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscarMascotaActionPerformed
        cargarTurnos(); 
    }//GEN-LAST:event_txtBuscarMascotaActionPerformed

    private void txtBuscarCuidadorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscarCuidadorActionPerformed
        cargarTurnos();
    }//GEN-LAST:event_txtBuscarCuidadorActionPerformed

    private void cboFiltroEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboFiltroEstadoActionPerformed
        cargarTurnos(); 
    }//GEN-LAST:event_cboFiltroEstadoActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        cargarTurnos();
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnVerTodosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerTodosActionPerformed
        limpiarBusqueda();
    }//GEN-LAST:event_btnVerTodosActionPerformed

    private void cboMascotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboMascotaActionPerformed
        mostrarCuidadorDeMascota();
    }//GEN-LAST:event_cboMascotaActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        guardarTurno();
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnCancelarTurnoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarTurnoActionPerformed
        cancelarTurno();
    }//GEN-LAST:event_btnCancelarTurnoActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        prepararNuevoTurno();
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void itemNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemNuevoActionPerformed
        prepararNuevoTurno();
    }//GEN-LAST:event_itemNuevoActionPerformed

    private void itemActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemActualizarActionPerformed
        cargarTurnos();
    }//GEN-LAST:event_itemActualizarActionPerformed

    private void itemSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemSalirActionPerformed
        dispose();
    }//GEN-LAST:event_itemSalirActionPerformed

    private void itemMascotasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemMascotasActionPerformed
        abrirAdministracion(VentanaABM.MASCOTAS);
    }//GEN-LAST:event_itemMascotasActionPerformed

    private void itemCuidadoresActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemCuidadoresActionPerformed
        abrirAdministracion(VentanaABM.CUIDADORES);
    }//GEN-LAST:event_itemCuidadoresActionPerformed

    private void itemVeterinariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_itemVeterinariosActionPerformed
        abrirAdministracion(VentanaABM.VETERINARIOS);
    }//GEN-LAST:event_itemVeterinariosActionPerformed

    private void cboVeterinarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboVeterinarioActionPerformed
        
    }//GEN-LAST:event_cboVeterinarioActionPerformed

    
    private void limpiarBusqueda() {
        txtBuscarMascota.setText("");
        txtBuscarCuidador.setText("");
        cboFiltroEstado.setSelectedIndex(0);
        cargarTurnos();
    }

    /**
     * Carga la tabla de turnos. Como la tabla turnos solo guarda ids, se hace
     * JOIN con mascotas, cuidadores y veterinarios para mostrar los nombres.
     */
    private void cargarTurnos() {
        String filtroMascota = txtBuscarMascota.getText().trim();
        String filtroCuidador = txtBuscarCuidador.getText().trim();
        int filtroEstado = cboFiltroEstado.getSelectedIndex();

        StringBuilder sql = new StringBuilder(
                "SELECT t.idturno, m.nombre AS mascota, v.nombre AS veterinario, c.nombre AS cuidador, "
                        + "t.fecha, t.hora, t.estado "
                        + "FROM turnos t "
                        + "JOIN mascotas m ON m.idmascota = t.idmascota "
                        + "JOIN cuidadores c ON c.idcuidador = m.idcuidador "
                        + "JOIN veterinarios v ON v.idveterinario = t.idveterinario "
                        + "WHERE 1 = 1");

        List<String> parametros = new ArrayList<>();

        if (!filtroMascota.isEmpty()) {
            sql.append(" AND m.nombre LIKE ?");
            parametros.add("%" + filtroMascota + "%");
        }
        if (!filtroCuidador.isEmpty()) {
            sql.append(" AND c.nombre LIKE ?");
            parametros.add("%" + filtroCuidador + "%");
        }
        if (filtroEstado == 1) {
            sql.append(" AND t.estado = ?");
            parametros.add(ESTADO_ACTIVO);
        } else if (filtroEstado == 2) {
            sql.append(" AND t.estado = ?");
            parametros.add(ESTADO_CANCELADO);
        }

        sql.append(" ORDER BY t.fecha, t.hora");

        modelo.setRowCount(0);
        int activos = 0;

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql.toString())) {

            for (int i = 0; i < parametros.size(); i++) {
                ps.setString(i + 1, parametros.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String estado = rs.getString("estado");
                    if (ESTADO_ACTIVO.equals(estado)) {
                        activos++;
                    }
                    Object[] fila = {
                            rs.getInt("idturno"),
                            rs.getObject("fecha", LocalDate.class),
                            rs.getObject("hora", LocalTime.class),
                            rs.getString("mascota"),
                            rs.getString("cuidador"),
                            rs.getString("veterinario"),
                            estado
                    };
                    modelo.addRow(fila);
                }
            }

        } catch (SQLException e) {
            mostrarErrorBase("Error al leer los turnos", e);
            lblEstado.setText("No se pudieron cargar los turnos.");
            return;
        }


        int total = modelo.getRowCount();
        boolean hayFiltros = !parametros.isEmpty();
        if (total == 0) {
            lblEstado.setText(hayFiltros
                    ? "No se encontraron turnos con ese criterio de búsqueda."
                    : "Todavía no hay turnos cargados.");
        } else {
            lblEstado.setText("Mostrando " + total + (total == 1 ? " turno" : " turnos")
                    + " (" + activos + (activos == 1 ? " activo" : " activos") + ")"
                    + (hayFiltros ? " - búsqueda aplicada" : ""));
        }
    }

    /** Llena los combos de mascota y veterinario con los datos de sus tablas. */
    private void cargarOpcionesCombos() {
        llenarCombo(cboMascota, idsMascotas,
                "SELECT m.idmascota, CONCAT(m.nombre, ' (', c.nombre, ')') "
                        + "FROM mascotas m JOIN cuidadores c ON c.idcuidador = m.idcuidador "
                        + "ORDER BY m.nombre, c.nombre");
        llenarCombo(cboVeterinario, idsVeterinarios,
                "SELECT idveterinario, nombre FROM veterinarios ORDER BY nombre");
    }

    /** La consulta debe devolver dos columnas: el id y el texto a mostrar. */
    private void llenarCombo(JComboBox<String> combo, Map<String, Integer> ids, String sql) {
        String textoActual = textoDe(combo);
        combo.removeAllItems();
        ids.clear();

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String texto = rs.getString(2);
                ids.put(texto, rs.getInt(1));
                combo.addItem(texto);
            }
        } catch (SQLException e) {
            mostrarErrorBase("No se pudieron cargar las opciones", e);
        }

        seleccionarEnCombo(combo, textoActual);
    }

    /** Muestra en el combo de cuidador el dueño de la mascota elegida. */
    private void mostrarCuidadorDeMascota() {
        cboCuidador.removeAllItems();
        Integer idMascota = idsMascotas.get(textoDe(cboMascota));
        if (idMascota == null) {
            return;
        }

        String sql = "SELECT c.nombre FROM mascotas m "
                + "JOIN cuidadores c ON c.idcuidador = m.idcuidador WHERE m.idmascota = ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idMascota);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    cboCuidador.addItem(rs.getString(1));
                }
            }
        } catch (SQLException e) {
            System.err.println("No se pudo obtener el cuidador: " + e.getMessage());
        }
    }



    private void prepararNuevoTurno() {
        idSeleccionado = -1;
        tblTurnos.clearSelection();

        cboMascota.setSelectedIndex(-1);
        cboVeterinario.setSelectedIndex(-1);
        cboCuidador.removeAllItems();
        ponerFecha(LocalDate.now());
        ponerHora(LocalTime.of(9, 0));

        setFormularioEditable(true);
        lblModo.setText("Nuevo turno");
        lblAyuda.setText("Completá los datos y presioná Guardar.");
        btnGuardar.setText("Guardar turno");
        btnCancelarTurno.setEnabled(false);

        cboMascota.requestFocusInWindow();
    }

    private void cargarSeleccionEnFormulario() {
        int fila = tblTurnos.getSelectedRow();
        if (fila == -1) {
            if (idSeleccionado != -1) {
                prepararNuevoTurno();
            }
            return;
        }

        idSeleccionado = (int) modelo.getValueAt(fila, COL_ID);
        boolean cancelado = ESTADO_CANCELADO.equals(modelo.getValueAt(fila, COL_ESTADO));

        // El combo muestra la mascota como "Nombre (Cuidador)"
        seleccionarEnCombo(cboMascota,
                modelo.getValueAt(fila, COL_MASCOTA) + " (" + modelo.getValueAt(fila, COL_CUIDADOR) + ")");
        seleccionarEnCombo(cboVeterinario, (String) modelo.getValueAt(fila, COL_VETERINARIO));
        ponerFecha((LocalDate) modelo.getValueAt(fila, COL_FECHA));
        ponerHora((LocalTime) modelo.getValueAt(fila, COL_HORA));


        setFormularioEditable(!cancelado);
        btnCancelarTurno.setEnabled(!cancelado);
        btnGuardar.setText("Guardar cambios");

        if (cancelado) {
            lblModo.setText("Turno N° " + idSeleccionado + " (cancelado)");
            lblAyuda.setText("Los turnos cancelados no se pueden modificar.");
        } else {
            lblModo.setText("Modificando turno N° " + idSeleccionado);
            lblAyuda.setText("Cambiá los datos y presioná Guardar cambios.");
        }
    }

    private void setFormularioEditable(boolean editable) {
        cboMascota.setEnabled(editable);
        cboVeterinario.setEnabled(editable);
        spnFecha.setEnabled(editable);
        spnHora.setEnabled(editable);
        btnGuardar.setEnabled(editable);
    }


    private void guardarTurno() {
        if (!validarCampos()) {
            return;
        }

        String mascota = textoDe(cboMascota);
        String veterinario = textoDe(cboVeterinario);
        int idMascota = idsMascotas.get(mascota);
        int idVeterinario = idsVeterinarios.get(veterinario);
        LocalDate fecha = leerFecha();
        LocalTime hora = leerHora();
        boolean esNuevo = idSeleccionado == -1;

        if (esNuevo && fecha.atTime(hora).isBefore(LocalDateTime.now())) {
            int respuesta = JOptionPane.showConfirmDialog(this,
                    "La fecha y hora elegidas (" + fecha.format(FORMATO_FECHA) + " " + hora.format(FORMATO_HORA)
                            + ") ya pasaron.\n¿Querés guardar el turno igual?",
                    "Fecha pasada", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
            if (respuesta != JOptionPane.YES_OPTION) {
                return;
            }
        }

        String conflicto = buscarConflictoHorario(idSeleccionado, idMascota, mascota,
                idVeterinario, veterinario, fecha, hora);
        if (conflicto != null) {
            JOptionPane.showMessageDialog(this, conflicto, "Horario ocupado", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean guardado = esNuevo
                ? insertarTurno(idMascota, mascota, idVeterinario, veterinario, fecha, hora)
                : actualizarTurno(idSeleccionado, idMascota, idVeterinario, fecha, hora);

        if (guardado) {
            cargarTurnos();
            prepararNuevoTurno();
        }
    }

    private boolean insertarTurno(int idMascota, String mascota, int idVeterinario, String veterinario,
                                  LocalDate fecha, LocalTime hora) {
        String sql = "INSERT INTO turnos (idmascota, idveterinario, fecha, hora, estado) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, idMascota);
            ps.setInt(2, idVeterinario);
            ps.setObject(3, fecha);
            ps.setObject(4, hora);
            ps.setString(5, ESTADO_ACTIVO);
            ps.executeUpdate();

            String numero = "";
            try (ResultSet claves = ps.getGeneratedKeys()) {
                if (claves.next()) {
                    numero = " N° " + claves.getInt(1);
                }
            }
            JOptionPane.showMessageDialog(this,
                    "Turno" + numero + " guardado correctamente:\n"
                            + mascota + " con " + veterinario + ", el "
                            + fecha.format(FORMATO_FECHA) + " a las " + hora.format(FORMATO_HORA) + ".",
                    "Turno guardado", JOptionPane.INFORMATION_MESSAGE);
            return true;

        } catch (SQLException e) {
            mostrarErrorBase("Error al guardar el turno", e);
            return false;
        }
    }

    private boolean actualizarTurno(int idTurno, int idMascota, int idVeterinario,
                                    LocalDate fecha, LocalTime hora) {

        String sql = "UPDATE turnos SET idmascota=?, idveterinario=?, fecha=?, hora=? "
                + "WHERE idturno=? AND estado <> ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idMascota);
            ps.setInt(2, idVeterinario);
            ps.setObject(3, fecha);
            ps.setObject(4, hora);
            ps.setInt(5, idTurno);
            ps.setString(6, ESTADO_CANCELADO);

            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(this, "Turno N° " + idTurno + " modificado correctamente.",
                        "Turno modificado", JOptionPane.INFORMATION_MESSAGE);
                return true;
            }
            JOptionPane.showMessageDialog(this,
                    "No se pudo modificar el turno: no existe o ya está cancelado.",
                    "No se pudo modificar", JOptionPane.ERROR_MESSAGE);
            cargarTurnos();
            return false;

        } catch (SQLException e) {
            mostrarErrorBase("Error al modificar el turno", e);
            return false;
        }
    }


    private void cancelarTurno() {
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(this, "Seleccioná un turno de la tabla para cancelarlo.",
                    "Falta selección", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Seguro que querés cancelar el turno N° " + idSeleccionado + " de "
                        + textoDe(cboMascota) + "?\nEsta acción no se puede deshacer.",
                "Confirmar cancelación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }


        String sql = "UPDATE turnos SET estado = ? WHERE idturno = ? AND estado <> ?";

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, ESTADO_CANCELADO);
            ps.setInt(2, idSeleccionado);
            ps.setString(3, ESTADO_CANCELADO);

            if (ps.executeUpdate() > 0) {
                JOptionPane.showMessageDialog(this, "El turno N° " + idSeleccionado + " fue cancelado.",
                        "Turno cancelado", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "No se pudo cancelar el turno: no existe o ya estaba cancelado.",
                        "No se pudo cancelar", JOptionPane.ERROR_MESSAGE);
            }
            cargarTurnos();
            prepararNuevoTurno();

        } catch (SQLException e) {
            mostrarErrorBase("Error al cancelar el turno", e);
        }
    }

    /**
     * Devuelve un mensaje si la mascota o el veterinario ya tienen otro turno
     * activo en la misma fecha y hora, o null si el horario está libre.
     */
    private String buscarConflictoHorario(int idExcluido, int idMascota, String mascota,
                                          int idVeterinario, String veterinario,
                                          LocalDate fecha, LocalTime hora) {

        String sql = "SELECT idturno, idveterinario FROM turnos "
                + "WHERE idturno <> ? AND fecha = ? AND hora = ? AND estado <> ? "
                + "AND (idmascota = ? OR idveterinario = ?)";

        String cuando = "el " + fecha.format(FORMATO_FECHA) + " a las " + hora.format(FORMATO_HORA);

        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idExcluido);
            ps.setObject(2, fecha);
            ps.setObject(3, hora);
            ps.setString(4, ESTADO_CANCELADO);
            ps.setInt(5, idMascota);
            ps.setInt(6, idVeterinario);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int otroTurno = rs.getInt("idturno");

                    if (rs.getInt("idveterinario") == idVeterinario) {
                        return "El veterinario \"" + veterinario + "\" ya tiene otro turno (N° " + otroTurno
                                + ") " + cuando + ".";
                    }
                    return "La mascota \"" + mascota + "\" ya tiene otro turno (N° " + otroTurno
                            + ") " + cuando + ".";
                }
            }
        } catch (SQLException e) {
            mostrarErrorBase("Error al verificar el horario", e);
            return "No se pudo verificar si el horario está libre."; // bloquea el guardado
        }
        return null;
    }

    private boolean validarCampos() {
        if (!idsMascotas.containsKey(textoDe(cboMascota))) {
            advertir("Elegí una mascota de la lista.\n"
                    + "Si no está, cargala desde el menú Administrar > Mascotas.", cboMascota);
            return false;
        }
        if (!idsVeterinarios.containsKey(textoDe(cboVeterinario))) {
            advertir("Elegí un veterinario de la lista.\n"
                    + "Si no está, cargalo desde el menú Administrar > Veterinarios.", cboVeterinario);
            return false;
        }


        try {
            spnFecha.commitEdit();
        } catch (ParseException e) {
            advertir("La fecha no es válida. Usá el formato dd/mm/aaaa, por ejemplo 25/10/2026.", spnFecha);
            return false;
        }
        try {
            spnHora.commitEdit();
        } catch (ParseException e) {
            advertir("La hora no es válida. Usá el formato hh:mm, por ejemplo 09:30.", spnHora);
            return false;
        }
        return true;
    }

    private void advertir(String mensaje, JComponent campo) {
        JOptionPane.showMessageDialog(this, mensaje, "Dato inválido", JOptionPane.WARNING_MESSAGE);
        campo.requestFocusInWindow();
    }

    /** Abre la ventana para dar de alta, modificar o eliminar mascotas, cuidadores o veterinarios. */
    private void abrirAdministracion(String entidad) {
        new VentanaABM(this, entidad).setVisible(true); // es modal: sigue cuando se cierra
        // Al volver, se recargan los combos y la tabla por si se cambió algún nombre
        cargarOpcionesCombos();
        cargarTurnos();
        prepararNuevoTurno();
    }

    /** Elige en el combo el ítem con ese texto, o deja el combo vacío si no está. */
    private void seleccionarEnCombo(JComboBox<String> combo, String texto) {
        combo.setSelectedIndex(-1);
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i).equals(texto)) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }

    private String textoDe(JComboBox<String> combo) {
        Object item = combo.getSelectedItem();
        return item == null ? "" : item.toString();
    }

    private LocalDate leerFecha() {
        Date valor = (Date) spnFecha.getValue();
        return valor.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    private LocalTime leerHora() {
        Date valor = (Date) spnHora.getValue();
        return valor.toInstant().atZone(ZoneId.systemDefault()).toLocalTime().withSecond(0).withNano(0);
    }

    private void ponerFecha(LocalDate fecha) {
        spnFecha.setValue(Date.from(fecha.atStartOfDay(ZoneId.systemDefault()).toInstant()));
    }

    private void ponerHora(LocalTime hora) {
        spnHora.setValue(Date.from(LocalDate.now().atTime(hora).atZone(ZoneId.systemDefault()).toInstant()));
    }

    private void mostrarErrorBase(String titulo, SQLException e) {
        JOptionPane.showMessageDialog(this, titulo + ":\n" + e.getMessage(),
                "Error de base de datos", JOptionPane.ERROR_MESSAGE);
    }

  
    private class RenderTurnos extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable tabla, Object valor, boolean seleccionada,
                                                       boolean conFoco, int fila, int columna) {
            if (valor instanceof LocalDate) {
                valor = ((LocalDate) valor).format(FORMATO_FECHA);
            } else if (valor instanceof LocalTime) {
                valor = ((LocalTime) valor).format(FORMATO_HORA);
            }

            Component celda = super.getTableCellRendererComponent(tabla, valor, seleccionada, conFoco, fila, columna);
            setHorizontalAlignment(columna <= COL_HORA ? CENTER : LEFT);

            if (!seleccionada) {
                boolean cancelado = ESTADO_CANCELADO.equals(modelo.getValueAt(fila, COL_ESTADO));
                celda.setBackground(cancelado ? FONDO_CANCELADO : tabla.getBackground());
                if (columna == COL_ESTADO) {
                    celda.setForeground(cancelado ? COLOR_CANCELADO : COLOR_ACTIVO);
                } else {
                    celda.setForeground(cancelado ? Color.GRAY : tabla.getForeground());
                }
            }
            return celda;
        }
    }

    public static void main(String[] args) {
        try {
           
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            
        }
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar barraMenu;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCancelarTurno;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnVerTodos;
    private javax.swing.JComboBox<String> cboCuidador;
    private javax.swing.JComboBox<String> cboFiltroEstado;
    private javax.swing.JComboBox<String> cboMascota;
    private javax.swing.JComboBox<String> cboVeterinario;
    private javax.swing.JMenuItem itemActualizar;
    private javax.swing.JMenuItem itemCuidadores;
    private javax.swing.JMenuItem itemMascotas;
    private javax.swing.JMenuItem itemNuevo;
    private javax.swing.JMenuItem itemSalir;
    private javax.swing.JMenuItem itemVeterinarios;
    private javax.swing.JLabel lblAyuda;
    private javax.swing.JLabel lblBuscarCuidador;
    private javax.swing.JLabel lblBuscarEstado;
    private javax.swing.JLabel lblBuscarMascota;
    private javax.swing.JLabel lblCuidador;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblFechaHora;
    private javax.swing.JLabel lblLogo;
    private javax.swing.JLabel lblMascota;
    private javax.swing.JLabel lblModo;
    private javax.swing.JLabel lblVeterinario;
    private javax.swing.JMenu menuAdministrar;
    private javax.swing.JMenu menuArchivo;
    private javax.swing.JPanel pnlBusqueda;
    private javax.swing.JPanel pnlFormulario;
    private javax.swing.JScrollPane scrTurnos;
    private javax.swing.JPopupMenu.Separator sepArchivo;
    private javax.swing.JSpinner spnFecha;
    private javax.swing.JSpinner spnHora;
    private javax.swing.JTable tblTurnos;
    private javax.swing.JTextField txtBuscarCuidador;
    private javax.swing.JTextField txtBuscarMascota;
    // End of variables declaration//GEN-END:variables
}
