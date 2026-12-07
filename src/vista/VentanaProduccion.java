package vista;

import controlador.ProduccionControlador;
import modelo.OrdenProduccion;

import java.awt.Color;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;

import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicArrowButton;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import javax.swing.plaf.basic.BasicScrollBarUI;
import javax.swing.plaf.basic.BasicProgressBarUI;

import static vista.EstiloUI.*;

public class VentanaProduccion extends javax.swing.JInternalFrame {

    
    private final ProduccionControlador controlador = new ProduccionControlador();

    private ArrayList<OrdenProduccion> ordenes =
            new ArrayList<>();

    private int idOrdenSeleccionada = -1;

    private boolean cargandoDatos = false;
  
    public VentanaProduccion() {
         initComponents();
        configurarComponentes();

        configurarSeleccion();

        cargarOrdenes();

        limpiarSeleccion();
        configurarEstilos();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jcbEstado = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jlbProgreso = new javax.swing.JLabel();
        jsbProgreso = new javax.swing.JScrollBar();
        jpbProgreso = new javax.swing.JProgressBar();
        jLabel4 = new javax.swing.JLabel();
        jtfObservaciones = new javax.swing.JTextField();
        jbnUpdate = new javax.swing.JButton();

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Control de produccion");

        jTable1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Orde", "Pedido", "Cliente", "Progreso"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Estado de produccion:");

        jcbEstado.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jcbEstado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jcbEstadoActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Proceso de fabricacion");

        jlbProgreso.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jlbProgreso.setForeground(new java.awt.Color(0, 0, 0));
        jlbProgreso.setText("10%");

