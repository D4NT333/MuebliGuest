package vista;

import controlador.ProduccionControlador;
import modelo.OrdenProduccion;

import java.awt.Color;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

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
    jbnUpdate.setBackground(Color.BLACK);

    cargandoDatos = false;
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
