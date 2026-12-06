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
 
 
public class VentanaConsultaPedido extends javax.swing.JInternalFrame {
    
    private final PedidoControlador controlador = new PedidoControlador();
    private ArrayList<Pedido> pedidos = new ArrayList<>();
    private TableRowSorter<DefaultTableModel> sorter;
    private boolean modoEdicion = false;
    private int idPedidoEditar = -1;

  
    public VentanaConsultaPedido() {
        initComponents();

    jTable1.setDefaultEditor(Object.class, null);

    jTable1.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION);

    jTable1.getTableHeader().setReorderingAllowed(false);

    cargarEstados();

    DefaultTableModel modelo =
            (DefaultTableModel) jTable1.getModel();

    sorter = new TableRowSorter<>(modelo);

    jTable1.setRowSorter(sorter);

    configurarColoresTabla();

    jTable1.getSelectionModel().addListSelectionListener(e -> {

        if (!e.getValueIsAdjusting()) {
            actualizarBotones();
        }
    });

    cargarPedidos();

    actualizarBotones();
    }
    
 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jtfSearch = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jcbEstado = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jbnDetails = new javax.swing.JButton();
        jbnUpdate = new javax.swing.JButton();
        jbnCancel = new javax.swing.JButton();

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Consulta de pedidos");

        jtfSearch.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Buscar por ID del cliente");

        jcbEstado.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N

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

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jtfSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 454, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jcbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 297, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(jbnDetails)
                            .addGap(170, 170, 170)
                            .addComponent(jbnUpdate)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jbnCancel))
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 769, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(33, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addGap(3, 3, 3)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jtfSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jcbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jbnDetails)
                    .addComponent(jbnUpdate)
                    .addComponent(jbnCancel))
                .addContainerGap(39, Short.MAX_VALUE))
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

        ArrayList<Pedido> lista = controlador.listarPedidos();

        jTable1.clearSelection();

        DefaultTableModel modelo =
                (DefaultTableModel) jTable1.getModel();

        if (sorter != null) {
            sorter.setRowFilter(null);
        }

        modelo.setRowCount(0);

        pedidos = lista;

        for (Pedido pedido : pedidos) {

            modelo.addRow(new Object[] {

                pedido.getIdPedido(),
                pedido.getNombreCliente(),
                pedido.calcularTotal(),
                pedido.getEstado()

            });
        }

        filtrarPedidos();

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(this,
                "Error al cargar pedidos:\n"
                + e.getMessage());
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
    }
    
    
    private void filtrarPedidos() {

    if (sorter == null) {
        return;
    }

    String texto = jtfSearch.getText()
            .trim().toLowerCase(Locale.ROOT);

    String estado = String.valueOf(
            jcbEstado.getSelectedItem());

    sorter.setRowFilter(
            new RowFilter<DefaultTableModel, Integer>() {

        @Override
        public boolean include(
                Entry<? extends DefaultTableModel,
                ? extends Integer> entry) {

            Pedido pedido = pedidos.get(
                    entry.getIdentifier());

            boolean coincideTexto =
                    texto.isEmpty()

                    || pedido.getNombreCliente()
                        .toLowerCase(Locale.ROOT)
                        .contains(texto)

                    || String.valueOf(pedido.getIdCliente())
                        .equals(texto)

                    || String.valueOf(pedido.getIdPedido())
                        .equals(texto);

            boolean coincideEstado =
                    estado.equals("TODOS")
                    || pedido.getEstado().equals(estado);

            return coincideTexto && coincideEstado;
        }
    });

    actualizarBotones();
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
    private javax.swing.JComboBox<String> jcbEstado;
    private javax.swing.JTextField jtfSearch;
    // End of variables declaration//GEN-END:variables
}