        jsbProgreso.setOrientation(javax.swing.JScrollBar.HORIZONTAL);
        jsbProgreso.addAdjustmentListener(new java.awt.event.AdjustmentListener() {
            public void adjustmentValueChanged(java.awt.event.AdjustmentEvent evt) {
                jsbProgresoAdjustmentValueChanged(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Observaciones:");

        jtfObservaciones.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jtfObservaciones.setHorizontalAlignment(javax.swing.JTextField.LEFT);

        jbnUpdate.setBackground(new java.awt.Color(0, 0, 0));
        jbnUpdate.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jbnUpdate.setForeground(new java.awt.Color(255, 255, 255));
        jbnUpdate.setText("Actualizar produccion");
        jbnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnUpdateActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jtfObservaciones)
                    .addComponent(jLabel4)
                    .addComponent(jpbProgreso, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jsbProgreso, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(603, 603, 603)
                        .addComponent(jlbProgreso))
                    .addComponent(jcbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 408, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(jScrollPane1)
                    .addComponent(jLabel1))
                .addContainerGap(21, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jbnUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(43, 43, 43)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jcbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jlbProgreso))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jsbProgreso, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jpbProgreso, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jtfObservaciones, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jbnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(21, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("tab1", jPanel1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jsbProgresoAdjustmentValueChanged(java.awt.event.AdjustmentEvent evt) {//GEN-FIRST:event_jsbProgresoAdjustmentValueChanged
         if (cargandoDatos || idOrdenSeleccionada == -1) {
        return;
    }

    int progreso = jsbProgreso.getValue();

    jpbProgreso.setValue(progreso);

    jlbProgreso.setText(progreso + "%");

    if (progreso == 100) {

        jpbProgreso.setForeground(new Color(0, 180, 100));

    } else {

        jpbProgreso.setForeground(new Color(0, 180, 255));
    }

    cargandoDatos = true;

    if (progreso == 0) {

        jcbEstado.setSelectedItem("PENDIENTE");

    } else if (progreso == 100) {

        jcbEstado.setSelectedItem("TERMINADA");

    } else {

        jcbEstado.setSelectedItem("EN_PROCESO");
    }

    cargandoDatos = false;
    }//GEN-LAST:event_jsbProgresoAdjustmentValueChanged

    private void jcbEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jcbEstadoActionPerformed
         if (cargandoDatos || idOrdenSeleccionada == -1
            || jcbEstado.getSelectedItem() == null) {

        return;
    }

    String estado = jcbEstado.getSelectedItem().toString();

    cargandoDatos = true;

    switch (estado) {

        case "PENDIENTE":

            jsbProgreso.setValue(0);
            jsbProgreso.setEnabled(true);
            break;

        case "EN_PROCESO":

            if (jsbProgreso.getValue() == 100) {
                jsbProgreso.setValue(99);
            }

            jsbProgreso.setEnabled(true);
            break;

        case "TERMINADA":

            jsbProgreso.setValue(100);
            jsbProgreso.setEnabled(true);
            break;

        case "CANCELADA":

            jsbProgreso.setEnabled(false);
            break;
    }

    int progreso = jsbProgreso.getValue();

    jpbProgreso.setValue(progreso);

    jlbProgreso.setText(progreso + "%");

    if (estado.equals("CANCELADA")) {

        jpbProgreso.setForeground(new Color(200, 40, 40));

    } else if (progreso == 100) {

        jpbProgreso.setForeground(new Color(0, 180, 100));

    } else {

        jpbProgreso.setForeground(new Color(0, 180, 255));
    }

        cargandoDatos = false;
    }//GEN-LAST:event_jcbEstadoActionPerformed

    private void jbnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnUpdateActionPerformed
         if (idOrdenSeleccionada == -1) {

        JOptionPane.showMessageDialog(this,
                "Seleccione una orden de produccion.");

        return;
    }

    int respuesta = JOptionPane.showConfirmDialog(
            this,
            "Desea actualizar la orden #"
            + idOrdenSeleccionada + "?",
            "Confirmar actualizacion",
            JOptionPane.YES_NO_OPTION
    );

    if (respuesta != JOptionPane.YES_OPTION) {
        return;
    }

    try {

        OrdenProduccion orden = new OrdenProduccion();

        orden.setIdOrden(idOrdenSeleccionada);

        orden.setEstado(
                jcbEstado.getSelectedItem().toString()
        );

        orden.setProgreso(jsbProgreso.getValue());

        orden.setObservaciones(
                jtfObservaciones.getText().trim()
        );

        if (controlador.actualizarProduccion(orden)) {

            JOptionPane.showMessageDialog(this,
                    "Produccion actualizada correctamente.");

            cargarOrdenes();

            limpiarSeleccion();

        } else {

            JOptionPane.showMessageDialog(this,
                    "No se pudo actualizar la produccion.");
        }

    } catch (IllegalArgumentException e) {

        JOptionPane.showMessageDialog(this,
                e.getMessage(),
                "Datos invalidos",
                JOptionPane.WARNING_MESSAGE);

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(this,
                "Error al actualizar:\n" + e.getMessage());

        e.printStackTrace();
        }
    }//GEN-LAST:event_jbnUpdateActionPerformed

    
    
    
    private void cargarOrdenes() {

    try {

        ArrayList<OrdenProduccion> lista =
                controlador.listarOrdenes();

        jTable1.clearSelection();

        ordenes = lista;

        DefaultTableModel modelo =
                (DefaultTableModel) jTable1.getModel();

        modelo.setRowCount(0);

        for (OrdenProduccion orden : ordenes) {

            modelo.addRow(new Object[] {

                orden.getIdOrden(),
                orden.getIdPedido(),
                orden.getNombreCliente(),
                orden.getProgreso() + "%"

            });
        }

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(this,
                "Error al cargar las ordenes:\n"
                + e.getMessage());
        }
    }
    
    private void configurarComponentes() {

    jcbEstado.removeAllItems();

    jcbEstado.addItem("PENDIENTE");
    jcbEstado.addItem("EN_PROCESO");
    jcbEstado.addItem("TERMINADA");
    jcbEstado.addItem("CANCELADA");
    
    jsbProgreso.setValues(0, 1, 0, 101);
    jsbProgreso.setUnitIncrement(1);
    jsbProgreso.setBlockIncrement(10);

    jpbProgreso.setMinimum(0);
    jpbProgreso.setMaximum(100);
    jpbProgreso.setValue(0);

    jlbProgreso.setText("0%");

    jpbProgreso.setForeground(new Color(0, 180, 255));


    jTable1.setDefaultEditor(Object.class, null);

    jTable1.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
    );

    jTable1.setRowSelectionAllowed(true);
    jTable1.setColumnSelectionAllowed(false);

    jbnUpdate.setText("Actualizar produccion");
    }

    
    
    private void configurarSeleccion() {

    jTable1.getSelectionModel().addListSelectionListener(e -> {

        if (e.getValueIsAdjusting() || cargandoDatos) {
            return;
        }

        int fila = jTable1.getSelectedRow();

        if (fila == -1) {

            limpiarSeleccion();
            return;
        }

        int indice = jTable1.convertRowIndexToModel(fila);

        OrdenProduccion orden = ordenes.get(indice);

        cargandoDatos = true;

        idOrdenSeleccionada = orden.getIdOrden();

        jcbEstado.setSelectedItem(orden.getEstado());

        jsbProgreso.setValue(orden.getProgreso());

        jpbProgreso.setValue(orden.getProgreso());

        jlbProgreso.setText(orden.getProgreso() + "%");

        jtfObservaciones.setText(orden.getObservaciones());

        jcbEstado.setEnabled(true);
        jtfObservaciones.setEnabled(true);
        jbnUpdate.setEnabled(true);

        jsbProgreso.setEnabled(
                !"CANCELADA".equals(orden.getEstado())
        );

        if ("CANCELADA".equals(orden.getEstado())) {

            jpbProgreso.setForeground(new Color(200, 40, 40));

        } else if (orden.getProgreso() == 100) {

            jpbProgreso.setForeground(new Color(0, 180, 100));

        } else {

            jpbProgreso.setForeground(new Color(0, 180, 255));
        }

        jbnUpdate.setText(
                "Actualizar orden #" + idOrdenSeleccionada
        );

        cargandoDatos = false;
        });
    }
    
    private void limpiarSeleccion() {

    cargandoDatos = true;

    idOrdenSeleccionada = -1;

    jcbEstado.setSelectedItem("PENDIENTE");

    jsbProgreso.setValue(0);
    jpbProgreso.setValue(0);

    jlbProgreso.setText("0%");

    jtfObservaciones.setText("");

    jpbProgreso.setForeground(new Color(0, 180, 255));

    jcbEstado.setEnabled(false);
    jsbProgreso.setEnabled(false);
    jtfObservaciones.setEnabled(false);

    jbnUpdate.setEnabled(false);

    jbnUpdate.setText("Actualizar produccion");
    jbnUpdate.setBackground(CIAN);

    cargandoDatos = false;
    }
    
    private void configurarEstilos() {

    setTitle("Control de producción");

    setClosable(true);
    setIconifiable(false);
    setMaximizable(false);

    setBackground(CARBON);
    setBorder(new LineBorder(CIAN, 1));

    jPanel1.setBackground(CARBON);

    // TITULO

    jLabel1.setText("Control de producción");
    jLabel1.setForeground(BLANCO);

    jLabel1.setFont(
            new Font("Segoe UI", Font.BOLD, 26)
    );

    // ETIQUETAS

    JLabel[] etiquetas = {
        jLabel2, jLabel3, jLabel4
    };

    for (JLabel etiqueta : etiquetas) {

        etiqueta.setForeground(CIAN);

        etiqueta.setFont(
                new Font("Segoe UI", Font.BOLD, 16)
        );
    }

    jLabel2.setText("Estado de producción:");
    jLabel3.setText("Proceso de fabricación");
    jLabel4.setText("Observaciones:");

    // PORCENTAJE

    jlbProgreso.setForeground(CIAN);

    jlbProgreso.setFont(
            new Font("Segoe UI", Font.BOLD, 22)
    );

    // COMPONENTES

    estilizarCombo(jcbEstado);

    estilizarCampo(jtfObservaciones);

    estilizarBotonActualizar();

    configurarEstiloTabla();

    configurarEstiloProgreso();

    // SCROLL DE LA TABLA

    jScrollPane1.setBorder(
            new LineBorder(BORDE, 1)
    );

    jScrollPane1.getViewport()
            .setBackground(PIZARRA);

    estilizarScrollBar(
            jScrollPane1.getVerticalScrollBar(), false
    );

    estilizarScrollBar(
            jScrollPane1.getHorizontalScrollBar(), false
    );

    // ENCABEZADO

    configurarBarraSuperior();

    revalidate();
    repaint();
    }
    
    
    
    private void configurarBarraSuperior() {

    if (getUI() instanceof BasicInternalFrameUI ui) {

        ui.setNorthPane(null);
    }

    setBorder(new LineBorder(CIAN, 1));

    JPanel barra = new JPanel(new BorderLayout());

    barra.setBackground(PIZARRA);

    barra.setPreferredSize(new Dimension(0, 42));

    barra.setBorder(
            BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(
                            0, 0, 1, 0, CIAN),
                    new EmptyBorder(0, 14, 0, 8)
            )
    );

    // TITULO E ICONO

    JLabel titulo = new JLabel(getTitle());

    titulo.setIcon(
            EstiloUI.icono("produccion", 20)
    );

    titulo.setIconTextGap(10);

    titulo.setForeground(BLANCO);

    titulo.setFont(
            new Font("Segoe UI", Font.BOLD, 15)
    );

    barra.add(titulo, BorderLayout.WEST);

    addPropertyChangeListener("title", e -> {
        titulo.setText(getTitle());
    });

    // BOTON CERRAR

    JButton cerrar = new JButton(
            EstiloUI.icono("cerrar", 16)
    );

    cerrar.setUI(new BasicButtonUI());

    cerrar.setPreferredSize(new Dimension(36, 30));

    cerrar.setBackground(PIZARRA);
    cerrar.setForeground(ROJO);

    cerrar.setContentAreaFilled(true);
    cerrar.setOpaque(true);
    cerrar.setBorderPainted(false);
    cerrar.setFocusPainted(false);

    cerrar.setToolTipText("Cerrar ventana");

    if (cerrar.getIcon() == null) {

        cerrar.setText("×");
    }

    cerrar.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
    );

