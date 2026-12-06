package vista;

import controlador.InventarioControlador;
import controlador.ProvedorControlador;

import modelo.Material;
import modelo.Proveedor;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.JOptionPane;
import java.awt.Color;
import java.awt.event.KeyEvent;

public class VentanaInventario extends javax.swing.JInternalFrame {
    
    private final InventarioControlador controlador = new InventarioControlador();

    private final ProvedorControlador proveedorControlador = new ProvedorControlador();

    private ArrayList<Proveedor> proveedores = new ArrayList<>();
    private final Color COLOR_NORMAL = Color.WHITE;
    private final Color COLOR_VALIDO = new Color(180, 255, 180);
    private final Color COLOR_ERROR = new Color(255, 180, 180);
    private final Color COLOR_BOTON = new Color(0, 180, 100);

  
    public VentanaInventario() {
      initComponents();

        cargarUnidades();
        cargarProveedores();

        limpiarCampos();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jbnRegistrar = new javax.swing.JButton();
        jtfName = new javax.swing.JTextField();
        jcbMessure = new javax.swing.JComboBox<>();
        jtfPrice = new javax.swing.JTextField();
        jtfInitial = new javax.swing.JTextField();
        jtfMinimun = new javax.swing.JTextField();
        jcbSupplier = new javax.swing.JComboBox<>();
        jtfDescription = new javax.swing.JTextField();
        jbnRegistrar1 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jbnDisable = new javax.swing.JButton();
        jbnUpdate = new javax.swing.JButton();
        jbnSearch = new javax.swing.JButton();
        jbnRecord = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jbnRegistrar2 = new javax.swing.JButton();
        jtfAmount = new javax.swing.JTextField();
        jtfMotive = new javax.swing.JTextField();
        jcbMaterial = new javax.swing.JComboBox<>();
        jRadioButton1 = new javax.swing.JRadioButton();
        jRadioButton2 = new javax.swing.JRadioButton();
        jLabel16 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Registra un nuevo material");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Nombre del material:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Unidad de medida:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Costo unitario:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Existencia inicial:");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Existencia minima:");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("Proveedor:");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("Descripcion:");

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

