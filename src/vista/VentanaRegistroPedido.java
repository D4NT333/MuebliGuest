package vista;

import controlador.PedidoControlador;
import modelo.Cliente;
import modelo.Mueble;
import modelo.Pedido;
import modelo.DetallePedido;

import java.sql.SQLException;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.math.BigDecimal;
import java.math.RoundingMode;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class VentanaRegistroPedido extends javax.swing.JInternalFrame {
    
    private final PedidoControlador controlador = new PedidoControlador();

    private ArrayList<Cliente> clientes = new ArrayList<>();

    private ArrayList<Mueble> muebles = new ArrayList<>();

    private final ArrayList<DetallePedido> detalles = new ArrayList<>();
    private boolean modoEdicion = false;
    private int idPedidoEditar = -1;

    public VentanaRegistroPedido() {
         initComponents();

    jTable1.setDefaultEditor(Object.class, null);

    jTable1.setRowSorter(null);

    cargarClientes();
    cargarMuebles();

    configurarCantidad();

    actualizarTabla();

    jtfFechaEntrega.setText(
            LocalDate.now().plusDays(7).toString()
    );

    jbnAddOrder1.setText("Agregar mueble al pedido");
    }

    public VentanaRegistroPedido(Pedido pedido) {

    this();

    modoEdicion = true;

    idPedidoEditar = pedido.getIdPedido();

    setTitle("Actualizar pedido #" + idPedidoEditar);

    jbnFinish.setText("Guardar cambios");
    jbnCancel.setText("Cancelar edicion");

    // Seleccionar cliente original.

    boolean encontrado = false;

    for (int i = 0; i < clientes.size(); i++) {

        if (clientes.get(i).getIdCliente()
                == pedido.getIdCliente()) {

            jcbName1.setSelectedIndex(i);
            encontrado = true;
            break;
        }
    }

    if (!encontrado) {

        Cliente cliente = new Cliente();

        cliente.setIdCliente(pedido.getIdCliente());
        cliente.setNombre(pedido.getNombreCliente());

        clientes.add(cliente);

        jcbName1.addItem(
                cliente.getIdCliente() + " - "
                + cliente.getNombre() + " (Inactivo)");

        jcbName1.setSelectedIndex(clientes.size() - 1);
    }

    // Recuperar fecha y observaciones.

    if (pedido.getFechaEntrega() != null) {

        jtfFechaEntrega.setText(
                pedido.getFechaEntrega().toString());
    }

    jtfText.setText(pedido.getObservaciones());

    // Recuperar los muebles.

    detalles.clear();

    for (DetallePedido original : pedido.getDetalles()) {

        DetallePedido copia = new DetallePedido();

        copia.setMueble(original.getMueble());
        copia.setCantidad(original.getCantidad());
        copia.setPrecioUnitario(original.getPrecioUnitario());
        copia.setEspecificaciones(original.getEspecificaciones());

        detalles.add(copia);
    }

    actualizarTabla();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel3 = new javax.swing.JPanel();
        jbnNewClient1 = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jcbName1 = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        jcbProducts1 = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jsbAmount1 = new javax.swing.JScrollBar();
        jbnAddOrder1 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel12 = new javax.swing.JLabel();
        jlbTotal = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jtfText = new javax.swing.JTextField();
        jbnCancel = new javax.swing.JButton();
        jbnFinish = new javax.swing.JButton();
        jtfFechaEntrega = new javax.swing.JLabel();
        jbnRemove = new javax.swing.JButton();

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        jPanel3.setBackground(new java.awt.Color(204, 204, 204));

        jbnNewClient1.setBackground(new java.awt.Color(0, 0, 0));
        jbnNewClient1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jbnNewClient1.setForeground(new java.awt.Color(255, 255, 255));
        jbnNewClient1.setText("Nuevo Cliente");
        jbnNewClient1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnNewClient1ActionPerformed(evt);
            }
        });

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Nuevo pedido");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("Informacion del cliente");

        jcbName1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("Productos del pedido");

        jcbProducts1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 0, 0));
        jLabel10.setText("Mueble:");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 0, 0));
        jLabel11.setText("Cantidad:");

        jsbAmount1.setOrientation(javax.swing.JScrollBar.HORIZONTAL);

        jbnAddOrder1.setBackground(new java.awt.Color(0, 0, 0));
        jbnAddOrder1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jbnAddOrder1.setForeground(new java.awt.Color(255, 255, 255));
        jbnAddOrder1.setText("Agregar pedido");
        jbnAddOrder1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnAddOrder1ActionPerformed(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Producto", "Cantidad", "Subtotal"
            }
        ));
        jScrollPane2.setViewportView(jTable1);

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(0, 0, 0));
        jLabel12.setText("Importe total:");

        jlbTotal.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jlbTotal.setForeground(new java.awt.Color(0, 0, 0));
        jlbTotal.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jlbTotal.setText("?");

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(0, 0, 0));
        jLabel13.setText("Productos del pedido:");

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(0, 0, 0));
        jLabel14.setText("Fecha estimada de entrega:");

        jLabel15.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(0, 0, 0));
        jLabel15.setText("Observaciones:");

        jtfText.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jtfText.setHorizontalAlignment(javax.swing.JTextField.LEFT);

        jbnCancel.setBackground(new java.awt.Color(0, 0, 0));
        jbnCancel.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jbnCancel.setForeground(new java.awt.Color(255, 255, 255));
        jbnCancel.setText("Cancelar");
        jbnCancel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnCancelActionPerformed(evt);
            }
        });

        jbnFinish.setBackground(new java.awt.Color(0, 0, 0));
        jbnFinish.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jbnFinish.setForeground(new java.awt.Color(255, 255, 255));
        jbnFinish.setText("Finalizar");
        jbnFinish.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnFinishActionPerformed(evt);
            }
        });

        jtfFechaEntrega.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jtfFechaEntrega.setForeground(new java.awt.Color(0, 0, 0));
        jtfFechaEntrega.setText(".");

        jbnRemove.setBackground(new java.awt.Color(0, 0, 0));
        jbnRemove.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jbnRemove.setForeground(new java.awt.Color(255, 255, 255));
        jbnRemove.setText("Remover");
        jbnRemove.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnRemoveActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(271, 271, 271))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jbnAddOrder1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                .addComponent(jcbProducts1, javax.swing.GroupLayout.PREFERRED_SIZE, 448, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jsbAmount1, javax.swing.GroupLayout.PREFERRED_SIZE, 373, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(jLabel9)
                                .addComponent(jLabel8)
                                .addComponent(jLabel7)
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(jcbName1, javax.swing.GroupLayout.PREFERRED_SIZE, 634, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(37, 37, 37)
                                    .addComponent(jbnNewClient1, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addContainerGap(63, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jbnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 50, Short.MAX_VALUE)
                                .addComponent(jbnFinish, javax.swing.GroupLayout.PREFERRED_SIZE, 568, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel15, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel14)
                                .addGap(18, 18, 18)
                                .addComponent(jtfFechaEntrega)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jbnRemove, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel13, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jlbTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jtfText, javax.swing.GroupLayout.Alignment.LEADING))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jbnNewClient1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jcbName1))
                .addGap(18, 18, 18)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel11)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jsbAmount1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jcbProducts1))
                .addGap(18, 18, 18)
                .addComponent(jbnAddOrder1)
                .addGap(18, 18, 18)
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jbnRemove)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel14)
                        .addComponent(jtfFechaEntrega)))
                .addGap(18, 18, 18)
                .addComponent(jLabel15)
                .addGap(2, 2, 2)
                .addComponent(jtfText, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(jlbTotal))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jbnFinish, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jbnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(161, Short.MAX_VALUE))
        );

        jScrollPane1.setViewportView(jPanel3);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 757, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("Registro - Pedido", jPanel2);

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

    private void jbnAddOrder1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnAddOrder1ActionPerformed
         int indice = jcbProducts1.getSelectedIndex();

    if (indice == -1) {

        JOptionPane.showMessageDialog(this,
                "Seleccione un mueble.");

        return;
    }

    Mueble mueble = muebles.get(indice);

    int cantidad = jsbAmount1.getValue();

    BigDecimal precio = BigDecimal.valueOf(mueble.getPrecio())
            .setScale(2, RoundingMode.HALF_UP);

    // Revisamos si el mueble ya esta en el pedido

    for (DetallePedido detalle : detalles) {

        if (detalle.getMueble().getIdMueble()
                == mueble.getIdMueble()
                && detalle.getPrecioUnitario().compareTo(precio) == 0) {

            detalle.setCantidad(
                    detalle.getCantidad() + cantidad
            );

            actualizarTabla();

            return;
        }
    }

    // Si no existe, creamos un nuevo detalle

    DetallePedido detalle = new DetallePedido();

    detalle.setMueble(mueble);
    detalle.setCantidad(cantidad);
    detalle.setPrecioUnitario(precio);
    detalle.setEspecificaciones("");

    detalles.add(detalle);

    actualizarTabla();
    }//GEN-LAST:event_jbnAddOrder1ActionPerformed

    private void jbnNewClient1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnNewClient1ActionPerformed
        VentanaRegistroCliente ventana = new VentanaRegistroCliente();
        getDesktopPane().add(ventana);
        ventana.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jbnNewClient1ActionPerformed

    private void jbnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnCancelActionPerformed
           int respuesta = JOptionPane.showConfirmDialog(
            this,
            "Desea cancelar el pedido actual?",
            "Cancelar pedido",
            JOptionPane.YES_NO_OPTION
    );

    if (respuesta == JOptionPane.YES_OPTION) {

    if (modoEdicion) {

        dispose();

    } else {

        limpiarPedido();
            }
        }
    }//GEN-LAST:event_jbnCancelActionPerformed

    private void jbnFinishActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnFinishActionPerformed
          int indice = jcbName1.getSelectedIndex();

    if (indice == -1) {

        JOptionPane.showMessageDialog(this,
                "Seleccione un cliente.");

        return;
    }

    if (detalles.isEmpty()) {

        JOptionPane.showMessageDialog(this,
                "Debe agregar al menos un mueble.");

        return;
    }

    try {

        LocalDate fechaEntrega = LocalDate.parse(
                jtfFechaEntrega.getText().trim()
        );

        if (fechaEntrega.isBefore(LocalDate.now())) {

            JOptionPane.showMessageDialog(this,
                    "La fecha de entrega no puede ser anterior a hoy.");

            return;
        }

        Cliente cliente = clientes.get(indice);

        Pedido pedido = new Pedido();

        pedido.setIdCliente(cliente.getIdCliente());

        pedido.setFecha(LocalDateTime.now());

        pedido.setFechaEntrega(fechaEntrega);

        pedido.setEstado("PENDIENTE");

        pedido.setObservaciones(jtfText.getText().trim());

        pedido.setDetalles(new ArrayList<>(detalles));

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "Desea finalizar el pedido por "
                + jlbTotal.getText() + "?",
                "Confirmar pedido",
                JOptionPane.YES_NO_OPTION
        );

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        boolean resultado;

        if (modoEdicion) {

            pedido.setIdPedido(idPedidoEditar);

            resultado = controlador.actualizarPedido(pedido);

        } else {

            resultado = controlador.registrarPedido(pedido);
        }

        if (resultado) {

            JOptionPane.showMessageDialog(this,
                    modoEdicion
                    ? "Pedido actualizado correctamente."
                    : "Pedido registrado correctamente.");

            if (modoEdicion) {

                dispose();

            } else {

                limpiarPedido();
            }
        }
    } catch (DateTimeParseException e) {

        JOptionPane.showMessageDialog(this,
                "Ingrese la fecha en formato AAAA-MM-DD.");

    } catch (IllegalArgumentException e) {

        JOptionPane.showMessageDialog(this,
                e.getMessage());

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(this,
                "Error al registrar pedido:\n" + e.getMessage());

        e.printStackTrace();
        }
    }//GEN-LAST:event_jbnFinishActionPerformed

    private void jbnRemoveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnRemoveActionPerformed
         int fila = jTable1.getSelectedRow();

    if (fila == -1) {

        JOptionPane.showMessageDialog(this,
                "Seleccione un producto del pedido.");

        return;
    }

    int indice = jTable1.convertRowIndexToModel(fila);

    detalles.remove(indice);

    actualizarTabla();
    }//GEN-LAST:event_jbnRemoveActionPerformed

    
    
    private void cargarClientes() {

    try {

        clientes = controlador.listarClientesActivos();

        jcbName1.removeAllItems();

        for (Cliente cliente : clientes) {

            jcbName1.addItem(
                    cliente.getIdCliente() + " - "
                    + cliente.getNombre()
            );
        }

        jcbName1.setSelectedIndex(-1);

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(this,
                "Error al cargar clientes: " + e.getMessage());
        }
    }
    
    private void cargarMuebles() {

    try {

        muebles = controlador.listarMueblesActivos();

        jcbProducts1.removeAllItems();

        for (Mueble mueble : muebles) {

            jcbProducts1.addItem(
                    mueble.getIdMueble() + " - "
                    + mueble.getNombre() + " - $"
                    + mueble.getPrecio()
            );
        }

        jcbProducts1.setSelectedIndex(-1);

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(this,
                "Error al cargar muebles: " + e.getMessage());
        }
    }
    
    private void configurarCantidad() {

    jsbAmount1.setValues(1, 1, 1, 101);

    jsbAmount1.setUnitIncrement(1);
    jsbAmount1.setBlockIncrement(5);

    jLabel11.setText("Cantidad: 1");

    jsbAmount1.addAdjustmentListener(e -> {

        jLabel11.setText(
                "Cantidad: " + jsbAmount1.getValue()
            );
        });
    }
    
    
    private void actualizarTabla() {

    DefaultTableModel modelo =
            (DefaultTableModel) jTable1.getModel();

    modelo.setRowCount(0);

    BigDecimal total = BigDecimal.ZERO;

    for (DetallePedido detalle : detalles) {

        BigDecimal subtotal = detalle.calcularSubtotal();

        modelo.addRow(new Object[] {

            detalle.getMueble().getNombre(),
            detalle.getCantidad(),
            subtotal

        });

        total = total.add(subtotal);
    }

    jlbTotal.setText("$" + total.toPlainString());
    }
    
    private void limpiarPedido() {

    detalles.clear();

    jcbName1.setSelectedIndex(-1);
    jcbProducts1.setSelectedIndex(-1);

    jsbAmount1.setValue(1);

    jtfText.setText("");

    jtfFechaEntrega.setText(
            LocalDate.now().plusDays(7).toString()
    );

    actualizarTabla();

    jcbName1.requestFocusInWindow();
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JButton jbnAddOrder1;
    private javax.swing.JButton jbnCancel;
    private javax.swing.JButton jbnFinish;
    private javax.swing.JButton jbnNewClient1;
    private javax.swing.JButton jbnRemove;
    private javax.swing.JComboBox<String> jcbName1;
    private javax.swing.JComboBox<String> jcbProducts1;
    private javax.swing.JLabel jlbTotal;
    private javax.swing.JScrollBar jsbAmount1;
    private javax.swing.JLabel jtfFechaEntrega;
    private javax.swing.JTextField jtfText;
    // End of variables declaration//GEN-END:variables
}