    cerrar.addActionListener(e -> doDefaultCloseAction());

    cerrar.addMouseListener(new MouseAdapter() {

        @Override
        public void mouseEntered(MouseEvent e) {

            cerrar.setBackground(ROJO.darker());
        }

        @Override
        public void mouseExited(MouseEvent e) {

            cerrar.setBackground(PIZARRA);
        }
    });

    JPanel acciones = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 0, 5)
    );

    acciones.setOpaque(false);
    acciones.add(cerrar);

    barra.add(acciones, BorderLayout.EAST);

    // CONTENEDOR PRINCIPAL

    JPanel principal = new JPanel(new BorderLayout());

    principal.setBackground(CARBON);

    principal.add(barra, BorderLayout.NORTH);
    principal.add(jPanel1, BorderLayout.CENTER);

    setContentPane(principal);

    // ARRASTRAR VENTANA

    MouseAdapter arrastre = new MouseAdapter() {

        private Point inicio;

        @Override
        public void mousePressed(MouseEvent e) {

            inicio = e.getLocationOnScreen();

            toFront();

            try {

                setSelected(true);

            } catch (java.beans.PropertyVetoException ex) {

                System.err.println(ex.getMessage());
            }
        }

        @Override
        public void mouseDragged(MouseEvent e) {

            if (inicio == null) {
                return;
            }

            Point actual = e.getLocationOnScreen();

            setLocation(
                    getX() + actual.x - inicio.x,
                    getY() + actual.y - inicio.y
            );

            inicio = actual;
        }
    };

    barra.addMouseListener(arrastre);
    barra.addMouseMotionListener(arrastre);

    titulo.addMouseListener(arrastre);
    titulo.addMouseMotionListener(arrastre);
    }
    
    private void estilizarCombo(JComboBox<?> combo) {

    combo.setUI(new BasicComboBoxUI() {

        @Override
        public void paintCurrentValueBackground(
                Graphics g, Rectangle bounds,
                boolean hasFocus) {

            g.setColor(PIZARRA);

            g.fillRect(
                    bounds.x, bounds.y,
                    bounds.width, bounds.height
            );
        }

        @Override
        public void paintCurrentValue(
                Graphics g, Rectangle bounds,
                boolean hasFocus) {

            Component componente =
                    comboBox.getRenderer()
                    .getListCellRendererComponent(
                            listBox,
                            comboBox.getSelectedItem(),
                            -1, false, false
                    );

            componente.setBackground(PIZARRA);

            currentValuePane.paintComponent(
                    g, componente, comboBox,
                    bounds.x, bounds.y,
                    bounds.width, bounds.height, true
            );
        }

        @Override
        protected JButton createArrowButton() {

            JButton flecha = new BasicArrowButton(
                    SwingConstants.SOUTH,
                    PIZARRA,
                    PIZARRA,
                    CIAN,
                    PIZARRA
            );

            flecha.setBorder(
                    new EmptyBorder(0, 0, 0, 0)
            );

            return flecha;
        }
    });

    combo.setBackground(PIZARRA);
    combo.setForeground(BLANCO);
    combo.setOpaque(true);

    combo.setFont(
            new Font("Segoe UI", Font.PLAIN, 16)
    );

    combo.setBorder(new LineBorder(BORDE, 1));

    combo.setRenderer(new DefaultListCellRenderer() {

        @Override
        public Component getListCellRendererComponent(
                JList<?> list, Object value,
                int index, boolean isSelected,
                boolean cellHasFocus) {

            super.getListCellRendererComponent(
                    list, value, index,
                    isSelected, cellHasFocus
            );

            setBackground(
                    isSelected && index >= 0
                    ? Color.decode("#344953")
                    : PIZARRA
            );

            setForeground(BLANCO);

            setBorder(new EmptyBorder(6, 12, 6, 12));

            switch (String.valueOf(value)) {

                case "PENDIENTE":
                    setForeground(AMARILLO);
                    setText("Pendiente");
                    break;

                case "EN_PROCESO":
                    setForeground(CIAN);
                    setText("En proceso");
                    break;

                case "TERMINADA":
                    setForeground(VERDE);
                    setText("Terminada");
                    break;

                case "CANCELADA":
                    setForeground(ROJO);
                    setText("Cancelada");
                    break;
            }

            if (!combo.isEnabled()) {

                setForeground(Color.decode("#89929F"));
            }

            return this;
            }
        });
    }
    
    private void estilizarCampo(JTextField campo) {

    campo.setBackground(PIZARRA);
    campo.setForeground(BLANCO);

    campo.setDisabledTextColor(
            Color.decode("#89929F")
    );

    campo.setCaretColor(CIAN);

    campo.setSelectionColor(TURQUESA);
    campo.setSelectedTextColor(BLANCO);

    campo.setFont(
            new Font("Segoe UI", Font.PLAIN, 16)
    );

    campo.setBorder(
            BorderFactory.createCompoundBorder(
                    new LineBorder(BORDE, 1),
                    new EmptyBorder(8, 12, 8, 12)
            )
    );

    campo.addFocusListener(new FocusAdapter() {

        @Override
        public void focusGained(FocusEvent e) {

            campo.setBorder(
                    BorderFactory.createCompoundBorder(
                            new LineBorder(CIAN, 1),
                            new EmptyBorder(8, 12, 8, 12)
                    )
            );
        }

        @Override
        public void focusLost(FocusEvent e) {

            campo.setBorder(
                    BorderFactory.createCompoundBorder(
                            new LineBorder(BORDE, 1),
                            new EmptyBorder(8, 12, 8, 12)
                    )
                );
            }
        });
    }
    
    private void estilizarBotonActualizar() {

    jbnUpdate.setUI(new BasicButtonUI() {

        @Override
        public void update(Graphics g, JComponent c) {

            g.setColor(
                    c.isEnabled()
                    ? c.getBackground()
                    : PIZARRA
            );

            g.fillRect(
                    0, 0, c.getWidth(), c.getHeight()
            );

            paint(g, c);
        }

        @Override
        protected void paintText(
                Graphics g, AbstractButton b,
                Rectangle rect, String texto) {

            g.setColor(
                    b.isEnabled()
                    ? CARBON
                    : Color.decode("#89929F")
            );

            FontMetrics fm = g.getFontMetrics();

            g.drawString(
                    texto,
                    rect.x,
                    rect.y + fm.getAscent()
            );
        }
    });

    jbnUpdate.setBackground(CIAN);
    jbnUpdate.setForeground(CARBON);

    jbnUpdate.setFont(
            new Font("Segoe UI", Font.BOLD, 16)
    );

    jbnUpdate.setContentAreaFilled(true);
    jbnUpdate.setOpaque(true);
    jbnUpdate.setFocusPainted(false);

    jbnUpdate.setBorder(new LineBorder(CIAN, 1));

    jbnUpdate.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
    );

    jbnUpdate.addMouseListener(new MouseAdapter() {

        @Override
        public void mouseEntered(MouseEvent e) {

            if (jbnUpdate.isEnabled()) {

                jbnUpdate.setBackground(TURQUESA);
            }
        }

        @Override
        public void mouseExited(MouseEvent e) {

            jbnUpdate.setBackground(CIAN);
        }
    });

    jbnUpdate.addPropertyChangeListener("enabled", e -> {

        jbnUpdate.setBackground(CIAN);

        jbnUpdate.setBorder(
                new LineBorder(
                        jbnUpdate.isEnabled()
                        ? CIAN : BORDE, 1
                )
        );

        jbnUpdate.repaint();
    });

    jbnUpdate.setBorder(
            new LineBorder(
                    jbnUpdate.isEnabled()
                    ? CIAN : BORDE, 1
            )
        );
    }
    
    
    private void configurarEstiloTabla() {

    jTable1.setBackground(PIZARRA);
    jTable1.setForeground(BLANCO);

    jTable1.setFont(
            new Font("Segoe UI", Font.PLAIN, 15)
    );

    jTable1.setRowHeight(36);

    jTable1.setSelectionBackground(
            Color.decode("#344953")
    );

    jTable1.setSelectionForeground(BLANCO);

    jTable1.setShowGrid(false);

    jTable1.setIntercellSpacing(
            new Dimension(0, 0)
    );

    jTable1.setFillsViewportHeight(true);

    jTable1.getTableHeader()
            .setReorderingAllowed(false);

    jTable1.getColumnModel()
            .getColumn(0)
            .setHeaderValue("Orden");

    // ENCABEZADOS

    DefaultTableCellRenderer encabezado =
            new DefaultTableCellRenderer();

    encabezado.setBackground(CARBON);
    encabezado.setForeground(CIAN);

    encabezado.setFont(
            new Font("Segoe UI", Font.BOLD, 14)
    );

    encabezado.setHorizontalAlignment(
            SwingConstants.CENTER
    );

    encabezado.setOpaque(true);

    jTable1.getTableHeader()
            .setDefaultRenderer(encabezado);

    jTable1.getTableHeader().setPreferredSize(
            new Dimension(0, 38)
    );

    // FILAS

    DefaultTableCellRenderer renderer =
            new DefaultTableCellRenderer() {

        @Override
        public Component getTableCellRendererComponent(
                JTable tabla, Object value,
                boolean seleccionado, boolean foco,
                int fila, int columna) {

            super.getTableCellRendererComponent(
                    tabla, value, seleccionado,
                    foco, fila, columna
            );

            setBackground(
                    seleccionado
                    ? Color.decode("#344953")
                    : fila % 2 == 0 ? PIZARRA : CARBON
            );

            setForeground(BLANCO);

            setBorder(new EmptyBorder(0, 12, 0, 12));

            setHorizontalAlignment(
                    columna == 2 ? LEFT : CENTER
            );

            return this;
        }
    };

    for (int i = 0; i < 3; i++) {

        jTable1.getColumnModel()
                .getColumn(i)
                .setCellRenderer(renderer);
    }

    // PROGRESO DENTRO DE LA TABLA

    jTable1.getColumnModel().getColumn(3)
            .setCellRenderer(
                new javax.swing.table.TableCellRenderer() {

        private final JProgressBar barra =
                new JProgressBar(0, 100);

        {
            barra.setUI(new BasicProgressBarUI() {

                @Override
                protected Color getSelectionForeground() {

                    return CARBON;
                }

                @Override
                protected Color getSelectionBackground() {

                    return BLANCO;
                }
            });

            barra.setStringPainted(true);
            barra.setBorderPainted(false);

            barra.setFont(
                    new Font("Segoe UI", Font.BOLD, 12)
            );
        }

        @Override
        public Component getTableCellRendererComponent(
                JTable tabla, Object value,
                boolean seleccionado, boolean foco,
                int fila, int columna) {

            int progreso = 0;

            try {

                progreso = Integer.parseInt(
                        String.valueOf(value)
                        .replace("%", "").trim()
                );

            } catch (NumberFormatException e) {

                progreso = 0;
            }

            progreso = Math.max(0, Math.min(100, progreso));

            barra.setValue(progreso);
            barra.setString(progreso + "%");

            barra.setBackground(CARBON);

            barra.setForeground(
                    progreso == 100 ? VERDE : CIAN
            );

            JPanel panel = new JPanel(new BorderLayout());

            panel.setBackground(
                    seleccionado
                    ? Color.decode("#344953")
                    : fila % 2 == 0 ? PIZARRA : CARBON
            );

            panel.setBorder(
                    new EmptyBorder(9, 14, 9, 14)
            );

            panel.add(barra, BorderLayout.CENTER);

            return panel;
            }
        });
    }
    
    
    private void configurarEstiloProgreso() {

    // BARRA QUE CONTROLA EL PORCENTAJE

    estilizarScrollBar(jsbProgreso, true);

    // BARRA QUE MUESTRA EL PORCENTAJE

    jpbProgreso.setUI(new BasicProgressBarUI() {

        @Override
        protected void paintDeterminate(
                Graphics g, JComponent c) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            int ancho = c.getWidth();
            int alto = c.getHeight();

            g2.setColor(PIZARRA);

            g2.fillRoundRect(
                    0, 0, ancho, alto, alto, alto
            );

            int relleno = (int) (
                    ancho * jpbProgreso.getPercentComplete()
            );

            g2.setColor(jpbProgreso.getForeground());

            if (relleno > 0) {

                g2.fillRoundRect(
                        0, 0, relleno, alto, alto, alto
                );
            }

            g2.dispose();
        }
    });

    jpbProgreso.setBackground(PIZARRA);
    jpbProgreso.setForeground(CIAN);

    jpbProgreso.setBorderPainted(false);
    jpbProgreso.setStringPainted(false);

    // SINCRONIZAR EL COLOR DEL PORCENTAJE

    jpbProgreso.addPropertyChangeListener(
            "foreground", e -> {

        jlbProgreso.setForeground(
                jpbProgreso.getForeground()
            );
        });
    }
    
    private void estilizarScrollBar(
        JScrollBar barra, boolean mostrarFlechas) {

    barra.setBackground(PIZARRA);
    barra.setForeground(CIAN);
    barra.setBorder(null);

    barra.setUI(new BasicScrollBarUI() {

        @Override
        protected void configureScrollBarColors() {

            thumbColor = CIAN;
            trackColor = PIZARRA;
        }

        @Override
        protected JButton createDecreaseButton(int orientacion) {

            return crearFlecha(orientacion);
        }

        @Override
        protected JButton createIncreaseButton(int orientacion) {

            return crearFlecha(orientacion);
        }

        private JButton crearFlecha(int direccion) {

            JButton boton = new BasicArrowButton(
                    direccion,
                    PIZARRA,
                    PIZARRA,
                    CIAN,
                    PIZARRA
            );

            boton.setBorder(
                    new EmptyBorder(0, 0, 0, 0)
            );

            if (!mostrarFlechas) {

                Dimension cero = new Dimension(0, 0);

                boton.setPreferredSize(cero);
                boton.setMinimumSize(cero);
                boton.setMaximumSize(cero);
            }

            return boton;
        }

        @Override
        protected void paintTrack(
                Graphics g, JComponent c, Rectangle r) {

            g.setColor(PIZARRA);

            g.fillRect(r.x, r.y, r.width, r.height);
        }

        @Override
        protected void paintThumb(
                Graphics g, JComponent c, Rectangle r) {

            if (r.isEmpty()) {
                return;
            }

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(
                    c.isEnabled() ? CIAN : BORDE
            );

            g2.fillRoundRect(
                    r.x + 2,
                    r.y + 2,
                    Math.max(1, r.width - 4),
                    Math.max(1, r.height - 4),
                    10, 10
            );

            g2.dispose();
        }

        @Override
        protected Dimension getMinimumThumbSize() {

            return new Dimension(20, 20);
        }
    });

    if (!mostrarFlechas) {

        barra.setPreferredSize(
                barra.getOrientation() == JScrollBar.VERTICAL
                ? new Dimension(9, 0)
                : new Dimension(0, 9)
            );
        }
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JButton jbnUpdate;
    private javax.swing.JComboBox<String> jcbEstado;
    private javax.swing.JLabel jlbProgreso;
    private javax.swing.JProgressBar jpbProgreso;
    private javax.swing.JScrollBar jsbProgreso;
    private javax.swing.JTextField jtfObservaciones;
    // End of variables declaration//GEN-END:variables
}
