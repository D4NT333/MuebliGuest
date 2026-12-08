 package vista;

 import controlador.PedidoControlador;
import modelo.Pedido;
import modelo.DetallePedido;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Locale;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableRowSorter;
 import java.awt.*;
import java.awt.event.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicArrowButton;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import javax.swing.plaf.basic.BasicScrollBarUI;
 import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Comparator;
 
 
public class VentanaConsultaPedido extends javax.swing.JInternalFrame {
    
    private final PedidoControlador controlador = new PedidoControlador();
    private ArrayList<Pedido> pedidos = new ArrayList<>();
    private TableRowSorter<DefaultTableModel> sorter;
    private boolean modoEdicion = false;
    private int idPedidoEditar = -1;
    private final Map<String, Integer> clientesConsulta = new LinkedHashMap<>();

    private boolean cargandoClientes = false;
    
    private static final Color CARBON = Color.decode("#1F232B");
    private static final Color PIZARRA = Color.decode("#2A2F38");
    private static final Color GRIS = Color.decode("#D9D9D9");
    private static final Color CIAN = Color.decode("#3EC1D3");
    private static final Color TURQUESA = Color.decode("#2D9C9C");
    private static final Color BLANCO = Color.decode("#F5F7FA");
    private static final Color VERDE = Color.decode("#27AE60");
    private static final Color AMARILLO = Color.decode("#F2C94C");
    private static final Color ROJO = Color.decode("#EB5757");
    private static final Color BORDE = Color.decode("#46505E");

  
    public VentanaConsultaPedido(){
        initComponents();

    jTable1.setDefaultEditor(Object.class, null);

    jTable1.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
    );

    jTable1.getTableHeader()
            .setReorderingAllowed(false);

    cargarEstados();

    DefaultTableModel modelo =
            (DefaultTableModel) jTable1.getModel();

    sorter = new TableRowSorter<>(modelo);

    jTable1.setRowSorter(sorter);

    // Evitar que el orden manual interfiera
    // con la prioridad del cliente.

    for (int i = 0; i < modelo.getColumnCount(); i++) {

        sorter.setSortable(i, false);
    }

    configurarColoresTabla();

    jTable1.getSelectionModel()
            .addListSelectionListener(e -> {

        if (!e.getValueIsAdjusting()) {

            actualizarBotones();
        }
    });

    cargarPedidos();

    configurarFiltros();

    actualizarBotones();

