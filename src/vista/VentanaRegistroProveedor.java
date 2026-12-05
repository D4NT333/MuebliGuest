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

public class VentanaRegistroProveedor extends javax.swing.JInternalFrame {
    
    private final ProvedorControlador controlador = new ProvedorControlador();
    private final Color COLOR_NORMAL = Color.WHITE;
    private final Color COLOR_VALIDO = new Color(180, 255, 180);
    private final Color COLOR_ERROR = new Color(255, 180, 180);
    private final Color COLOR_BOTON = new Color(0, 180, 100);
    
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

    jbnRegistrar.setBackground(Color.BLACK);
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
