package vista;

import controlador.MuebleControlador;
import modelo.Mueble;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.awt.Color;
import java.awt.event.KeyEvent;

import java.util.ArrayList;
import java.util.regex.Pattern;
import javax.swing.JComboBox;
import javax.swing.RowFilter;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import javax.swing.table.DefaultTableCellRenderer;

import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import javax.swing.plaf.basic.BasicTabbedPaneUI;
import javax.swing.plaf.basic.BasicScrollBarUI;
import static vista.EstiloUI.BLANCO;
import static vista.EstiloUI.BORDE;
import static vista.EstiloUI.CARBON;
import static vista.EstiloUI.CIAN;
import static vista.EstiloUI.GRIS;
import static vista.EstiloUI.PIZARRA;
import static vista.EstiloUI.ROJO;
import static vista.EstiloUI.TURQUESA;
import static vista.EstiloUI.VERDE;

public class VentanaRegistroMueble extends javax.swing.JInternalFrame {

    private final MuebleControlador controlador = new MuebleControlador();
    private final Color COLOR_NORMAL = PIZARRA;
    private final Color COLOR_VALIDO = Color.decode("#203D32");
    private final Color COLOR_ERROR = Color.decode("#492B33");
    private final Color COLOR_BOTON = CIAN;
    
    private boolean modoEdicion = false;
    private int idMuebleEditar = -1;
        
    public VentanaRegistroMueble() {
          initComponents();

    limpiarCampos();

    jTable1.setDefaultEditor(Object.class, null);

    jTable1.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
    );

    cargarMuebles();

    jbnDisable.setText("Cambiar estado");
    jbnDisable.setEnabled(false);

