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

public class VentanaRegistroMueble extends javax.swing.JInternalFrame {

    private final MuebleControlador controlador = new MuebleControlador();
    private final Color COLOR_NORMAL = Color.WHITE;
    private final Color COLOR_VALIDO = new Color(180, 255, 180);
    private final Color COLOR_ERROR = new Color(255, 180, 180);
    private final Color COLOR_BOTON = new Color(0, 180, 100);
    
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
            jbnDisable.setBackground(Color.BLACK);
            jbnDisable.setEnabled(false);

            return;
        }

        jbnDisable.setEnabled(true);

        String estado = jTable1.getValueAt(fila, 4).toString();

        if (estado.equals("Activo")) {

            jbnDisable.setText("Desactivar");
            jbnDisable.setBackground(new Color(200, 40, 40));

        } else {

            jbnDisable.setText("Activar");
            jbnDisable.setBackground(COLOR_BOTON);
        }
        });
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