    configurarEstilos();
    }
 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jcbCliente = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jbnDetails = new javax.swing.JButton();
        jbnUpdate = new javax.swing.JButton();
        jbnCancel = new javax.swing.JButton();
        jcbEstado = new javax.swing.JComboBox<>();

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Consulta de pedidos");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Buscar por ID del cliente");

        jcbCliente.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Id", "Cliente", "Total", "Estado"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jbnDetails.setBackground(new java.awt.Color(0, 0, 0));
        jbnDetails.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jbnDetails.setForeground(new java.awt.Color(255, 255, 255));
        jbnDetails.setText("Ver detalles");
        jbnDetails.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnDetailsActionPerformed(evt);
            }
        });

        jbnUpdate.setBackground(new java.awt.Color(0, 0, 0));
        jbnUpdate.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jbnUpdate.setForeground(new java.awt.Color(255, 255, 255));
        jbnUpdate.setText("Actualizar");
        jbnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnUpdateActionPerformed(evt);
            }
        });

        jbnCancel.setBackground(new java.awt.Color(0, 0, 0));
        jbnCancel.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jbnCancel.setForeground(new java.awt.Color(255, 255, 255));
        jbnCancel.setText("Cancelar pedido");
        jbnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnCancelActionPerformed(evt);
            }
        });

        jcbEstado.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(jbnDetails)
                            .addGap(170, 170, 170)
                            .addComponent(jbnUpdate)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jbnCancel))
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 769, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jcbCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 466, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(33, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                    .addContainerGap(502, Short.MAX_VALUE)
                    .addComponent(jcbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 297, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(23, 23, 23)))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jcbCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(9, 9, 9)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jbnDetails)
                    .addComponent(jbnUpdate)
                    .addComponent(jbnCancel))
                .addContainerGap(39, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(104, 104, 104)
                    .addComponent(jcbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(343, Short.MAX_VALUE)))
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

    private void jbnDetailsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnDetailsActionPerformed
         Pedido pedido = obtenerPedidoSeleccionado();

    if (pedido == null) {
        return;
    }

    DefaultTableModel modelo = new DefaultTableModel(
            new String[] {
                "Mueble",
                "Cantidad",
                "Precio unitario",
                "Subtotal"
            }, 0) {

        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    for (DetallePedido detalle : pedido.getDetalles()) {

        modelo.addRow(new Object[] {

            detalle.getMueble().getNombre(),
            detalle.getCantidad(),
            detalle.getPrecioUnitario(),
            detalle.calcularSubtotal()

        });
    }

    JTable tabla = new JTable(modelo);

    tabla.setRowHeight(28);

    JScrollPane scroll = new JScrollPane(tabla);

    scroll.setPreferredSize(new Dimension(650, 180));

    JPanel panel = new JPanel();

    panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

    panel.add(new JLabel("Pedido #" + pedido.getIdPedido()));

    panel.add(new JLabel("Cliente: " + pedido.getNombreCliente()));

    panel.add(new JLabel("Fecha: " + pedido.getFecha()));

    panel.add(new JLabel("Entrega: " + pedido.getFechaEntrega()));

    panel.add(new JLabel("Estado: " + pedido.getEstado()));

    panel.add(Box.createVerticalStrut(15));

    panel.add(scroll);

    panel.add(Box.createVerticalStrut(15));

    panel.add(new JLabel("Total: $"
            + pedido.calcularTotal().toPlainString()));

    panel.add(new JLabel("Observaciones:"));

    JTextArea observaciones = new JTextArea(
            pedido.getObservaciones(), 3, 40);

    observaciones.setEditable(false);
    observaciones.setLineWrap(true);
    observaciones.setWrapStyleWord(true);

    panel.add(new JScrollPane(observaciones));

    JOptionPane.showMessageDialog(
            this,
            panel,
            "Detalles del pedido",
            JOptionPane.PLAIN_MESSAGE
        );
    }//GEN-LAST:event_jbnDetailsActionPerformed

    private void jbnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnCancelActionPerformed
        Pedido pedido = obtenerPedidoSeleccionado();

    if (pedido == null) {
        return;
    }

    int respuesta = JOptionPane.showConfirmDialog(
            this,
            "Desea cancelar el pedido #"
            + pedido.getIdPedido() + "?\n"
            + "Tambien se cancelara su orden de produccion.",
            "Cancelar pedido",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE
    );

    if (respuesta != JOptionPane.YES_OPTION) {
        return;
    }

    try {

        if (controlador.cancelarPedido(pedido.getIdPedido())) {

            JOptionPane.showMessageDialog(this,
                    "Pedido cancelado correctamente.");

            cargarPedidos();
        }

    } catch (IllegalArgumentException e) {

        JOptionPane.showMessageDialog(this, e.getMessage());

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(this,
                "Error al cancelar:\n" + e.getMessage());
        }
    }//GEN-LAST:event_jbnCancelActionPerformed

    private void jbnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnUpdateActionPerformed
          Pedido pedido = obtenerPedidoSeleccionado();

    if (pedido == null) {
        return;
    }

    if (!"PENDIENTE".equals(pedido.getEstado())) {

        JOptionPane.showMessageDialog(this,
                "Solo se pueden actualizar pedidos pendientes.");

        return;
    }

    VentanaRegistroPedido ventana =
            new VentanaRegistroPedido(pedido);

    ventana.setClosable(true);

    ventana.setDefaultCloseOperation(
            JInternalFrame.DISPOSE_ON_CLOSE);

    ventana.addInternalFrameListener(
            new javax.swing.event.InternalFrameAdapter() {

        @Override
        public void internalFrameClosed(
                javax.swing.event.InternalFrameEvent e) {

            cargarPedidos();

            setVisible(true);
            toFront();
        }
    });

    getDesktopPane().add(ventana);

    this.setVisible(false);

    ventana.setVisible(true);
    ventana.toFront();
    }//GEN-LAST:event_jbnUpdateActionPerformed

    private void cargarPedidos() {

    try {

        pedidos = controlador.listarPedidos();

        cargarClientes();

        filtrarPedidos();

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
                this,
                "Error al cargar pedidos:\n"
                + e.getMessage()
            );
        }
    }
    
    private void cargarEstados() {

    jcbEstado.setModel(new DefaultComboBoxModel<>(
        new String[] {
            "TODOS",
            "PENDIENTE",
            "EN_PRODUCCION",
            "LISTO",
            "ENTREGADO",
            "CANCELADO"
        }
    ));

    jcbEstado.setSelectedIndex(0);
    }
    
    private void filtrarPedidos() {

    if (sorter == null || cargandoClientes) {

        return;
    }

    Integer idCliente = clientesConsulta.get(
            jcbCliente.getSelectedItem()
    );

    String estado = String.valueOf(
            jcbEstado.getSelectedItem()
    );

    // Quitar seleccion y filtros anteriores.

    jTable1.clearSelection();

    sorter.setRowFilter(null);
    sorter.setSortKeys(null);

    // Ordenar los pedidos.

    pedidos.sort(

        Comparator.comparingInt((Pedido pedido) -> {

            if (idCliente != null
                    && pedido.getIdCliente() == idCliente) {

                return 0;
            }

            return 1;

        }).thenComparing(
                Comparator.comparingInt(
                        Pedido::getIdPedido
                ).reversed()
        )
    );

    // Actualizar tabla.

    DefaultTableModel modelo =
            (DefaultTableModel) jTable1.getModel();

    modelo.setRowCount(0);

    for (Pedido pedido : pedidos) {

        modelo.addRow(new Object[] {

            pedido.getIdPedido(),
            pedido.getNombreCliente(),
            pedido.calcularTotal(),
            pedido.getEstado()

        });
    }

    // Filtrar exclusivamente por estado.

    if (!"TODOS".equals(estado)) {

        sorter.setRowFilter(
                new RowFilter<DefaultTableModel, Integer>() {

            @Override
            public boolean include(
                    Entry<? extends DefaultTableModel,
                    ? extends Integer> entry) {

                return estado.equals(
                        entry.getStringValue(3)
                );
            }
        });
    }

    // Regresar al principio de la tabla.

    jScrollPane1.getVerticalScrollBar().setValue(0);

    actualizarBotones();
    }
    
    private void configurarFiltros() {

    jcbCliente.addActionListener(e -> {

        if (!cargandoClientes) {

            filtrarPedidos();
        }
    });

    jcbEstado.addActionListener(e -> {

        filtrarPedidos();
        });
    }
   
    private Pedido obtenerPedidoSeleccionado() {

    int fila = jTable1.getSelectedRow();

    if (fila == -1) {
        return null;
    }

    int indice = jTable1.convertRowIndexToModel(fila);

    return pedidos.get(indice);
    }
    
    private void actualizarBotones() {

    Pedido pedido = obtenerPedidoSeleccionado();

    jbnDetails.setEnabled(pedido != null);

    jbnUpdate.setEnabled(
            pedido != null
            && "PENDIENTE".equals(pedido.getEstado())
    );

    jbnCancel.setEnabled(
            pedido != null
            && !"CANCELADO".equals(pedido.getEstado())
            && !"ENTREGADO".equals(pedido.getEstado())
        );
    }
    
    private void configurarColoresTabla() {

    jTable1.getColumnModel().getColumn(3).setCellRenderer(
            new DefaultTableCellRenderer() {

        @Override
        public Component getTableCellRendererComponent(
                JTable table, Object value,
                boolean isSelected, boolean hasFocus,
                int row, int column) {

            super.getTableCellRendererComponent(
                    table, value, isSelected, hasFocus,
                    row, column);

            setHorizontalAlignment(CENTER);
            setForeground(Color.BLACK);

            switch (String.valueOf(value)) {

                case "PENDIENTE":
                    setBackground(new Color(255, 230, 150));
                    break;

                case "EN_PRODUCCION":
                    setBackground(new Color(160, 210, 255));
                    break;

                case "LISTO":
                    setBackground(new Color(180, 255, 180));
                    break;

                case "ENTREGADO":
                    setBackground(new Color(180, 220, 220));
                    break;

                case "CANCELADO":
                    setBackground(new Color(255, 150, 150));
                    break;

                default:
                    setBackground(table.getBackground());
                    setForeground(table.getForeground());
            }

            return this;
            }
        });
    }
    
    
    private void configurarEstilos() {

    setTitle("Consulta de pedidos");

    setBackground(CARBON);
    setBorder(new LineBorder(CIAN, 1));

    setClosable(true);
    setIconifiable(false);
    setMaximizable(false);

    // Panel principal

    jPanel1.setBackground(CARBON);

    // Titulo

    jLabel1.setForeground(BLANCO);
    jLabel1.setFont(
            new Font("Segoe UI", Font.BOLD, 26));

    // Etiqueta de busqueda

    jLabel2.setText("Buscar por cliente o ID");
    jLabel2.setForeground(CIAN);
    jLabel2.setFont(
            new Font("Segoe UI", Font.BOLD, 16));

    // Componentes
    estilizarCombo(jcbCliente);
    estilizarCombo(jcbEstado);

    // Botones

    estilizarBoton(jbnDetails, PIZARRA, CIAN);
    estilizarBoton(jbnUpdate, CIAN, CARBON);
    estilizarBoton(jbnCancel, PIZARRA, ROJO);

    jbnCancel.setIcon(EstiloUI.icono("cerrar", 16));
    jbnCancel.setIconTextGap(8);

    // Tabla

    configurarEstiloTabla();

    // ScrollPane

    jScrollPane1.setBorder(new LineBorder(BORDE, 1));

    jScrollPane1.setBackground(PIZARRA);
    jScrollPane1.getViewport().setBackground(PIZARRA);

    estilizarScrollBar(
            jScrollPane1.getVerticalScrollBar());

    estilizarScrollBar(
            jScrollPane1.getHorizontalScrollBar());

    // Encabezado personalizado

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

    JLabel titulo = new JLabel(getTitle());

    titulo.setIcon(EstiloUI.icono("pedidos", 20));
    titulo.setIconTextGap(10);

    titulo.setForeground(BLANCO);

    titulo.setFont(
            new Font("Segoe UI", Font.BOLD, 15));

    barra.add(titulo, BorderLayout.WEST);

    addPropertyChangeListener("title", e -> {
        titulo.setText(getTitle());
    });

    // Boton cerrar

    JButton cerrar = new JButton(
            EstiloUI.icono("cerrar", 16));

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
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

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
            new FlowLayout(FlowLayout.RIGHT, 0, 5));

    acciones.setOpaque(false);
    acciones.add(cerrar);

    barra.add(acciones, BorderLayout.EAST);

    // Nuevo contenedor principal

    JPanel principal = new JPanel(new BorderLayout());

    principal.setBackground(CARBON);

    principal.add(barra, BorderLayout.NORTH);
    principal.add(jPanel1, BorderLayout.CENTER);

    setContentPane(principal);

    // Arrastrar ventana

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
    
    
    private void estilizarBoton(
        JButton boton, Color fondo, Color texto) {

    boton.setUI(new BasicButtonUI());

    boton.setFont(
            new Font("Segoe UI", Font.BOLD, 16));

    boton.setBackground(fondo);
    boton.setForeground(texto);

    boton.setContentAreaFilled(true);
    boton.setOpaque(true);
    boton.setFocusPainted(false);

    boton.setBorder(
            BorderFactory.createCompoundBorder(
                    new LineBorder(
                            fondo.equals(CIAN) ? CIAN : texto, 1),
                    new EmptyBorder(10, 20, 10, 20)
            )
    );

    boton.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

    boton.addMouseListener(new MouseAdapter() {

        @Override
        public void mouseEntered(MouseEvent e) {

            if (!boton.isEnabled()) {
                return;
            }

            if (texto.equals(ROJO)) {

                boton.setBackground(ROJO);
                boton.setForeground(CARBON);

            } else {

                boton.setBackground(TURQUESA);
                boton.setForeground(BLANCO);
            }
        }

        @Override
        public void mouseExited(MouseEvent e) {

            boton.setBackground(fondo);
            boton.setForeground(texto);
            }
        });
    }
    
    private void estilizarCampo(JTextField campo) {

    campo.setBackground(PIZARRA);
    campo.setForeground(BLANCO);

    campo.setCaretColor(CIAN);

    campo.setSelectionColor(TURQUESA);
    campo.setSelectedTextColor(BLANCO);

    campo.setFont(
            new Font("Segoe UI", Font.PLAIN, 16));

    campo.setBorder(
            BorderFactory.createCompoundBorder(
                    new LineBorder(BORDE, 1),
                    new EmptyBorder(6, 12, 6, 12)
            )
    );

    campo.addFocusListener(new FocusAdapter() {

        @Override
        public void focusGained(FocusEvent e) {

            campo.setBorder(
                    BorderFactory.createCompoundBorder(
                            new LineBorder(CIAN, 1),
                            new EmptyBorder(6, 12, 6, 12)
                    )
            );
        }

        @Override
        public void focusLost(FocusEvent e) {

            campo.setBorder(
                    BorderFactory.createCompoundBorder(
                            new LineBorder(BORDE, 1),
                            new EmptyBorder(6, 12, 6, 12)
                    )
                );
            }
        });
    }
    
    private void estilizarCombo(JComboBox<?> combo) {

    combo.setUI(new BasicComboBoxUI() {

        @Override
        public void paintCurrentValueBackground(
                Graphics g, Rectangle bounds,
                boolean hasFocus) {

            g.setColor(PIZARRA);

            g.fillRect(
                    bounds.x,
                    bounds.y,
                    bounds.width,
                    bounds.height
            );
        }

        @Override
        public void paintCurrentValue(
                Graphics g, Rectangle bounds,
                boolean hasFocus) {

            super.paintCurrentValue(g, bounds, false);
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

            flecha.setBorder(new EmptyBorder(0, 0, 0, 0));

            return flecha;
        }
    });

    combo.setBackground(PIZARRA);
    combo.setForeground(BLANCO);
    combo.setOpaque(true);

    combo.setFont(
            new Font("Segoe UI", Font.PLAIN, 16));

    combo.setBorder(new LineBorder(BORDE, 1));

    combo.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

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
                            ? TURQUESA : PIZARRA);

            setForeground(BLANCO);

            setBorder(new EmptyBorder(6, 12, 6, 12));

            return this;
            }
        });
    }
    
    
    private void configurarEstiloTabla() {

    jTable1.setBackground(PIZARRA);
    jTable1.setForeground(BLANCO);

    jTable1.setFont(
            new Font("Segoe UI", Font.PLAIN, 15));

    jTable1.setRowHeight(36);

    jTable1.setSelectionBackground(TURQUESA);
    jTable1.setSelectionForeground(BLANCO);

    jTable1.setShowGrid(false);

    jTable1.setIntercellSpacing(new Dimension(0, 0));

    jTable1.setFillsViewportHeight(true);

    // Encabezados

    DefaultTableCellRenderer encabezado =
            new DefaultTableCellRenderer();

    encabezado.setBackground(CARBON);
    encabezado.setForeground(CIAN);

    encabezado.setFont(
            new Font("Segoe UI", Font.BOLD, 14));

    encabezado.setHorizontalAlignment(SwingConstants.CENTER);

    encabezado.setOpaque(true);

    jTable1.getTableHeader().setDefaultRenderer(encabezado);

    jTable1.getTableHeader().setPreferredSize(
            new Dimension(0, 38));

    // Filas

    DefaultTableCellRenderer renderer =
            new DefaultTableCellRenderer() {

        @Override
        public Component getTableCellRendererComponent(
                JTable table, Object value,
                boolean isSelected, boolean hasFocus,
                int row, int column) {

            super.getTableCellRendererComponent(
                    table, value, isSelected,
                    hasFocus, row, column);

            setBackground(isSelected
                    ? TURQUESA
                    : row % 2 == 0 ? PIZARRA : CARBON);

            setForeground(BLANCO);

            setBorder(new EmptyBorder(0, 12, 0, 12));

            switch (column) {

                case 0:
                    setHorizontalAlignment(CENTER);
                    break;

                case 1:
                    setHorizontalAlignment(LEFT);
                    break;

                case 2:

                    setHorizontalAlignment(RIGHT);

                    if (value instanceof Number) {

                        setText(
                            java.text.NumberFormat
                                .getCurrencyInstance(
                                    Locale.forLanguageTag("es-MX"))
                                .format(value)
                        );
                    }

                    break;

                default:
                    setHorizontalAlignment(CENTER);
            }

            return this;
        }
    };

    // Estilo de las primeras tres columnas

    for (int i = 0; i < 3; i++) {

        jTable1.getColumnModel()
                .getColumn(i)
                .setCellRenderer(renderer);
    }

    // Estilo especial para los estados

    configurarColoresTabla();
    }
    
   
    private void estilizarScrollBar(JScrollBar barra) {

    barra.setBackground(PIZARRA);
    barra.setForeground(CIAN);
    barra.setBorder(null);

    barra.setUI(new BasicScrollBarUI() {

        @Override
        protected void configureScrollBarColors() {

            thumbColor = CIAN;
            trackColor = PIZARRA;
        }

        private JButton botonVacio() {

            JButton boton = new JButton();

            Dimension cero = new Dimension(0, 0);

            boton.setPreferredSize(cero);
            boton.setMinimumSize(cero);
            boton.setMaximumSize(cero);

            return boton;
        }

        @Override
        protected JButton createDecreaseButton(int orientation) {

            return botonVacio();
        }

        @Override
        protected JButton createIncreaseButton(int orientation) {

            return botonVacio();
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

            if (r.isEmpty() || !c.isEnabled()) {
                return;
            }

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(CIAN);

            g2.fillRoundRect(
                    r.x + 2,
                    r.y + 2,
                    Math.max(1, r.width - 4),
                    Math.max(1, r.height - 4),
                    10, 10
            );

            g2.dispose();
        }
    });

    if (barra.getOrientation() == JScrollBar.VERTICAL) {

        barra.setPreferredSize(new Dimension(9, 0));

    } else {

        barra.setPreferredSize(new Dimension(0, 9));
        }
    }
    
    private void cargarClientes() {

    Integer idAnterior = clientesConsulta.get(
            jcbCliente.getSelectedItem()
    );

    cargandoClientes = true;

    try {

        clientesConsulta.clear();

        jcbCliente.removeAllItems();

        jcbCliente.addItem("TODOS");

        Map<Integer, String> clientes =
                new LinkedHashMap<>();

        for (Pedido pedido : pedidos) {

            clientes.put(
                    pedido.getIdCliente(),
                    pedido.getNombreCliente()
            );
        }

        clientes.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(
                        String.CASE_INSENSITIVE_ORDER))
                .forEach(cliente -> {

            String texto = cliente.getKey()
                    + " - " + cliente.getValue();

            clientesConsulta.put(
                    texto, cliente.getKey()
            );

            jcbCliente.addItem(texto);

            if (cliente.getKey().equals(idAnterior)) {

                jcbCliente.setSelectedItem(texto);
            }
        });

    } finally {

        cargandoClientes = false;
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JButton jbnCancel;
    private javax.swing.JButton jbnDetails;
    private javax.swing.JButton jbnUpdate;
    private javax.swing.JComboBox<String> jcbCliente;
    private javax.swing.JComboBox<String> jcbEstado;
    // End of variables declaration//GEN-END:variables
}