    jTable1.getSelectionModel().addListSelectionListener(e -> {

        if (e.getValueIsAdjusting()) {
            return;
        }

        int fila = jTable1.getSelectedRow();

        if (fila == -1) {

            jbnDisable.setText("Cambiar estado");
            estiloEstado(GRIS);
            jbnDisable.setEnabled(false);

            return;
        }

        jbnDisable.setEnabled(true);

        String estado = jTable1.getValueAt(fila, 4).toString();

        if (estado.equals("Activo")) {

            jbnDisable.setText("Desactivar");
            estiloEstado(ROJO);

        } else {

            jbnDisable.setText("Activar");
            estiloEstado(VERDE);
        }
        });
        configurarEstilos();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jtfName = new javax.swing.JTextField();
        jtfPrice = new javax.swing.JTextField();
        jtfDescription = new javax.swing.JTextField();
        jbnClean = new javax.swing.JButton();
        jbnRegister = new javax.swing.JButton();
        jtfCategory = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jbnSearch = new javax.swing.JButton();
        jbnUpdate = new javax.swing.JButton();
        jbnDisable = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Registra un nuevo mueble");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Nombre del mueble:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Categoria:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Precio de venta:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Descripcion:");

        jtfName.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jtfName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtfNameKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jtfNameKeyTyped(evt);
            }
        });

        jtfPrice.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jtfPrice.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtfPriceKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jtfPriceKeyTyped(evt);
            }
        });

        jtfDescription.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jtfDescription.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtfDescriptionKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jtfDescriptionKeyTyped(evt);
            }
        });

        jbnClean.setBackground(new java.awt.Color(0, 0, 0));
        jbnClean.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jbnClean.setForeground(new java.awt.Color(255, 255, 255));
        jbnClean.setText("Limpiar");
        jbnClean.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnCleanActionPerformed(evt);
            }
        });

        jbnRegister.setBackground(new java.awt.Color(0, 0, 0));
        jbnRegister.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jbnRegister.setForeground(new java.awt.Color(255, 255, 255));
        jbnRegister.setText("Registrar mueble");
        jbnRegister.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnRegisterActionPerformed(evt);
            }
        });
        jbnRegister.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jbnRegisterKeyPressed(evt);
            }
        });

        jtfCategory.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jtfCategory.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtfCategoryKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jtfCategoryKeyTyped(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jtfDescription)
                    .addComponent(jtfName, javax.swing.GroupLayout.PREFERRED_SIZE, 408, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jtfCategory, javax.swing.GroupLayout.PREFERRED_SIZE, 408, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(45, 45, 45)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(jtfPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 355, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jbnClean, javax.swing.GroupLayout.PREFERRED_SIZE, 412, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jbnRegister, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(2, 2, 2))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jtfName, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jtfPrice, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                    .addComponent(jtfCategory))
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jtfDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jbnClean, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jbnRegister, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(138, Short.MAX_VALUE))
        );

        jScrollPane1.setViewportView(jPanel2);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1024, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 580, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Registrar", jPanel1);

        jPanel3.setBackground(new java.awt.Color(204, 204, 204));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Catalogo de muebles");

        jbnSearch.setBackground(new java.awt.Color(0, 0, 0));
        jbnSearch.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jbnSearch.setForeground(new java.awt.Color(255, 255, 255));
        jbnSearch.setText("Buscar");
        jbnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnSearchActionPerformed(evt);
            }
        });

        jbnUpdate.setBackground(new java.awt.Color(0, 0, 0));
        jbnUpdate.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jbnUpdate.setForeground(new java.awt.Color(255, 255, 255));
        jbnUpdate.setText("Actualizar");
        jbnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnUpdateActionPerformed(evt);
            }
        });

        jbnDisable.setBackground(new java.awt.Color(0, 0, 0));
        jbnDisable.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jbnDisable.setForeground(new java.awt.Color(255, 255, 255));
        jbnDisable.setText("Cambiar estado");
        jbnDisable.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnDisableActionPerformed(evt);
            }
        });

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Id", "Mueble", "Categoria", "Precio", "Estado"
            }
        ));
        jScrollPane2.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGap(0, 34, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                            .addComponent(jbnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(113, 113, 113)
                            .addComponent(jbnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jbnDisable))
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 811, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(27, 27, 27))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel6)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 318, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jbnSearch)
                    .addComponent(jbnUpdate)
                    .addComponent(jbnDisable))
                .addGap(34, 34, 34))
        );

        jTabbedPane1.addTab("Catalogo", jPanel3);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 872, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 501, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jbnRegisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnRegisterActionPerformed
         if (!jtfPrice.getText().trim()
            .matches("[0-9]{1,8}(\\.[0-9]{1,2})?")) {

        jtfPrice.setBackground(COLOR_ERROR);

        JOptionPane.showMessageDialog(this,
                "Ingrese un precio valido.");

        jtfPrice.requestFocusInWindow();

        return;
    }

    try {

        Mueble mueble = new Mueble();

        mueble.setNombre(jtfName.getText().trim());
        mueble.setCategoria(jtfCategory.getText().trim());
        mueble.setDescripcion(jtfDescription.getText().trim());

        mueble.setPrecio(
                Double.parseDouble(jtfPrice.getText().trim())
        );

        boolean resultado;

        if (modoEdicion) {

            mueble.setIdMueble(idMuebleEditar);

            resultado = controlador.actualizarMueble(mueble);

        } else {

            mueble.setActive(true);

            resultado = controlador.registrarMueble(mueble);
        }

        if (resultado) {

            JOptionPane.showMessageDialog(this,
                    modoEdicion
                    ? "Mueble actualizado correctamente"
                    : "Mueble registrado correctamente");

            boolean estabaEditando = modoEdicion;

            limpiarCampos();

            jTable1.setRowSorter(null);

            cargarMuebles();

            if (estabaEditando) {

                jTabbedPane1.setSelectedIndex(1);
            }

        } else {

            JOptionPane.showMessageDialog(this,
                    "No se pudo completar la operacion o no hubo cambios.");
        }

    } catch (IllegalArgumentException e) {

        JOptionPane.showMessageDialog(this,
                e.getMessage(),
                "Datos invalidos",
                JOptionPane.WARNING_MESSAGE);

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(this,
                "Error en la BD:\n" + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);

        System.err.println(e.getMessage());
        }
    }//GEN-LAST:event_jbnRegisterActionPerformed

    private void jbnCleanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnCleanActionPerformed
         if (modoEdicion) {

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "Desea cancelar la actualizacion?",
                "Cancelar edicion",
                JOptionPane.YES_NO_OPTION
        );

        if (respuesta == JOptionPane.YES_OPTION) {

            limpiarCampos();

            jTabbedPane1.setSelectedIndex(1);
        }

    } else {

        limpiarCampos();
        }
    }//GEN-LAST:event_jbnCleanActionPerformed

    private void jtfNameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfNameKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        String nombre = jtfName.getText().trim();

        if (nombre.length() < 3 || nombre.length() > 100
                || !nombre.matches("[\\p{L}\\p{N} .'-]+")) {

            jtfName.setBackground(COLOR_ERROR);

            JOptionPane.showMessageDialog(this,
                    "El nombre debe tener entre 3 y 100 caracteres validos.");

        } else {

            jtfName.setBackground(COLOR_VALIDO);
            jtfCategory.requestFocusInWindow();
            }
        }
    }//GEN-LAST:event_jtfNameKeyPressed

    private void jtfNameKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfNameKeyTyped
    char c = evt.getKeyChar();

    if (Character.isISOControl(c)) {
        return;
    }

    if (!Character.isLetterOrDigit(c)
            && " .-'".indexOf(c) == -1) {

        evt.consume();
        return;
    }

    if (jtfName.getText().length()
            - (jtfName.getSelectionEnd()
            - jtfName.getSelectionStart()) >= 100) {

        evt.consume();
        }
    }//GEN-LAST:event_jtfNameKeyTyped

    private void jtfCategoryKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfCategoryKeyPressed
          if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        String categoria = jtfCategory.getText().trim();

        if (categoria.length() < 3
                || categoria.length() > 50
                || !categoria.matches("[\\p{L} ]+")) {

            jtfCategory.setBackground(COLOR_ERROR);

            JOptionPane.showMessageDialog(this,
                    "La categoria debe tener entre 3 y 50 caracteres y solo letras.");

        } else {

            jtfCategory.setBackground(COLOR_VALIDO);
            jtfPrice.requestFocusInWindow();
            }
        }
    }//GEN-LAST:event_jtfCategoryKeyPressed

    private void jtfCategoryKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfCategoryKeyTyped
    char c = evt.getKeyChar();

    if (Character.isISOControl(c)) {
        return;
    }

    if (!Character.isLetter(c) && c != ' ') {

        evt.consume();
    }

    if (jtfCategory.getText().length()
            - (jtfCategory.getSelectionEnd()
            - jtfCategory.getSelectionStart()) >= 50) {

        evt.consume();
        }
    }//GEN-LAST:event_jtfCategoryKeyTyped

    private void jtfPriceKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfPriceKeyPressed
           if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        String precio = jtfPrice.getText().trim();

        if (!precio.matches("[0-9]{1,8}(\\.[0-9]{1,2})?")) {

            jtfPrice.setBackground(COLOR_ERROR);

            JOptionPane.showMessageDialog(this,
                    "Ingrese un precio valido, con maximo dos decimales.");

        } else {

            jtfPrice.setBackground(COLOR_VALIDO);
            jtfDescription.requestFocusInWindow();
            }
        }
    }//GEN-LAST:event_jtfPriceKeyPressed

    private void jtfPriceKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfPriceKeyTyped
            char c = evt.getKeyChar();

    if (Character.isISOControl(c)) {
        return;
    }

    String texto = jtfPrice.getText();

    String nuevoTexto =
            texto.substring(0, jtfPrice.getSelectionStart())
            + c
            + texto.substring(jtfPrice.getSelectionEnd());

    if (!nuevoTexto.matches("[0-9]{0,8}(\\.[0-9]{0,2})?")) {

        evt.consume();
        }
    }//GEN-LAST:event_jtfPriceKeyTyped

    private void jtfDescriptionKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfDescriptionKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        String descripcion = jtfDescription.getText().trim();

        if (descripcion.length() > 200) {

            jtfDescription.setBackground(COLOR_ERROR);

            JOptionPane.showMessageDialog(this,
                    "La descripcion no puede superar los 200 caracteres.");

        } else {

            jtfDescription.setBackground(COLOR_VALIDO);

            jbnRegister.setBackground(COLOR_BOTON);
            jbnRegister.requestFocusInWindow();
        }
    }
    }//GEN-LAST:event_jtfDescriptionKeyPressed

    private void jtfDescriptionKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfDescriptionKeyTyped
        
    if (Character.isISOControl(evt.getKeyChar())) {
        return;
    }

    if (jtfDescription.getText().length()
            - (jtfDescription.getSelectionEnd()
            - jtfDescription.getSelectionStart()) >= 200) {

        evt.consume();
    }
    }//GEN-LAST:event_jtfDescriptionKeyTyped

    private void jbnRegisterKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jbnRegisterKeyPressed
           if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        jbnRegister.doClick();
        }
    }//GEN-LAST:event_jbnRegisterKeyPressed

    private void jbnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnSearchActionPerformed
          String nombre = JOptionPane.showInputDialog(
            this,
            "Ingrese el nombre del mueble:"
    );

    if (nombre == null) {
        return;
    }

    DefaultTableModel modelo =
            (DefaultTableModel) jTable1.getModel();

    TableRowSorter<DefaultTableModel> sorter =
            new TableRowSorter<>(modelo);

    jTable1.setRowSorter(sorter);

    sorter.setRowFilter(
            RowFilter.regexFilter(
                    "(?iu)" + Pattern.quote(nombre.trim()), 1
            )
    );

    if (jTable1.getRowCount() == 0) {

        JOptionPane.showMessageDialog(this,
                "No se encontraron muebles.");
        }
    }//GEN-LAST:event_jbnSearchActionPerformed

    private void jbnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnUpdateActionPerformed
           try {

        ArrayList<Mueble> lista = controlador.listarMuebles();

        if (lista.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "No hay muebles registrados.");

            return;
        }

        JComboBox<String> combo = new JComboBox<>();

        for (Mueble mueble : lista) {

            combo.addItem(
                    mueble.getIdMueble() + " - "
                    + mueble.getNombre()
            );
        }

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                combo,
                "Seleccione el mueble a actualizar",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (respuesta == JOptionPane.OK_OPTION) {

            Mueble mueble = lista.get(combo.getSelectedIndex());

            limpiarCampos();

            modoEdicion = true;
            idMuebleEditar = mueble.getIdMueble();

            jtfName.setText(mueble.getNombre());
            jtfCategory.setText(mueble.getCategoria());

            jtfPrice.setText(
                    String.format(java.util.Locale.US,
                            "%.2f", mueble.getPrecio())
            );

            jtfDescription.setText(mueble.getDescripcion());

            jLabel1.setText(
                    "Actualizar mueble #" + idMuebleEditar
            );

            jbnRegister.setText("Guardar cambios");
            jbnClean.setText("Cancelar edicion");

            jTabbedPane1.setTitleAt(0, "Actualizar");
            jTabbedPane1.setSelectedIndex(0);
            jTabbedPane1.setEnabledAt(1, false);

            jtfName.requestFocusInWindow();
        }

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(this,
                "Error al consultar los muebles.");

        System.err.println(e.getMessage());
        }
    }//GEN-LAST:event_jbnUpdateActionPerformed

    private void jbnDisableActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnDisableActionPerformed
        int fila = jTable1.getSelectedRow();

    if (fila == -1) {

        JOptionPane.showMessageDialog(this,
                "Seleccione un mueble de la tabla.");

        return;
    }

    int id = Integer.parseInt(
            jTable1.getValueAt(fila, 0).toString()
    );

    String nombre = jTable1.getValueAt(fila, 1).toString();

    String estado = jTable1.getValueAt(fila, 4).toString();

    boolean activo = estado.equals("Activo");

    String accion = activo ? "desactivar" : "activar";

    int respuesta = JOptionPane.showConfirmDialog(
            this,
            "Desea " + accion + " el mueble " + nombre + "?",
            "Confirmar cambio de estado",
            JOptionPane.YES_NO_OPTION
    );

    if (respuesta == JOptionPane.YES_OPTION) {

        try {

            if (controlador.cambiarEstadoMueble(id)) {

                JOptionPane.showMessageDialog(this,
                        activo
                        ? "Mueble desactivado correctamente"
                        : "Mueble activado correctamente");

                cargarMuebles();

            } else {

                JOptionPane.showMessageDialog(this,
                        "No se pudo cambiar el estado del mueble.");
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(this,
                    "Error al cambiar el estado del mueble.");

            System.err.println(e.getMessage());
            }
        }
    }//GEN-LAST:event_jbnDisableActionPerformed
    
    private void limpiarCampos() {

    modoEdicion = false;
    idMuebleEditar = -1;

    jtfName.setText("");
    jtfCategory.setText("");
    jtfPrice.setText("");
    jtfDescription.setText("");

    jtfName.setBackground(COLOR_NORMAL);
    jtfCategory.setBackground(COLOR_NORMAL);
    jtfPrice.setBackground(COLOR_NORMAL);
    jtfDescription.setBackground(COLOR_NORMAL);

    jbnRegister.setBackground(Color.BLACK);
    jbnRegister.setText("Registrar mueble");

    jbnClean.setText("Limpiar");

    jLabel1.setText("Registra un nuevo mueble");

    jTabbedPane1.setTitleAt(0, "Registrar");
    jTabbedPane1.setEnabledAt(1, true);

    jtfName.requestFocusInWindow();
    }
 
    private void cargarMuebles() {

    try {

        ArrayList<Mueble> lista = controlador.listarMuebles();

        DefaultTableModel modelo =
                (DefaultTableModel) jTable1.getModel();

        modelo.setRowCount(0);

        for (Mueble mueble : lista) {

            modelo.addRow(new Object[] {

                mueble.getIdMueble(),
                mueble.getNombre(),
                mueble.getCategoria(),
                mueble.getPrecio(),
                mueble.isActive() ? "Activo" : "Inactivo"

            });
        }

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(this,
                "Error al cargar los muebles.",
                "Error",
                JOptionPane.ERROR_MESSAGE);

        System.err.println(e.getMessage());
        }
    }
    
    private void configurarEstilos() {

    setTitle("Gestión de muebles");

    setClosable(true);
    setMaximizable(false);
    setIconifiable(false);

    setBackground(CARBON);

    setBorder(new LineBorder(CIAN, 1));

    // PANELES

    jPanel1.setBackground(CARBON);
    jPanel2.setBackground(CARBON);
    jPanel3.setBackground(CARBON);

    getContentPane().setBackground(CARBON);

    // TITULOS

    JLabel[] titulos = {
        jLabel1, jLabel6
    };

    for (JLabel titulo : titulos) {

        titulo.setForeground(BLANCO);

        titulo.setFont(
                new Font("Segoe UI", Font.BOLD, 26)
        );
    }

    jLabel6.setText("Catálogo de muebles");

    // ETIQUETAS

    JLabel[] etiquetas = {
        jLabel2, jLabel3, jLabel4, jLabel5
    };

    for (JLabel etiqueta : etiquetas) {

        etiqueta.setForeground(CIAN);

        etiqueta.setFont(
                new Font("Segoe UI", Font.BOLD, 16)
        );
    }

    jLabel3.setText("Categoría:");
    jLabel5.setText("Descripción:");

    // CAMPOS DE TEXTO

    estilizarCampo(jtfName);
    estilizarCampo(jtfCategory);
    estilizarCampo(jtfPrice);
    estilizarCampo(jtfDescription);

    // BOTONES

    estilizarBoton(jbnRegister, CIAN, CARBON);
    estilizarBoton(jbnClean, PIZARRA, CIAN);

    estilizarBoton(jbnSearch, PIZARRA, CIAN);
    estilizarBoton(jbnUpdate, CIAN, CARBON);
    estilizarBoton(jbnDisable, PIZARRA, ROJO);

    jbnRegister.setIcon(
            EstiloUI.icono("muebles", 18)
    );

    jbnRegister.setIconTextGap(8);

    // SCROLLPANES

    jScrollPane1.setBorder(null);

    jScrollPane1.getViewport()
            .setBackground(CARBON);

    jScrollPane2.setBorder(
            new LineBorder(BORDE, 1)
    );

    jScrollPane2.getViewport()
            .setBackground(PIZARRA);

    estilizarScrollBar(
            jScrollPane1.getVerticalScrollBar()
    );

    estilizarScrollBar(
            jScrollPane2.getVerticalScrollBar()
    );

    estilizarScrollBar(
            jScrollPane2.getHorizontalScrollBar()
    );

    // TABLA Y PESTANAS

    configurarEstiloTabla();
    configurarPestanas();
    configurarBarraSuperior();

    // Ajustar el contenedor del formulario

    jPanel1.setLayout(new BorderLayout());
    jPanel1.add(jScrollPane1, BorderLayout.CENTER);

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

    // TITULO

    JLabel titulo = new JLabel(getTitle());

    titulo.setIcon(EstiloUI.icono("muebles", 20));
    titulo.setIconTextGap(10);

    titulo.setForeground(BLANCO);

    titulo.setFont(
            new Font("Segoe UI", Font.BOLD, 15)
    );

    barra.add(titulo, BorderLayout.WEST);

    addPropertyChangeListener("title", e -> {
        titulo.setText(getTitle());
    });

    // CERRAR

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
    principal.add(jTabbedPane1, BorderLayout.CENTER);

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
    
    
    private void configurarPestanas() {

    jTabbedPane1.setUI(new BasicTabbedPaneUI() {

        @Override
        protected void installDefaults() {

            super.installDefaults();

            tabInsets = new Insets(10, 20, 10, 20);

            selectedTabPadInsets =
                    new Insets(0, 0, 0, 0);

            contentBorderInsets =
                    new Insets(0, 0, 0, 0);
        }

        @Override
        protected void paintTabBackground(
                Graphics g, int tabPlacement,
                int tabIndex, int x, int y,
                int w, int h, boolean seleccionado) {

            g.setColor(seleccionado ? CARBON : PIZARRA);

            g.fillRect(x, y, w, h);

            if (seleccionado) {

                g.setColor(CIAN);

                g.fillRect(x, y + h - 2, w, 2);
            }
        }

        @Override
        protected void paintTabBorder(
                Graphics g, int tabPlacement,
                int tabIndex, int x, int y,
                int w, int h, boolean seleccionado) {
        }

        @Override
        protected void paintContentBorder(
                Graphics g, int tabPlacement,
                int selectedIndex) {
        }

        @Override
        protected void paintFocusIndicator(
                Graphics g, int tabPlacement,
                Rectangle[] rects, int tabIndex,
                Rectangle iconRect, Rectangle textRect,
                boolean seleccionado) {
        }
    });

    jTabbedPane1.setBackground(PIZARRA);
    jTabbedPane1.setForeground(GRIS);

    jTabbedPane1.setFont(
            new Font("Segoe UI", Font.BOLD, 14)
    );

    jTabbedPane1.setTitleAt(1, "Catálogo");

    jTabbedPane1.addChangeListener(e -> {

        for (int i = 0; i < jTabbedPane1.getTabCount(); i++) {

            jTabbedPane1.setForegroundAt(
                    i,
                    i == jTabbedPane1.getSelectedIndex()
                            ? CIAN : GRIS
            );
        }
    });

    for (int i = 0; i < jTabbedPane1.getTabCount(); i++) {

        jTabbedPane1.setForegroundAt(
                i,
                i == jTabbedPane1.getSelectedIndex()
                        ? CIAN : GRIS
            );
        }
    }
    
    private void estilizarCampo(JTextField campo) {

    campo.setBackground(COLOR_NORMAL);
    campo.setForeground(BLANCO);

    campo.setCaretColor(CIAN);

    campo.setSelectionColor(TURQUESA);
    campo.setSelectedTextColor(BLANCO);

    campo.setFont(
            new Font("Segoe UI", Font.PLAIN, 16)
    );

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

            Color color = BORDE;

            if (campo.getBackground().equals(COLOR_VALIDO)) {

                color = VERDE;

            } else if (
                    campo.getBackground().equals(COLOR_ERROR)) {

                color = ROJO;
            }

            campo.setBorder(
                    BorderFactory.createCompoundBorder(
                            new LineBorder(color, 1),
                            new EmptyBorder(6, 12, 6, 12)
                    )
                );
            }
        });
    }
    
    private void estilizarBoton(
        JButton boton, Color fondo, Color texto) {

    boton.setUI(new BasicButtonUI() {

        @Override
        protected void paintText(
                Graphics g, AbstractButton b,
                Rectangle rect, String textoBoton) {

            if (b.isEnabled()) {

                super.paintText(g, b, rect, textoBoton);

            } else {

                g.setColor(Color.decode("#89929F"));

                FontMetrics fm = g.getFontMetrics();

                g.drawString(
                        textoBoton,
                        rect.x,
                        rect.y + fm.getAscent()
                );
            }
        }
    });

    boton.setFont(
            new Font("Segoe UI", Font.BOLD, 15)
    );

    boton.setBackground(fondo);
    boton.setForeground(texto);

    boton.setOpaque(true);
    boton.setContentAreaFilled(true);
    boton.setFocusPainted(false);

    boton.setBorder(
            BorderFactory.createCompoundBorder(
                    new LineBorder(
                            fondo.equals(CIAN) ? CIAN : texto,
                            1
                    ),
                    new EmptyBorder(6, 14, 6, 14)
            )
    );

    boton.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
    );

    boton.addMouseListener(new MouseAdapter() {

        private Color fondoAnterior;
        private Color textoAnterior;

        @Override
        public void mouseEntered(MouseEvent e) {

            if (!boton.isEnabled()) {
                return;
            }

            fondoAnterior = boton.getBackground();
            textoAnterior = boton.getForeground();

            boton.setBackground(
                    textoAnterior.equals(ROJO)
                    ? ROJO.darker()
                    : TURQUESA
            );

            boton.setForeground(BLANCO);
        }

        @Override
        public void mouseExited(MouseEvent e) {

            if (fondoAnterior != null) {

                boton.setBackground(fondoAnterior);
                boton.setForeground(textoAnterior);

                fondoAnterior = null;
                textoAnterior = null;
                }
            }
        });
    }
    
    private void estiloEstado(Color color) {

    jbnDisable.setBackground(PIZARRA);
    jbnDisable.setForeground(color);

    jbnDisable.setBorder(
            BorderFactory.createCompoundBorder(
                    new LineBorder(color, 1),
                    new EmptyBorder(6, 14, 6, 14)
            )
    );

    jbnDisable.repaint();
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

            setFont(
                    new Font("Segoe UI", Font.PLAIN, 15)
            );

            setBorder(
                    new EmptyBorder(0, 12, 0, 12)
            );

            switch (tabla.convertColumnIndexToModel(columna)) {

                case 0:

                    setHorizontalAlignment(CENTER);
                    break;

                case 1:
                case 2:

                    setHorizontalAlignment(LEFT);
                    break;

                case 3:

                    setHorizontalAlignment(RIGHT);

                    if (value instanceof Number) {

                        setText(
                            java.text.NumberFormat
                                .getCurrencyInstance(
                                    java.util.Locale
                                        .forLanguageTag("es-MX")
                                ).format(value)
                        );
                    }

                    break;

                case 4:

                    setHorizontalAlignment(CENTER);

                    setFont(
                        new Font("Segoe UI", Font.BOLD, 14)
                    );

                    if ("Activo".equals(value)) {

                        setForeground(VERDE);

                    } else if ("Inactivo".equals(value)) {

                        setForeground(ROJO);
                    }

                    break;
            }

            return this;
        }
    };

    for (int i = 0; i < jTable1.getColumnCount(); i++) {

        jTable1.getColumnModel()
                .getColumn(i)
                .setCellRenderer(renderer);
        }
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
        protected JButton createDecreaseButton(int orientacion) {

            return botonVacio();
        }

        @Override
        protected JButton createIncreaseButton(int orientacion) {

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
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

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

    barra.setPreferredSize(
            barra.getOrientation() == JScrollBar.VERTICAL
            ? new Dimension(9, 0)
            : new Dimension(0, 9)
        );
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JButton jbnClean;
    private javax.swing.JButton jbnDisable;
    private javax.swing.JButton jbnRegister;
    private javax.swing.JButton jbnSearch;
    private javax.swing.JButton jbnUpdate;
    private javax.swing.JTextField jtfCategory;
    private javax.swing.JTextField jtfDescription;
    private javax.swing.JTextField jtfName;
    private javax.swing.JTextField jtfPrice;
    // End of variables declaration//GEN-END:variables
}