        jcbMessure.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jcbMessure.setForeground(new java.awt.Color(0, 0, 0));
        jcbMessure.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jcbMessureKeyPressed(evt);
            }
        });

        jtfPrice.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jtfPrice.setForeground(new java.awt.Color(0, 0, 0));
        jtfPrice.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jtfPriceActionPerformed(evt);
            }
        });
        jtfPrice.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtfPriceKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jtfPriceKeyTyped(evt);
            }
        });

        jtfInitial.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jtfInitial.setForeground(new java.awt.Color(0, 0, 0));
        jtfInitial.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtfInitialKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jtfInitialKeyTyped(evt);
            }
        });

        jtfMinimun.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jtfMinimun.setForeground(new java.awt.Color(0, 0, 0));
        jtfMinimun.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtfMinimunKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jtfMinimunKeyTyped(evt);
            }
        });

        jcbSupplier.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jcbSupplier.setForeground(new java.awt.Color(0, 0, 0));
        jcbSupplier.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jcbSupplierKeyPressed(evt);
            }
        });

        jtfDescription.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jtfDescription.setForeground(new java.awt.Color(0, 0, 0));
        jtfDescription.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtfDescriptionKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jtfDescriptionKeyTyped(evt);
            }
        });

        jbnRegistrar1.setBackground(new java.awt.Color(0, 0, 0));
        jbnRegistrar1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jbnRegistrar1.setForeground(new java.awt.Color(255, 255, 255));
        jbnRegistrar1.setText("+ Proveedor");
        jbnRegistrar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnRegistrar1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jLabel9)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jtfInitial, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jcbMessure, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jtfName, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 380, Short.MAX_VALUE))
                                .addComponent(jLabel6)))
                        .addGap(23, 23, 23)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel7)
                            .addComponent(jLabel5)
                            .addComponent(jtfPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 329, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jtfMinimun, javax.swing.GroupLayout.PREFERRED_SIZE, 337, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jLabel8)
                    .addComponent(jbnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 869, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(jcbSupplier, javax.swing.GroupLayout.PREFERRED_SIZE, 628, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(jbnRegistrar1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addComponent(jtfDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 858, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jtfName, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jcbMessure)
                        .addGap(37, 37, 37))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jtfPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jtfInitial, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jtfMinimun, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jcbSupplier)
                    .addComponent(jbnRegistrar1, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jtfDescription, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, Short.MAX_VALUE)
                .addComponent(jbnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29))
        );

        jTabbedPane1.addTab("Registrar", jPanel1);

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 0, 0));
        jLabel10.setText("Existencia de materiales");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Material", "Existencia", "Minimo", "Estado"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jbnDisable.setBackground(new java.awt.Color(0, 0, 0));
        jbnDisable.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jbnDisable.setForeground(new java.awt.Color(255, 255, 255));
        jbnDisable.setText("Desactivar");

        jbnUpdate.setBackground(new java.awt.Color(0, 0, 0));
        jbnUpdate.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jbnUpdate.setForeground(new java.awt.Color(255, 255, 255));
        jbnUpdate.setText("Actualizar");

        jbnSearch.setBackground(new java.awt.Color(0, 0, 0));
        jbnSearch.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jbnSearch.setForeground(new java.awt.Color(255, 255, 255));
        jbnSearch.setText("Buscar");

        jbnRecord.setBackground(new java.awt.Color(0, 0, 0));
        jbnRecord.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jbnRecord.setForeground(new java.awt.Color(255, 255, 255));
        jbnRecord.setText("Registrar");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jbnRecord)
                        .addGap(157, 157, 157)
                        .addComponent(jbnSearch)
                        .addGap(195, 195, 195)
                        .addComponent(jbnUpdate)
                        .addGap(104, 104, 104)
                        .addComponent(jbnDisable))
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 854, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel10)))
                .addContainerGap(26, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel10)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 450, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 43, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jbnRecord)
                    .addComponent(jbnSearch)
                    .addComponent(jbnUpdate)
                    .addComponent(jbnDisable))
                .addGap(49, 49, 49))
        );

        jTabbedPane1.addTab("Inventario", jPanel2);

        jPanel3.setBackground(new java.awt.Color(204, 204, 204));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 0, 0));
        jLabel11.setText("Entrada y salida de materiales");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(0, 0, 0));
        jLabel12.setText("Material:");

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(0, 0, 0));
        jLabel13.setText("Tipo de movimiento:");

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(0, 0, 0));
        jLabel14.setText("Cantidad:");

        jLabel15.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(0, 0, 0));
        jLabel15.setText("Motivo:");

        jbnRegistrar2.setBackground(new java.awt.Color(0, 0, 0));
        jbnRegistrar2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jbnRegistrar2.setForeground(new java.awt.Color(255, 255, 255));
        jbnRegistrar2.setText("Registrar movimiento");
        jbnRegistrar2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnRegistrar2ActionPerformed(evt);
            }
        });

        jtfAmount.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jtfAmount.setForeground(new java.awt.Color(255, 255, 255));

        jtfMotive.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jtfMotive.setForeground(new java.awt.Color(255, 255, 255));

        jcbMaterial.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N

        jRadioButton1.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jRadioButton1.setForeground(new java.awt.Color(0, 0, 0));
        jRadioButton1.setText("Entrada");

        jRadioButton2.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jRadioButton2.setForeground(new java.awt.Color(0, 0, 0));
        jRadioButton2.setText("Salida");

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(0, 0, 0));
        jLabel16.setText("Historial de movimientos");

        jTable2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Materia", "Tipo", "Cantidad"
            }
        ));
        jScrollPane2.setViewportView(jTable2);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 857, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel16)
                            .addComponent(jtfMotive, javax.swing.GroupLayout.PREFERRED_SIZE, 858, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel15)
                            .addComponent(jbnRegistrar2, javax.swing.GroupLayout.PREFERRED_SIZE, 869, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jtfAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 449, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel14)
                            .addComponent(jLabel11))
                        .addContainerGap(12, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jcbMaterial, javax.swing.GroupLayout.PREFERRED_SIZE, 449, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel12))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jRadioButton1)
                                .addGap(18, 18, 18)
                                .addComponent(jRadioButton2))
                            .addComponent(jLabel13))
                        .addGap(109, 109, 109))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel11)
                .addGap(7, 7, 7)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel12)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jcbMaterial)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel14)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jtfAmount, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel13)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jRadioButton1)
                            .addComponent(jRadioButton2))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jtfMotive, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jbnRegistrar2, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel16)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );

        jTabbedPane1.addTab("Movimientos", jPanel3);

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

    private void jbnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnRegistrarActionPerformed
        int indiceProveedor = jcbSupplier.getSelectedIndex();

    if (indiceProveedor == -1) {

        JOptionPane.showMessageDialog(this,
                "Seleccione un proveedor.");

        return;
    }

    if (jcbMessure.getSelectedIndex() == -1) {

        JOptionPane.showMessageDialog(this,
                "Seleccione una unidad de medida.");

        return;
    }

    try {

        Proveedor proveedor = proveedores.get(indiceProveedor);

        Material material = new Material();

        material.setNombre(
                jtfName.getText().trim()
        );

        material.setDescripcion(
                jtfDescription.getText().trim()
        );

        material.setUnidadMedida(
                jcbMessure.getSelectedItem().toString()
        );

        material.setCosto(
                new BigDecimal(jtfPrice.getText().trim())
        );

        material.setExistencia(
                new BigDecimal(jtfInitial.getText().trim())
        );

        material.setExistenciaMinima(
                new BigDecimal(jtfMinimun.getText().trim())
        );

        material.setActivo(true);

        material.setIdProveedor(
                proveedor.getIdProvedor()
        );

        if (controlador.registrarMaterial(material)) {

            JOptionPane.showMessageDialog(this,
                    "Material registrado correctamente.");

            limpiarCampos();

        } else {

            JOptionPane.showMessageDialog(this,
                    "No se pudo registrar el material.");
        }

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(this,
                "Ingrese valores numericos validos.");

        
        } catch (IllegalArgumentException e) {

    JOptionPane.showMessageDialog(this,
            e.getMessage(),
            "Datos invalidos",
            JOptionPane.WARNING_MESSAGE);
    
    } catch (SQLException e) {

        JOptionPane.showMessageDialog(this,
                "Error al registrar material:\n"
                + e.getMessage());

        e.printStackTrace();
        }
    }//GEN-LAST:event_jbnRegistrarActionPerformed

    private void jtfPriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtfPriceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtfPriceActionPerformed

    private void jbnRegistrar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnRegistrar1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jbnRegistrar1ActionPerformed

    private void jbnRegistrar2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnRegistrar2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jbnRegistrar2ActionPerformed

    private void jtfNameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfNameKeyPressed
         if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        String nombre = jtfName.getText().trim();

        if (nombre.length() < 3 || nombre.length() > 60
                || !nombre.matches("[\\p{L}\\p{N} ./()\\-]+")) {

            jtfName.setBackground(COLOR_ERROR);

            JOptionPane.showMessageDialog(this,
                    "El nombre debe tener entre 3 y 60 caracteres validos.");

        } else {

            jtfName.setBackground(COLOR_VALIDO);

            jcbMessure.requestFocusInWindow();
            }
        }
    }//GEN-LAST:event_jtfNameKeyPressed

    private void jtfNameKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfNameKeyTyped
        char c = evt.getKeyChar();

    if (Character.isISOControl(c)) {
        return;
    }

    if (!Character.isLetterOrDigit(c)
            && " .-/()".indexOf(c) == -1) {

        evt.consume();
        return;
    }

    if (jtfName.getText().length()
        - (jtfName.getSelectionEnd()
        - jtfName.getSelectionStart()) >= 60) {

    evt.consume();
        }
    }//GEN-LAST:event_jtfNameKeyTyped

    private void jtfPriceKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfPriceKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        String precio = jtfPrice.getText().trim();

        if (!precio.matches("[0-9]{1,8}(\\.[0-9]{1,2})?")) {

            jtfPrice.setBackground(COLOR_ERROR);

            JOptionPane.showMessageDialog(this,
                    "Ingrese un costo valido con maximo dos decimales.");

        } else {

            jtfPrice.setBackground(COLOR_VALIDO);

            jtfInitial.requestFocusInWindow();
            jtfInitial.selectAll();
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

    private void jtfInitialKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfInitialKeyPressed
       if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        String existencia = jtfInitial.getText().trim();

        if (!existencia.matches("[0-9]{1,7}(\\.[0-9]{1,3})?")) {

            jtfInitial.setBackground(COLOR_ERROR);

            JOptionPane.showMessageDialog(this,
                    "Ingrese una existencia valida con maximo tres decimales.");

        } else {

            jtfInitial.setBackground(COLOR_VALIDO);

            jtfMinimun.requestFocusInWindow();
            jtfMinimun.selectAll();
        }
    }
    }//GEN-LAST:event_jtfInitialKeyPressed

    private void jtfInitialKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfInitialKeyTyped
         char c = evt.getKeyChar();

    if (Character.isISOControl(c)) {
        return;
    }

    String texto = jtfInitial.getText();

    String nuevoTexto =
            texto.substring(0, jtfInitial.getSelectionStart())
            + c
            + texto.substring(jtfInitial.getSelectionEnd());

    if (!nuevoTexto.matches("[0-9]{0,7}(\\.[0-9]{0,3})?")) {

        evt.consume();
        }
    }//GEN-LAST:event_jtfInitialKeyTyped

    private void jtfMinimunKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfMinimunKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        String minimo = jtfMinimun.getText().trim();

        if (!minimo.matches("[0-9]{1,7}(\\.[0-9]{1,3})?")) {

            jtfMinimun.setBackground(COLOR_ERROR);

            JOptionPane.showMessageDialog(this,
                    "Ingrese una existencia minima valida.");

        } else {

            jtfMinimun.setBackground(COLOR_VALIDO);

            jcbSupplier.requestFocusInWindow();
            }
        }
    }//GEN-LAST:event_jtfMinimunKeyPressed

    private void jtfMinimunKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfMinimunKeyTyped
        char c = evt.getKeyChar();

    if (Character.isISOControl(c)) {
        return;
    }

    String texto = jtfMinimun.getText();

    String nuevoTexto =
            texto.substring(0, jtfMinimun.getSelectionStart())
            + c
            + texto.substring(jtfMinimun.getSelectionEnd());

    if (!nuevoTexto.matches("[0-9]{0,7}(\\.[0-9]{0,3})?")) {

        evt.consume();
        }
    }//GEN-LAST:event_jtfMinimunKeyTyped

    private void jtfDescriptionKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfDescriptionKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        if (jtfDescription.getText().length() > 200) {

            jtfDescription.setBackground(COLOR_ERROR);

            JOptionPane.showMessageDialog(this,
                    "La descripcion no puede superar los 200 caracteres.");

        } else {

            jtfDescription.setBackground(COLOR_VALIDO);

            jbnRegistrar.setBackground(COLOR_BOTON);

            jbnRegistrar.requestFocusInWindow();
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

    private void jbnRegistrarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jbnRegistrarKeyPressed
          if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        jbnRegistrar.doClick();
        }
    }//GEN-LAST:event_jbnRegistrarKeyPressed

    private void jcbMessureKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jcbMessureKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        if (jcbMessure.isPopupVisible()) {
            return;
        }

        evt.consume();

        if (jcbMessure.getSelectedIndex() == -1) {

            jcbMessure.setBackground(COLOR_ERROR);

            JOptionPane.showMessageDialog(this,
                    "Seleccione una unidad de medida.");

        } else {

            jcbMessure.setBackground(COLOR_VALIDO);

            jtfPrice.requestFocusInWindow();
            jtfPrice.selectAll();
            }
        }
    }//GEN-LAST:event_jcbMessureKeyPressed

    private void jcbSupplierKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jcbSupplierKeyPressed
         if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        if (jcbSupplier.isPopupVisible()) {
            return;
        }

        evt.consume();

        if (jcbSupplier.getSelectedIndex() == -1) {

            jcbSupplier.setBackground(COLOR_ERROR);

            JOptionPane.showMessageDialog(this,
                    "Seleccione un proveedor.");

        } else {

            jcbSupplier.setBackground(COLOR_VALIDO);

            jtfDescription.requestFocusInWindow();
            }
        }
    }//GEN-LAST:event_jcbSupplierKeyPressed

    
    private void limpiarCampos() {

    jtfName.setText("");
    jtfDescription.setText("");

    jtfPrice.setText("0.00");
    jtfInitial.setText("0");
    jtfMinimun.setText("0");

    jcbMessure.setSelectedIndex(-1);
    jcbSupplier.setSelectedIndex(-1);

    jtfName.setBackground(COLOR_NORMAL);
    jtfPrice.setBackground(COLOR_NORMAL);
    jtfInitial.setBackground(COLOR_NORMAL);
    jtfMinimun.setBackground(COLOR_NORMAL);
    jtfDescription.setBackground(COLOR_NORMAL);

    jcbMessure.setBackground(COLOR_NORMAL);
    jcbSupplier.setBackground(COLOR_NORMAL);

    jbnRegistrar.setBackground(Color.BLACK);

    jtfName.requestFocusInWindow();
}
    
    private void cargarProveedores() {

    try {

        ArrayList<Proveedor> lista =
                proveedorControlador.listarProveedores();

        proveedores.clear();

        jcbSupplier.removeAllItems();

        for (Proveedor proveedor : lista) {

            if (proveedor.isActivo()) {

                proveedores.add(proveedor);

                jcbSupplier.addItem(
                        proveedor.getIdProvedor() + " - "
                        + proveedor.getNombre()
                );
            }
        }

        jcbSupplier.setSelectedIndex(-1);

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(this,
                "Error al cargar proveedores:\n"
                + e.getMessage());
        }
    }

    private void cargarUnidades() {

    jcbMessure.setModel(new javax.swing.DefaultComboBoxModel<>(
        new String[] {
            "Piezas",
            "Kilogramos",
            "Gramos",
            "Litros",
            "Mililitros",
            "Metros",
            "Centimetros",
            "Metros cuadrados",
            "Metros cubicos",
            "Libras",
            "Pulgadas",
            "Pies"
        }
    ));

    jcbMessure.setSelectedIndex(-1);
    }
    
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JRadioButton jRadioButton2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JButton jbnDisable;
    private javax.swing.JButton jbnRecord;
    private javax.swing.JButton jbnRegistrar;
    private javax.swing.JButton jbnRegistrar1;
    private javax.swing.JButton jbnRegistrar2;
    private javax.swing.JButton jbnSearch;
    private javax.swing.JButton jbnUpdate;
    private javax.swing.JComboBox<String> jcbMaterial;
    private javax.swing.JComboBox<String> jcbMessure;
    private javax.swing.JComboBox<String> jcbSupplier;
    private javax.swing.JTextField jtfAmount;
    private javax.swing.JTextField jtfDescription;
    private javax.swing.JTextField jtfInitial;
    private javax.swing.JTextField jtfMinimun;
    private javax.swing.JTextField jtfMotive;
    private javax.swing.JTextField jtfName;
    private javax.swing.JTextField jtfPrice;
    // End of variables declaration//GEN-END:variables
}
