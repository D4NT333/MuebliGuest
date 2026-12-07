package vista;

import controlador.ProvedorControlador;
import modelo.Proveedor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.awt.Color;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import javax.swing.RowFilter;
import javax.swing.table.TableRowSorter;
import java.util.regex.Pattern; 
import javax.swing.JComboBox;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.*;
import javax.swing.table.DefaultTableCellRenderer;

import static vista.EstiloUI.*;

public class VentanaRegistroProveedor extends javax.swing.JInternalFrame {
    
    private final ProvedorControlador controlador = new ProvedorControlador();
   private final Color COLOR_NORMAL = PIZARRA;
    private final Color COLOR_VALIDO = Color.decode("#203D32");
    private final Color COLOR_ERROR = Color.decode("#492B33");
    private final Color COLOR_BOTON = CIAN;

    private static final Color APAGADO = Color.decode("#89929F");
    private static final Color SELECCION = Color.decode("#344953");
    
    private boolean modoEdicion = false;
    private int idProveedorEditar = -1;

    public VentanaRegistroProveedor() {
        initComponents();

        jlbDate.setText(
        LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("dd/MM/yyyy")
        )
     );
        cargarProveedores();
        
        configurarEstilos();
        configurarEstiloEstado();
    }

  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jtfName = new javax.swing.JTextField();
        jtfContact = new javax.swing.JTextField();
        jtfPhone = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jtfEmail = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jtfAddress = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        jlbDate = new javax.swing.JLabel();
        jbnLimpiar = new javax.swing.JButton();
        jbnRegistrar = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jbnSearch = new javax.swing.JButton();
        jbnUpdate = new javax.swing.JButton();
        jbnDisable = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Registrar nuevo proveedor");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("Nombre de la empresa:");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("Persona de contacto:");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 0, 0));
        jLabel10.setText("Telefono:");

        jtfName.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jtfName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtfNameKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jtfNameKeyTyped(evt);
            }
        });

        jtfContact.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jtfContact.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtfContactKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jtfContactKeyTyped(evt);
            }
        });

        jtfPhone.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jtfPhone.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtfPhoneKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jtfPhoneKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jtfPhoneKeyTyped(evt);
            }
        });

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 0, 0));
        jLabel11.setText("Correo electronico:");

        jtfEmail.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jtfEmail.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtfEmailKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jtfEmailKeyTyped(evt);
            }
        });

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(0, 0, 0));
        jLabel12.setText("Direccion:");

        jtfAddress.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jtfAddress.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtfAddressKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jtfAddressKeyTyped(evt);
            }
        });

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(0, 0, 0));
        jLabel13.setText("Fecha de registro");

        jlbDate.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jlbDate.setForeground(new java.awt.Color(0, 0, 0));
        jlbDate.setText("Automatica");

        jbnLimpiar.setBackground(new java.awt.Color(0, 0, 0));
        jbnLimpiar.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jbnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        jbnLimpiar.setText("Limpiar");
        jbnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnLimpiarActionPerformed(evt);
            }
        });

        jbnRegistrar.setBackground(new java.awt.Color(0, 0, 0));
        jbnRegistrar.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jbnRegistrar.setForeground(new java.awt.Color(255, 255, 255));
        jbnRegistrar.setText("Registrar proveedor");
        jbnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnRegistrarActionPerformed(evt);
            }
        });
        jbnRegistrar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jbnRegistrarKeyPressed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8)
                    .addComponent(jtfName, javax.swing.GroupLayout.PREFERRED_SIZE, 857, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9)
                            .addComponent(jtfContact, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(39, 39, 39)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jtfPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 410, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel10)))
                    .addComponent(jLabel11)
                    .addComponent(jtfEmail)
                    .addComponent(jLabel12)
                    .addComponent(jtfAddress)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel13)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jlbDate))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jbnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 415, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jbnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 413, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(44, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel7)
                .addGap(18, 18, 18)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jtfName, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jtfContact, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jtfPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jtfEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jtfAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(jlbDate))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jbnLimpiar)
                    .addComponent(jbnRegistrar))
                .addContainerGap(46, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Registrar", jPanel1);

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Proveedores registrados");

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
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Id", "Empresa", "Contacto", "Estado"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 820, Short.MAX_VALUE)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jbnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 255, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(63, 63, 63)
                                .addComponent(jbnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jbnDisable, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(54, 54, 54))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 39, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 362, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jbnSearch)
                    .addComponent(jbnUpdate)
                    .addComponent(jbnDisable))
                .addGap(45, 45, 45))
        );

        jTabbedPane1.addTab("Registros", jPanel2);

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

    private void jbnRegistrarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jbnRegistrarKeyPressed
          if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        jbnRegistrar.doClick();
        }
    }//GEN-LAST:event_jbnRegistrarKeyPressed

    private void jbnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnRegistrarActionPerformed
    
    try {

        Proveedor proveedor = new Proveedor();

        proveedor.setNombre(jtfName.getText().trim());
        proveedor.setPersonaContacto(jtfContact.getText().trim());
        proveedor.setTelefono(jtfPhone.getText().trim());
        proveedor.setCorreo(jtfEmail.getText().trim());
        proveedor.setDireccion(jtfAddress.getText().trim());

        boolean resultado;

        if (modoEdicion) {

            proveedor.setIdProvedor(idProveedorEditar);

            resultado = controlador.actualizarProveedor(proveedor);

        } else {

            proveedor.setActivo(true);
            proveedor.setFechaRegistro(LocalDateTime.now());

            resultado = controlador.registrarProveedor(proveedor);
        }

        if (resultado) {

            JOptionPane.showMessageDialog(this,
                    modoEdicion
                    ? "Proveedor actualizado correctamente"
                    : "Proveedor registrado correctamente");

            boolean estabaEditando = modoEdicion;

            limpiarCampos();
            jTable1.setRowSorter(null);
            cargarProveedores();

            if (estabaEditando) {

                jTabbedPane1.setSelectedIndex(1);
            }

        } else {

            JOptionPane.showMessageDialog(this,
                    "No se pudo completar la operacion o no hubo cambios.");
        }

    } catch (IllegalArgumentException e) {

        JOptionPane.showMessageDialog(
                this,
                e.getMessage(),
                "Datos invalidos",
                JOptionPane.WARNING_MESSAGE
        );

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(
                this,
                "Error al guardar el proveedor en la BD",
                "Error",
                JOptionPane.ERROR_MESSAGE
        );

        System.err.println(e.getMessage());
        }
    }//GEN-LAST:event_jbnRegistrarActionPerformed

    private void jbnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnLimpiarActionPerformed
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
    }//GEN-LAST:event_jbnLimpiarActionPerformed

    private void jtfNameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfNameKeyPressed
            if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        String nombre = jtfName.getText().trim();

        if (nombre.length() < 3 || nombre.length() > 60
                || !nombre.matches("[\\p{L}0-9 .,'&()\\-]+")) {

            jtfName.setBackground(COLOR_ERROR);

            JOptionPane.showMessageDialog(this,
                    "El nombre de la empresa debe tener entre 3 y 60 caracteres validos.");

        } else {

            jtfName.setBackground(COLOR_VALIDO);
            jtfContact.requestFocusInWindow();
            }
        }
    }//GEN-LAST:event_jtfNameKeyPressed

    private void jtfNameKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfNameKeyTyped
           char c = evt.getKeyChar();

    if (Character.isISOControl(c)) {
        return;
    }

    if (!Character.isLetterOrDigit(c)
            && " .,'-&()".indexOf(c) == -1) {
        evt.consume();
        return;
    }

    if (jtfName.getText().length()
            - (jtfName.getSelectionEnd()
            - jtfName.getSelectionStart()) >= 60) {
        evt.consume();
        }
    }//GEN-LAST:event_jtfNameKeyTyped

    private void jtfContactKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfContactKeyPressed
          if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        String contacto = jtfContact.getText().trim();

        if (contacto.length() < 3
                || contacto.length() > 100
                || !contacto.matches("[\\p{L} '-]+")
                || !contacto.matches(".*\\p{L}.*")) {

            jtfContact.setBackground(COLOR_ERROR);

            JOptionPane.showMessageDialog(this,
                    "El nombre del contacto debe tener entre 3 y 100 caracteres y no contener numeros.");

        } else {

            jtfContact.setBackground(COLOR_VALIDO);
            jtfPhone.requestFocusInWindow();
            }
        }
    }//GEN-LAST:event_jtfContactKeyPressed

    private void jtfContactKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfContactKeyTyped
        
    char c = evt.getKeyChar();

    if (Character.isISOControl(c)) {
        return;
    }

    if (!Character.isLetter(c)
            && c != ' ' && c != '-' && c != '\'') {

        evt.consume();
    }

    if (jtfContact.getText().length()
            - (jtfContact.getSelectionEnd()
            - jtfContact.getSelectionStart()) >= 100) {

        evt.consume();
        }
    }//GEN-LAST:event_jtfContactKeyTyped

    private void jtfPhoneKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfPhoneKeyPressed
        
    if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        if (!jtfPhone.getText().matches("[0-9]{10}")) {

            jtfPhone.setBackground(COLOR_ERROR);

            JOptionPane.showMessageDialog(this,
                    "El telefono debe contener exactamente 10 numeros.");

        } else {

            jtfPhone.setBackground(COLOR_VALIDO);
            jtfEmail.requestFocusInWindow();
            }
        }
    }//GEN-LAST:event_jtfPhoneKeyPressed

    private void jtfPhoneKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfPhoneKeyReleased
        
    }//GEN-LAST:event_jtfPhoneKeyReleased

    private void jtfPhoneKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfPhoneKeyTyped
          char c = evt.getKeyChar();

    if (Character.isISOControl(c)) {
        return;
    }

    if (c < '0' || c > '9') {
        evt.consume();
    }

    if (jtfPhone.getText().length()
            - (jtfPhone.getSelectionEnd()
            - jtfPhone.getSelectionStart()) >= 10) {

        evt.consume();
        }
    }//GEN-LAST:event_jtfPhoneKeyTyped

    private void jtfEmailKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfEmailKeyPressed
        
    if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        String correo = jtfEmail.getText().trim();

        if (correo.length() > 100
                || !correo.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            jtfEmail.setBackground(COLOR_ERROR);

            JOptionPane.showMessageDialog(this,
                    "Ingresa un correo electronico valido.\n"
                    + "Ejemplo: ventas@empresa.com");

        } else {

            jtfEmail.setBackground(COLOR_VALIDO);
            jtfAddress.requestFocusInWindow();
            }
        }
    }//GEN-LAST:event_jtfEmailKeyPressed

    private void jtfEmailKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfEmailKeyTyped
        char c = evt.getKeyChar();

    if (Character.isISOControl(c)) {
        return;
    }

    if (Character.isWhitespace(c)) {
        evt.consume();
    }

    if (jtfEmail.getText().length()
            - (jtfEmail.getSelectionEnd()
            - jtfEmail.getSelectionStart()) >= 100) {

        evt.consume();
        }
    }//GEN-LAST:event_jtfEmailKeyTyped

    private void jtfAddressKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfAddressKeyPressed
          if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        String direccion = jtfAddress.getText().trim();

        if (direccion.length() < 5
                || direccion.length() > 200) {

            jtfAddress.setBackground(COLOR_ERROR);

            JOptionPane.showMessageDialog(this,
                    "La direccion debe contener entre 5 y 200 caracteres.");

        } else {

            jtfAddress.setBackground(COLOR_VALIDO);

            jbnRegistrar.setBackground(COLOR_BOTON);

            jbnRegistrar.requestFocusInWindow();
            }
        }
    }//GEN-LAST:event_jtfAddressKeyPressed

    private void jtfAddressKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfAddressKeyTyped
           if (Character.isISOControl(evt.getKeyChar())) {
        return;
    }

    if (jtfAddress.getText().length()
            - (jtfAddress.getSelectionEnd()
            - jtfAddress.getSelectionStart()) >= 200) {

        evt.consume();
        }
    }//GEN-LAST:event_jtfAddressKeyTyped

    private void jbnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnSearchActionPerformed
         String nombre = JOptionPane.showInputDialog(
            this,
            "Ingrese el nombre del proveedor:"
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
                    "(?i)" + Pattern.quote(nombre.trim()), 1
            )
    );

    if (jTable1.getRowCount() == 0) {

        JOptionPane.showMessageDialog(this,
                "No se encontraron proveedores.");
        }
    }//GEN-LAST:event_jbnSearchActionPerformed

    private void jbnDisableActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnDisableActionPerformed
         int fila = jTable1.getSelectedRow();

    if (fila == -1) {

        JOptionPane.showMessageDialog(this,
                "Seleccione un proveedor de la tabla.");

        return;
    }

    int id = Integer.parseInt(
            jTable1.getValueAt(fila, 0).toString()
    );

    String nombre = jTable1.getValueAt(fila, 1).toString();

    String estado = jTable1.getValueAt(fila, 3).toString();

    boolean activo = estado.equals("Activo");

    String accion = activo ? "desactivar" : "activar";

    int respuesta = JOptionPane.showConfirmDialog(
            this,
            "Desea " + accion + " a " + nombre + "?",
            "Confirmar cambio de estado",
            JOptionPane.YES_NO_OPTION
    );

    if (respuesta == JOptionPane.YES_OPTION) {

        try {

            if (controlador.cambiarEstadoProveedor(id)) {

                JOptionPane.showMessageDialog(this,
                        activo
                        ? "Proveedor desactivado correctamente"
                        : "Proveedor activado correctamente");

                cargarProveedores();

            } else {

                JOptionPane.showMessageDialog(this,
                        "No se pudo cambiar el estado.");

            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(this,
                    "Error al cambiar el estado del proveedor");

            System.err.println(e.getMessage());
                }
        }
    }//GEN-LAST:event_jbnDisableActionPerformed

    private void jbnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnUpdateActionPerformed
           try {

        ArrayList<Proveedor> lista = controlador.listarProveedores();

        if (lista.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "No hay proveedores registrados.");

            return;
        }

        JComboBox<String> combo = new JComboBox<>();
        estilizarCombo(combo);

        for (Proveedor proveedor : lista) {

            combo.addItem(
                    proveedor.getIdProvedor() + " - "
                    + proveedor.getNombre()
            );
        }

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                combo,
                "Seleccione el proveedor a actualizar",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (respuesta == JOptionPane.OK_OPTION) {

            Proveedor proveedor =
                    lista.get(combo.getSelectedIndex());

            limpiarCampos();

            modoEdicion = true;
            idProveedorEditar = proveedor.getIdProvedor();

            jtfName.setText(proveedor.getNombre());
            jtfContact.setText(proveedor.getPersonaContacto());
            jtfPhone.setText(proveedor.getTelefono());
            jtfEmail.setText(proveedor.getCorreo());
            jtfAddress.setText(proveedor.getDireccion());

            if (proveedor.getFechaRegistro() != null) {

                jlbDate.setText(
                    proveedor.getFechaRegistro().format(
                        DateTimeFormatter.ofPattern("dd/MM/yyyy")
                    )
                );
            } else {
                jlbDate.setText("Sin fecha");
            }

            jLabel7.setText("Actualizar proveedor #" + idProveedorEditar);

            jbnRegistrar.setText("Guardar cambios");
            jbnLimpiar.setText("Cancelar edicion");

            jTabbedPane1.setTitleAt(0, "Actualizar");
            jTabbedPane1.setSelectedIndex(0);
            jTabbedPane1.setEnabledAt(1, false);

            jtfName.requestFocusInWindow();
        }

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(this,
                "Error al consultar los proveedores.");

        System.err.println(e.getMessage());
        }
    }//GEN-LAST:event_jbnUpdateActionPerformed

    
    private void cargarProveedores() {

    try {

        ArrayList<Proveedor> lista =
                controlador.listarProveedores();

        DefaultTableModel modelo =
                (DefaultTableModel) jTable1.getModel();

        modelo.setRowCount(0);

        for (Proveedor proveedor : lista) {

            modelo.addRow(new Object[] {

                proveedor.getIdProvedor(),
                proveedor.getNombre(),
                proveedor.getPersonaContacto(),
                proveedor.isActivo() ? "Activo" : "Inactivo"

            });
        }

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(this,
                "No se pudieron cargar los proveedores",
                "Error",
                JOptionPane.ERROR_MESSAGE);

        System.err.println(e.getMessage());
        }
    }
    
    private void limpiarCampos() {

    modoEdicion = false;
    idProveedorEditar = -1;

    jtfName.setText("");
    jtfContact.setText("");
    jtfPhone.setText("");
    jtfEmail.setText("");
    jtfAddress.setText("");

    jtfName.setBackground(COLOR_NORMAL);
    jtfContact.setBackground(COLOR_NORMAL);
    jtfPhone.setBackground(COLOR_NORMAL);
    jtfEmail.setBackground(COLOR_NORMAL);
    jtfAddress.setBackground(COLOR_NORMAL);

    jbnRegistrar.setBackground(CIAN);
    jbnRegistrar.setText("Registrar proveedor");

    jbnLimpiar.setText("Limpiar");

    jLabel7.setText("Registrar nuevo proveedor");

    jTabbedPane1.setTitleAt(0, "Registrar");
    jTabbedPane1.setEnabledAt(1, true);

    jlbDate.setText(
        LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("dd/MM/yyyy")
        )
    );

    jtfName.requestFocusInWindow();
    }
    
    
    private void configurarEstilos() {

    setTitle("Gestión de proveedores");

    setClosable(true);
    setIconifiable(false);
    setMaximizable(false);

    setBackground(CARBON);

    // PANELES

    jPanel1.setBackground(CARBON);
    jPanel2.setBackground(CARBON);

    // TITULOS

    JLabel[] titulos = {
        jLabel7, jLabel6
    };

    for (JLabel titulo : titulos) {

        titulo.setForeground(BLANCO);

        titulo.setFont(
                new Font("Segoe UI", Font.BOLD, 26)
        );
    }

    // ETIQUETAS

    JLabel[] etiquetas = {
        jLabel8, jLabel9, jLabel10,
        jLabel11, jLabel12, jLabel13
    };

    for (JLabel etiqueta : etiquetas) {

        etiqueta.setForeground(CIAN);

        etiqueta.setFont(
                new Font("Segoe UI", Font.BOLD, 16)
        );
    }

    jLabel10.setText("Teléfono:");
    jLabel11.setText("Correo electrónico:");
    jLabel12.setText("Dirección:");

    // FECHA

    jlbDate.setForeground(CIAN);

    jlbDate.setFont(
            new Font("Segoe UI", Font.BOLD, 16)
    );

    // CAMPOS

    JTextField[] campos = {

        jtfName,
        jtfContact,
        jtfPhone,
        jtfEmail,
        jtfAddress

    };

    for (JTextField campo : campos) {

        estilizarCampo(campo);
    }

    // BOTONES

    estilizarBoton(jbnRegistrar, CIAN, CARBON);
    estilizarBoton(jbnLimpiar, PIZARRA, CIAN);

    estilizarBoton(jbnSearch, PIZARRA, CIAN);
    estilizarBoton(jbnUpdate, CIAN, CARBON);
    estilizarBoton(jbnDisable, PIZARRA, ROJO);

    jbnRegistrar.setIcon(
            EstiloUI.icono("proveedores", 18)
    );

    jbnRegistrar.setIconTextGap(8);

    // BOTON LIMPIAR / CANCELAR EDICION

    jbnLimpiar.addPropertyChangeListener("text", e -> {

        Color color = jbnLimpiar.getText()
                .startsWith("Cancelar") ? ROJO : CIAN;

        jbnLimpiar.setForeground(color);

        jbnLimpiar.setBorder(
                new CompoundBorder(
                        new LineBorder(color, 1),
                        new EmptyBorder(6, 14, 6, 14)
                )
        );
    });

    // TABLA Y SCROLL

    configurarEstiloTabla();

    jScrollPane1.setBorder(
            new LineBorder(BORDE, 1)
    );

    jScrollPane1.getViewport()
            .setBackground(PIZARRA);

    estilizarScroll(
            jScrollPane1.getVerticalScrollBar()
    );

    estilizarScroll(
            jScrollPane1.getHorizontalScrollBar()
    );

    // PESTANAS Y ENCABEZADO

    configurarPestanas();

    configurarBarraSuperior();

    pack();

    revalidate();
    repaint();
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
                Graphics g, int posicion,
                int indice, int x, int y,
                int w, int h, boolean seleccionado) {

            g.setColor(
                    seleccionado ? CARBON : PIZARRA
            );

            g.fillRect(x, y, w, h);

            if (seleccionado) {

                g.setColor(CIAN);

                g.fillRect(x, y + h - 2, w, 2);
            }
        }

        @Override
        protected void paintTabBorder(
                Graphics g, int posicion,
                int indice, int x, int y,
                int w, int h, boolean seleccionado) {
        }

        @Override
        protected void paintContentBorder(
                Graphics g, int posicion, int indice) {
        }

        @Override
        protected void paintText(
                Graphics g, int posicion,
                Font fuente, FontMetrics fm,
                int indice, String texto,
                Rectangle r, boolean seleccionado) {

            g.setFont(fuente);

            g.setColor(
                    !jTabbedPane1.isEnabledAt(indice)
                    ? APAGADO
                    : seleccionado ? CIAN : GRIS
            );

            g.drawString(
                    texto, r.x, r.y + fm.getAscent()
            );
        }

        @Override
        protected void paintFocusIndicator(
                Graphics g, int posicion,
                Rectangle[] rects, int indice,
                Rectangle iconRect, Rectangle textRect,
                boolean seleccionado) {
        }
    });

    jTabbedPane1.setBackground(PIZARRA);
    jTabbedPane1.setForeground(GRIS);

    jTabbedPane1.setFont(
            new Font("Segoe UI", Font.BOLD, 14)
    );

    jTabbedPane1.setOpaque(true);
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
            new CompoundBorder(
                    new MatteBorder(0, 0, 1, 0, CIAN),
                    new EmptyBorder(0, 14, 0, 8)
            )
    );

    // TITULO

    JLabel titulo = new JLabel(getTitle());

    titulo.setIcon(
            EstiloUI.icono("proveedores", 20)
    );

    titulo.setForeground(BLANCO);
    titulo.setIconTextGap(10);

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

    if (cerrar.getIcon() == null) {

        cerrar.setText("×");
    }

    estilizarBoton(cerrar, PIZARRA, ROJO);

    cerrar.setBorder(
            new EmptyBorder(0, 0, 0, 0)
    );

    cerrar.setPreferredSize(new Dimension(36, 30));

    cerrar.setToolTipText("Cerrar ventana");

    cerrar.addActionListener(e -> doDefaultCloseAction());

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
    
   
    
    private void estilizarCampo(JTextField campo) {

    campo.setFont(
            new Font("Segoe UI", Font.PLAIN, 16)
    );

    campo.setBackground(COLOR_NORMAL);
    campo.setForeground(BLANCO);

    campo.setDisabledTextColor(APAGADO);

    campo.setCaretColor(CIAN);

    campo.setSelectionColor(SELECCION);
    campo.setSelectedTextColor(BLANCO);

    Runnable actualizarBorde = () -> {

        Color color;

        if (campo.getBackground().equals(COLOR_ERROR)) {

            color = ROJO;

        } else if (
                campo.getBackground().equals(COLOR_VALIDO)) {

            color = VERDE;

        } else {

            color = campo.hasFocus() ? CIAN : BORDE;
        }

        campo.setBorder(
                new CompoundBorder(
                        new LineBorder(color, 1),
                        new EmptyBorder(6, 12, 6, 12)
                )
        );
    };

    campo.addPropertyChangeListener(
            "background", e -> actualizarBorde.run()
    );

    campo.addFocusListener(new FocusAdapter() {

        @Override
        public void focusGained(FocusEvent e) {

            actualizarBorde.run();
        }

        @Override
        public void focusLost(FocusEvent e) {

            actualizarBorde.run();
        }
    });

    actualizarBorde.run();
    }
    
    
    private void estilizarBoton(
        JButton boton, Color fondo, Color texto) {

    boton.setUI(new BasicButtonUI() {

        @Override
        public void update(Graphics g, JComponent c) {

            Color base = c.isEnabled()
                    ? c.getBackground() : PIZARRA;

            if (c.isEnabled()
                    && boton.getModel().isRollover()) {

                base = base.equals(CIAN)
                        ? TURQUESA : SELECCION;
            }

            g.setColor(base);

            g.fillRect(
                    0, 0, c.getWidth(), c.getHeight()
            );

            paint(g, c);
        }

        @Override
        protected void paintText(
                Graphics g, AbstractButton b,
                Rectangle r, String textoBoton) {

            g.setColor(
                    b.isEnabled()
                    ? b.getForeground() : APAGADO
            );

            g.drawString(
                    textoBoton,
                    r.x,
                    r.y + g.getFontMetrics().getAscent()
            );
        }
    });

    boton.setFont(
            new Font("Segoe UI", Font.BOLD, 16)
    );

    boton.setBackground(fondo);
    boton.setForeground(texto);

    boton.setOpaque(true);
    boton.setContentAreaFilled(true);
    boton.setFocusPainted(true);
    boton.setRolloverEnabled(true);

    boton.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
    );

    boton.setBorder(
            new CompoundBorder(
                    new LineBorder(
                            fondo.equals(CIAN) ? CIAN : texto,
                            1
                    ),
                    new EmptyBorder(6, 14, 6, 14)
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

    jTable1.setSelectionBackground(SELECCION);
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
                    ? SELECCION
                    : fila % 2 == 0 ? PIZARRA : CARBON
            );

            setForeground(BLANCO);

            setFont(
                    new Font("Segoe UI", Font.PLAIN, 15)
            );

            setBorder(new EmptyBorder(0, 12, 0, 12));

            switch (columna) {

                case 0:

                    setHorizontalAlignment(CENTER);
                    break;

                case 1:
                case 2:

                    setHorizontalAlignment(LEFT);
                    break;

                case 3:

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
    
    private void estilizarScroll(JScrollBar barra) {

    barra.setUI(new BasicScrollBarUI() {

        private JButton botonVacio() {

            JButton boton = new JButton();

            Dimension cero = new Dimension(0, 0);

            boton.setPreferredSize(cero);
            boton.setMinimumSize(cero);
            boton.setMaximumSize(cero);

            return boton;
        }

        @Override
        protected JButton createDecreaseButton(
                int orientacion) {

            return botonVacio();
        }

        @Override
        protected JButton createIncreaseButton(
                int orientacion) {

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

    barra.setBackground(PIZARRA);

    barra.setBorder(null);

    barra.setPreferredSize(
            barra.getOrientation() == JScrollBar.VERTICAL
            ? new Dimension(9, 0)
            : new Dimension(0, 9)
        );
    }
    
    
    private void estilizarCombo(JComboBox<?> combo) {

    combo.setUI(new BasicComboBoxUI() {

        @Override
        public void paintCurrentValueBackground(
                Graphics g, Rectangle r, boolean focus) {

            g.setColor(PIZARRA);

            g.fillRect(r.x, r.y, r.width, r.height);
        }

        @Override
        public void paintCurrentValue(
                Graphics g, Rectangle r, boolean focus) {

            Component componente =
                    comboBox.getRenderer()
                    .getListCellRendererComponent(
                            listBox,
                            comboBox.getSelectedItem(),
                            -1, false, false
                    );

            currentValuePane.paintComponent(
                    g, componente, comboBox,
                    r.x, r.y, r.width, r.height, true
            );
        }

        @Override
        protected JButton createArrowButton() {

            JButton boton = new BasicArrowButton(
                    SwingConstants.SOUTH,
                    PIZARRA,
                    PIZARRA,
                    CIAN,
                    PIZARRA
            );

            boton.setBorder(
                    new EmptyBorder(0, 0, 0, 0)
            );

            return boton;
        }
    });

    combo.setBackground(PIZARRA);
    combo.setForeground(BLANCO);

    combo.setFont(
            new Font("Segoe UI", Font.PLAIN, 16)
    );

    combo.setOpaque(true);

    combo.setBorder(new LineBorder(BORDE, 1));

    combo.setRenderer(new DefaultListCellRenderer() {

        @Override
        public Component getListCellRendererComponent(
                JList<?> list, Object value,
                int index, boolean selected,
                boolean focus) {

            super.getListCellRendererComponent(
                    list, value, index, selected, focus
            );

            setBackground(
                    selected && index >= 0
                    ? SELECCION : PIZARRA
            );

            setForeground(BLANCO);

            setBorder(new EmptyBorder(6, 12, 6, 12));

            return this;
        }
        });
    }
    
    
    private void configurarEstiloEstado() {

    Runnable actualizarEstilo = () -> {

        int fila = jTable1.getSelectedRow();

        Color color = GRIS;

        if (fila == -1) {

            jbnDisable.setText("Cambiar estado");

        } else {

            String estado = String.valueOf(
                    jTable1.getValueAt(fila, 3)
            );

            if ("Activo".equals(estado)) {

                jbnDisable.setText("Desactivar");
                color = ROJO;

            } else {

                jbnDisable.setText("Activar");
                color = VERDE;
            }
        }

        jbnDisable.setBackground(PIZARRA);
        jbnDisable.setForeground(color);

        jbnDisable.setBorder(
                new CompoundBorder(
                        new LineBorder(color, 1),
                        new EmptyBorder(6, 14, 6, 14)
                )
        );
    };

    jTable1.getSelectionModel()
            .addListSelectionListener(e -> {

        if (!e.getValueIsAdjusting()) {

            actualizarEstilo.run();
        }
    });

    jTable1.getModel().addTableModelListener(e -> {

        SwingUtilities.invokeLater(actualizarEstilo);
    });

    actualizarEstilo.run();
    }
   
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JButton jbnDisable;
    private javax.swing.JButton jbnLimpiar;
    private javax.swing.JButton jbnRegistrar;
    private javax.swing.JButton jbnSearch;
    private javax.swing.JButton jbnUpdate;
    private javax.swing.JLabel jlbDate;
    private javax.swing.JTextField jtfAddress;
    private javax.swing.JTextField jtfContact;
    private javax.swing.JTextField jtfEmail;
    private javax.swing.JTextField jtfName;
    private javax.swing.JTextField jtfPhone;
    // End of variables declaration//GEN-END:variables
}
