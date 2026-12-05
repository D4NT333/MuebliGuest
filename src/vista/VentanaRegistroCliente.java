package vista;

import controlador.ClienteControlador;
import modelo.Cliente;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.ButtonGroup;

import java.awt.Color;
import java.awt.event.KeyEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.ActionEvent;

import javax.swing.JTextField;
import javax.swing.BorderFactory;
import javax.swing.KeyStroke;
import javax.swing.AbstractAction;
import javax.swing.JComponent;

import javax.swing.text.AbstractDocument;
import javax.swing.text.DocumentFilter;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;

public class VentanaRegistroCliente extends javax.swing.JInternalFrame {
    
    private final ClienteControlador controlador = new ClienteControlador();
    private final Color COLOR_NORMAL = new Color(100, 100, 100);
    private final Color COLOR_FOCUS = new Color(0, 190, 255);
    private final Color COLOR_VALIDO = new Color(0, 200, 100);
    private final Color COLOR_ERROR = new Color(255, 60, 60);
  
    public VentanaRegistroCliente() {
    initComponents();

    ButtonGroup grupoActivo = new ButtonGroup();

    grupoActivo.add(jRadioButton1);
    grupoActivo.add(jRadioButton2);

    jRadioButton1.setSelected(true);

    jlbDate.setText(
        LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("dd/MM/yyyy")
        )
      );
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane2 = new javax.swing.JTabbedPane();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jtfName = new javax.swing.JTextField();
        jtfEmail = new javax.swing.JTextField();
        jtfPhone = new javax.swing.JTextField();
        jtfAddress = new javax.swing.JTextField();
        jRadioButton1 = new javax.swing.JRadioButton();
        jRadioButton2 = new javax.swing.JRadioButton();
        jbnRegistrar = new javax.swing.JButton();
        jlbDate = new javax.swing.JLabel();

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Nombre:");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Registro - Cliente");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Correo:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Telefono:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Direccion:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Fecha de registro:");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Activo:");

        jtfName.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jtfName.setForeground(new java.awt.Color(0, 0, 0));
        jtfName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtfNameKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jtfNameKeyTyped(evt);
            }
        });

        jtfEmail.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jtfEmail.setForeground(new java.awt.Color(0, 0, 0));
        jtfEmail.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtfEmailKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jtfEmailKeyTyped(evt);
            }
        });

        jtfPhone.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jtfPhone.setForeground(new java.awt.Color(0, 0, 0));
        jtfPhone.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtfPhoneKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jtfPhoneKeyTyped(evt);
            }
        });

        jtfAddress.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jtfAddress.setForeground(new java.awt.Color(0, 0, 0));
        jtfAddress.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtfAddressKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jtfAddressKeyTyped(evt);
            }
        });

        jRadioButton1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jRadioButton1.setForeground(new java.awt.Color(0, 0, 0));
        jRadioButton1.setText("Si");

        jRadioButton2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jRadioButton2.setForeground(new java.awt.Color(0, 0, 0));
        jRadioButton2.setText("No");

        jbnRegistrar.setBackground(new java.awt.Color(0, 0, 0));
        jbnRegistrar.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jbnRegistrar.setForeground(new java.awt.Color(255, 255, 255));
        jbnRegistrar.setText("Registrar");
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

        jlbDate.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jlbDate.setForeground(new java.awt.Color(0, 0, 0));
        jlbDate.setText("DD/MM/AAAA Automatica");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jbnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 828, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1)
                            .addComponent(jtfName, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jtfAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jtfPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(47, 47, 47)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(jtfEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 380, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                    .addComponent(jRadioButton1)
                                    .addGap(18, 18, 18)
                                    .addComponent(jRadioButton2))
                                .addComponent(jLabel6))
                            .addComponent(jlbDate, javax.swing.GroupLayout.PREFERRED_SIZE, 339, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(35, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addGap(27, 27, 27)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jtfName, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jtfEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jlbDate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel7)
                            .addComponent(jLabel5)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jtfPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(54, 54, 54)))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jtfAddress, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jRadioButton1)
                        .addComponent(jRadioButton2)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 78, Short.MAX_VALUE)
                .addComponent(jbnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        jTabbedPane2.addTab("Registrar cliente", jPanel2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane2)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane2)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jbnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnRegistrarActionPerformed
        
    try {

        Cliente cliente = new Cliente();

        cliente.setNombre(jtfName.getText().trim());
        cliente.setCorreo(jtfEmail.getText().trim());
        cliente.setTelefono(jtfPhone.getText().trim());
        cliente.setDireccion(jtfAddress.getText().trim());

        cliente.setActivo(jRadioButton1.isSelected());

        cliente.setFechaRegistro(LocalDateTime.now());

        if (controlador.registrarCliente(cliente)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Cliente registrado correctamente"
            );

            limpiarCampos();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "No se pudo registrar el cliente"
            );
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
                "Error al registrar el cliente en la BD",
                "Error",
                JOptionPane.ERROR_MESSAGE
        );

        System.err.println(e.getMessage());
        }
    }//GEN-LAST:event_jbnRegistrarActionPerformed

    private void jtfNameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfNameKeyPressed
            if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        String nombre = jtfName.getText().trim();

        if (nombre.length() < 3 || nombre.length() > 60
                || !nombre.matches("[\\p{L} .'-]+")
                || !nombre.matches(".*\\p{L}.*")) {

            jtfName.setBackground(new Color(255, 180, 180));

            JOptionPane.showMessageDialog(this,
                    "El nombre debe tener entre 3 y 60 caracteres validos.");

        } else {

            jtfName.setBackground(new Color(180, 255, 180));

            jtfPhone.requestFocusInWindow();
        }
        }
    }//GEN-LAST:event_jtfNameKeyPressed

    private void jtfNameKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfNameKeyTyped
          char c = evt.getKeyChar();

    if (Character.isISOControl(c)) {
        return;
    }

    if (!Character.isLetter(c) && c != ' ' && c != '-' && c != '\'') {
        evt.consume();
    }

    if (jtfName.getText().length() -
            (jtfName.getSelectionEnd() - jtfName.getSelectionStart()) >= 60) {
        evt.consume();
        }
    }//GEN-LAST:event_jtfNameKeyTyped

    private void jtfEmailKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfEmailKeyPressed
            if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        String correo = jtfEmail.getText().trim();

        if (correo.length() > 100 ||
                !correo.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

            jtfEmail.setBackground(new Color(255, 180, 180));

            JOptionPane.showMessageDialog(this,
                    "Ingresa un correo electronico valido.");

        } else {

            jtfEmail.setBackground(new Color(180, 255, 180));

            jbnRegistrar.requestFocusInWindow();

            jbnRegistrar.setBackground(new Color(0, 180, 100));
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

    if (jtfEmail.getText().length() -
            (jtfEmail.getSelectionEnd() - jtfEmail.getSelectionStart()) >= 100) {
        evt.consume();
        }
    }//GEN-LAST:event_jtfEmailKeyTyped

    private void jtfPhoneKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfPhoneKeyPressed
           if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        if (!jtfPhone.getText().matches("[0-9]{10}")) {

            jtfPhone.setBackground(new Color(255, 180, 180));

            JOptionPane.showMessageDialog(this,
                    "El telefono debe contener exactamente 10 numeros.");

        } else {

            jtfPhone.setBackground(new Color(180, 255, 180));

            jtfAddress.requestFocusInWindow();
        }
        }
    }//GEN-LAST:event_jtfPhoneKeyPressed

    private void jtfPhoneKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfPhoneKeyTyped
    char c = evt.getKeyChar();

    if (Character.isISOControl(c)) {
        return;
    }

    if (c < '0' || c > '9') {
        evt.consume();
    }

    if (jtfPhone.getText().length() -
            (jtfPhone.getSelectionEnd() - jtfPhone.getSelectionStart()) >= 10) {
        evt.consume();
        }
    }//GEN-LAST:event_jtfPhoneKeyTyped

    private void jtfAddressKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfAddressKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        String direccion = jtfAddress.getText().trim();

        if (direccion.length() < 5 || direccion.length() > 200) {

            jtfAddress.setBackground(new Color(255, 180, 180));

            JOptionPane.showMessageDialog(this,
                    "La direccion debe tener entre 5 y 200 caracteres.");

        } else {

            jtfAddress.setBackground(new Color(180, 255, 180));

            jtfEmail.requestFocusInWindow();
        }
        }
    }//GEN-LAST:event_jtfAddressKeyPressed

    private void jtfAddressKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfAddressKeyTyped
           if (Character.isISOControl(evt.getKeyChar())) {
        return;
    }

    if (jtfAddress.getText().length() -
            (jtfAddress.getSelectionEnd() - jtfAddress.getSelectionStart()) >= 200) {
        evt.consume();
        }
    }//GEN-LAST:event_jtfAddressKeyTyped

    private void jbnRegistrarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jbnRegistrarKeyPressed
         if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        jbnRegistrar.doClick();
        }
    }//GEN-LAST:event_jbnRegistrarKeyPressed

    private void cambiarBorde(JTextField campo, Color color) {

    campo.setBorder(
        BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(color, 2),
            BorderFactory.createEmptyBorder(4, 8, 4, 8)
        )
        );
    }
    
    private boolean mostrarError(JTextField campo, String mensaje) {

    cambiarBorde(campo, COLOR_ERROR);

    JOptionPane.showMessageDialog(
            this,
            mensaje,
            "Campo incorrecto",
            JOptionPane.WARNING_MESSAGE
    );

    campo.requestFocusInWindow();

    cambiarBorde(campo, COLOR_ERROR);

    return false;
    }
    
    private void limpiarCampos() {

    jtfName.setText("");
    jtfEmail.setText("");
    jtfPhone.setText("");
    jtfAddress.setText("");

    jtfName.setBackground(Color.WHITE);
    jtfEmail.setBackground(Color.WHITE);
    jtfPhone.setBackground(Color.WHITE);
    jtfAddress.setBackground(Color.WHITE);

    jbnRegistrar.setBackground(Color.BLACK);

    jRadioButton1.setSelected(true);

    jtfName.requestFocusInWindow();
    }
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JRadioButton jRadioButton2;
    private javax.swing.JTabbedPane jTabbedPane2;
    private javax.swing.JButton jbnRegistrar;
    private javax.swing.JLabel jlbDate;
    private javax.swing.JTextField jtfAddress;
    private javax.swing.JTextField jtfEmail;
    private javax.swing.JTextField jtfName;
    private javax.swing.JTextField jtfPhone;
    // End of variables declaration//GEN-END:variables
}
