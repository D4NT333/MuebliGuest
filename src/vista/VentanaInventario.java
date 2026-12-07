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
import java.awt.Component;
import java.util.regex.Pattern;

import javax.swing.JComboBox;
import javax.swing.JTable;
import javax.swing.RowFilter;
import javax.swing.ListSelectionModel;

import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableRowSorter;
import modelo.MovimientoMaterial;
import java.time.LocalDateTime;
import javax.swing.ButtonGroup;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.*;

import static vista.EstiloUI.*;

public class VentanaInventario extends javax.swing.JInternalFrame {
    
    private final InventarioControlador controlador = new InventarioControlador();

    private final ProvedorControlador proveedorControlador = new ProvedorControlador();

    private ArrayList<Proveedor> proveedores = new ArrayList<>();
   private final Color COLOR_NORMAL = PIZARRA;
    private final Color COLOR_VALIDO = Color.decode("#203D32");
    private final Color COLOR_ERROR = Color.decode("#492B33");
    private final Color COLOR_BOTON = CIAN;

    private static final Color APAGADO = Color.decode("#89929F");
    private static final Color SELECCION = Color.decode("#344953");
    
    
    
    
    private ArrayList<Material> materiales = new ArrayList<>(); 
    private boolean modoEdicion = false;
    private int idMaterialEditar = -1;
    
    private ArrayList<Material> materialesMovimiento = new ArrayList<>();

  
    public VentanaInventario(){
         initComponents();

    // Pestaña Registrar

    cargarUnidades();
    cargarProveedores();
    limpiarCampos();

    // Pestaña Inventario

    jTable1.setDefaultEditor(Object.class, null);

    jTable1.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
    );

    jTable1.getTableHeader().setReorderingAllowed(false);

    cargarMateriales();
    configurarColoresTabla();
    configurarSeleccion();

    // Pestaña Movimientos

    configurarMovimientos();
    cargarComboMateriales();
    cargarMovimientos();
    limpiarMovimiento();
    configurarColoresMovimientos();
    configurarEstilos();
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
        jPanel3 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jbnRegistrarM = new javax.swing.JButton();
        jtfAmount = new javax.swing.JTextField();
        jtfMotive = new javax.swing.JTextField();
        jcbMaterial = new javax.swing.JComboBox<>();
        jrbEntrada = new javax.swing.JRadioButton();
        jrbSalida = new javax.swing.JRadioButton();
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
        jbnDisable.setText("Cambiar estado");
        jbnDisable.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnDisableActionPerformed(evt);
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

        jbnSearch.setBackground(new java.awt.Color(0, 0, 0));
        jbnSearch.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jbnSearch.setForeground(new java.awt.Color(255, 255, 255));
        jbnSearch.setText("Buscar");
        jbnSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnSearchActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jbnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 279, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jbnUpdate, javax.swing.GroupLayout.PREFERRED_SIZE, 333, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jbnDisable, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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

        jbnRegistrarM.setBackground(new java.awt.Color(0, 0, 0));
        jbnRegistrarM.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jbnRegistrarM.setForeground(new java.awt.Color(255, 255, 255));
        jbnRegistrarM.setText("Registrar movimiento");
        jbnRegistrarM.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnRegistrarMActionPerformed(evt);
            }
        });
        jbnRegistrarM.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jbnRegistrarMKeyPressed(evt);
            }
        });

        jtfAmount.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jtfAmount.setForeground(new java.awt.Color(0, 0, 0));
        jtfAmount.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtfAmountKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jtfAmountKeyTyped(evt);
            }
        });

        jtfMotive.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jtfMotive.setForeground(new java.awt.Color(0, 0, 0));
        jtfMotive.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jtfMotiveKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                jtfMotiveKeyTyped(evt);
            }
        });

        jcbMaterial.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jcbMaterial.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jcbMaterialKeyPressed(evt);
            }
        });

        jrbEntrada.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jrbEntrada.setForeground(new java.awt.Color(0, 0, 0));
        jrbEntrada.setText("Entrada");

        jrbSalida.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jrbSalida.setForeground(new java.awt.Color(0, 0, 0));
        jrbSalida.setText("Salida");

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
                            .addComponent(jbnRegistrarM, javax.swing.GroupLayout.PREFERRED_SIZE, 869, javax.swing.GroupLayout.PREFERRED_SIZE)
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
                                .addComponent(jrbEntrada)
                                .addGap(18, 18, 18)
                                .addComponent(jrbSalida))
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
                            .addComponent(jrbEntrada)
                            .addComponent(jrbSalida))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jtfMotive, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jbnRegistrarM, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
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

        material.setNombre(jtfName.getText().trim());
        material.setDescripcion(jtfDescription.getText().trim());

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

        material.setIdProveedor(
                proveedor.getIdProvedor()
        );

        boolean resultado;

        if (modoEdicion) {

            material.setIdMaterial(idMaterialEditar);

            resultado = controlador.actualizarMaterial(material);

        } else {

            material.setActivo(true);

            resultado = controlador.registrarMaterial(material);
        }

        if (resultado) {

            JOptionPane.showMessageDialog(this,
                    modoEdicion
                    ? "Material actualizado correctamente."
                    : "Material registrado correctamente.");

            boolean estabaEditando = modoEdicion;

            limpiarCampos();

            cargarProveedores();

            jTable1.setRowSorter(null);

            cargarMateriales();

            if (estabaEditando) {

                jTabbedPane1.setSelectedIndex(1);
            }

        } else {

            JOptionPane.showMessageDialog(this,
                    "No se pudo completar la operacion o no hubo cambios.");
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
                "Error al guardar material:\n"
                + e.getMessage());

        e.printStackTrace();
        }
    }//GEN-LAST:event_jbnRegistrarActionPerformed

    private void jtfPriceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jtfPriceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jtfPriceActionPerformed

    private void jbnRegistrar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnRegistrar1ActionPerformed
         if (modoEdicion) {

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                "Desea cancelar la actualizacion?",
                "Cancelar edicion",
                JOptionPane.YES_NO_OPTION
        );

        if (respuesta == JOptionPane.YES_OPTION) {

            limpiarCampos();
            cargarProveedores();

            jTabbedPane1.setSelectedIndex(1);
        }

        return;
    }

    VentanaRegistroProveedor ventana =
            new VentanaRegistroProveedor();

    ventana.setClosable(true);

    ventana.setDefaultCloseOperation(
            javax.swing.JInternalFrame.DISPOSE_ON_CLOSE
    );

    ventana.addInternalFrameListener(
            new javax.swing.event.InternalFrameAdapter() {

        @Override
        public void internalFrameClosed(
                javax.swing.event.InternalFrameEvent e) {

            cargarProveedores();

            setVisible(true);
            toFront();
        }
    });

    getDesktopPane().add(ventana);

    this.setVisible(false);

    ventana.setVisible(true);
    ventana.toFront();
    }//GEN-LAST:event_jbnRegistrar1ActionPerformed

    private void jbnRegistrarMActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnRegistrarMActionPerformed
        int indice = jcbMaterial.getSelectedIndex();

    if (indice == -1) {

        JOptionPane.showMessageDialog(this,
                "Seleccione un material.");

        return;
    }

    try {

        Material material =
                materialesMovimiento.get(indice);

        MovimientoMaterial movimiento =
                new MovimientoMaterial();

        movimiento.setIdMaterial(
                material.getIdMaterial());

        movimiento.setTipo(
                jrbEntrada.isSelected()
                ? "ENTRADA"
                : "SALIDA"
        );

        movimiento.setCantidad(
                new BigDecimal(jtfAmount.getText().trim())
        );

        movimiento.setMotivo(
                jtfMotive.getText().trim()
        );

        movimiento.setFecha(LocalDateTime.now());

        movimiento.setIdOrden(null);

        if (controlador.registrarMovimiento(movimiento)) {

            JOptionPane.showMessageDialog(this,
                    "Movimiento registrado correctamente.");

            limpiarMovimiento();

            cargarMateriales();

            cargarComboMateriales();

            cargarMovimientos();

        } else {

            JOptionPane.showMessageDialog(this,
                    "No se pudo registrar el movimiento.");
        }

    } catch (NumberFormatException e) {

        JOptionPane.showMessageDialog(this,
                "Ingrese una cantidad numerica.");

    } catch (IllegalArgumentException e) {

        JOptionPane.showMessageDialog(this,
                e.getMessage(),
                "Movimiento invalido",
                JOptionPane.WARNING_MESSAGE);

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(this,
                "Error al registrar movimiento:\n"
                + e.getMessage());

        e.printStackTrace();
        }
    }//GEN-LAST:event_jbnRegistrarMActionPerformed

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

    private void jbnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnSearchActionPerformed
        String nombre = JOptionPane.showInputDialog(
            this,
            "Ingrese el nombre del material:"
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
                    "(?iu)" + Pattern.quote(nombre.trim()), 0
            )
    );

    if (jTable1.getRowCount() == 0) {

        JOptionPane.showMessageDialog(this,
                "No se encontraron materiales.");
        }
    }//GEN-LAST:event_jbnSearchActionPerformed

    private void jbnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnUpdateActionPerformed
         try {

        ArrayList<Material> lista =
                controlador.listarMateriales();

        if (lista.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "No hay materiales registrados.");

            return;
        }

        JComboBox<String> combo = new JComboBox<>();

        for (Material material : lista) {

            combo.addItem(
                    material.getIdMaterial() + " - "
                    + material.getNombre()
            );
        }

        int respuesta = JOptionPane.showConfirmDialog(
                this,
                combo,
                "Seleccione el material a actualizar",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (respuesta == JOptionPane.OK_OPTION) {

            Material material =
                    lista.get(combo.getSelectedIndex());

            limpiarCampos();

            modoEdicion = true;
            idMaterialEditar = material.getIdMaterial();

            jtfName.setText(material.getNombre());
            jtfDescription.setText(material.getDescripcion());

            jcbMessure.setSelectedItem(
                    material.getUnidadMedida()
            );

            jtfPrice.setText(
                    material.getCosto().toPlainString()
            );

            jtfInitial.setText(
                    material.getExistencia().toPlainString()
            );

            jtfMinimun.setText(
                    material.getExistenciaMinima().toPlainString()
            );

            seleccionarProveedor(material.getIdProveedor());

            // Bloqueamos las existencias y su unidad.
            jtfInitial.setEditable(false);
            jcbMessure.setEnabled(false);

            jLabel6.setText("Existencia actual:");

            jLabel2.setText(
                    "Actualizar material #" + idMaterialEditar
            );

            jbnRegistrar.setText("Guardar cambios");
            jbnRegistrar1.setText("Cancelar edicion");

            jTabbedPane1.setTitleAt(0, "Actualizar");
            jTabbedPane1.setSelectedIndex(0);

            jTabbedPane1.setEnabledAt(1, false);
            jTabbedPane1.setEnabledAt(2, false);

            jtfName.requestFocusInWindow();
        }

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(this,
                "Error al consultar materiales:\n"
                + e.getMessage());
        }
    }//GEN-LAST:event_jbnUpdateActionPerformed

    private void jbnDisableActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnDisableActionPerformed
        int fila = jTable1.getSelectedRow();

    if (fila == -1) {

        JOptionPane.showMessageDialog(this,
                "Seleccione un material.");

        return;
    }

    int indice = jTable1.convertRowIndexToModel(fila);

    Material material = materiales.get(indice);

    boolean activo = material.isActivo();

    String accion = activo ? "desactivar" : "activar";

    int respuesta = JOptionPane.showConfirmDialog(
            this,
            "Desea " + accion + " el material "
            + material.getNombre() + "?",
            "Confirmar cambio de estado",
            JOptionPane.YES_NO_OPTION
    );

    if (respuesta != JOptionPane.YES_OPTION) {
        return;
    }

    try {

        if (controlador.cambiarEstadoMaterial(
                material.getIdMaterial())) {

            JOptionPane.showMessageDialog(this,
                    activo
                    ? "Material desactivado correctamente."
                    : "Material activado correctamente.");

            cargarMateriales();

        } else {

            JOptionPane.showMessageDialog(this,
                    "No se pudo cambiar el estado.");
        }

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(this,
                "Error al cambiar el estado:\n"
                + e.getMessage());
        }
    }//GEN-LAST:event_jbnDisableActionPerformed

    private void jcbMaterialKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jcbMaterialKeyPressed
         if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        if (jcbMaterial.isPopupVisible()) {
            return;
        }

        evt.consume();

        if (jcbMaterial.getSelectedIndex() == -1) {

            jcbMaterial.setBackground(COLOR_ERROR);

            JOptionPane.showMessageDialog(this,
                    "Seleccione un material.");

        } else {

            jcbMaterial.setBackground(COLOR_VALIDO);

            jtfAmount.requestFocusInWindow();
            }
        }
    }//GEN-LAST:event_jcbMaterialKeyPressed

    private void jtfAmountKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfAmountKeyPressed
         if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        String cantidad = jtfAmount.getText().trim();

        if (!cantidad.matches("[0-9]{1,7}(\\.[0-9]{1,3})?")
                || new BigDecimal(cantidad).compareTo(BigDecimal.ZERO) <= 0) {

            jtfAmount.setBackground(COLOR_ERROR);

            JOptionPane.showMessageDialog(this,
                    "Ingrese una cantidad mayor a cero "
                    + "con maximo tres decimales.");

        } else {

            jtfAmount.setBackground(COLOR_VALIDO);

            jtfMotive.requestFocusInWindow();
            }
        }
    }//GEN-LAST:event_jtfAmountKeyPressed

    private void jtfAmountKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfAmountKeyTyped
        char c = evt.getKeyChar();

    if (Character.isISOControl(c)) {
        return;
    }

    String texto = jtfAmount.getText();

    String nuevoTexto =
            texto.substring(0, jtfAmount.getSelectionStart())
            + c
            + texto.substring(jtfAmount.getSelectionEnd());

    if (!nuevoTexto.matches("[0-9]{0,7}(\\.[0-9]{0,3})?")) {

        evt.consume();

    } else {

        jtfAmount.setBackground(COLOR_NORMAL);
        jbnRegistrarM.setBackground(Color.BLACK);
        }
    }//GEN-LAST:event_jtfAmountKeyTyped

    private void jtfMotiveKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfMotiveKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        String motivo = jtfMotive.getText().trim();

        if (motivo.length() < 5 || motivo.length() > 200) {

            jtfMotive.setBackground(COLOR_ERROR);

            JOptionPane.showMessageDialog(this,
                    "El motivo debe tener entre 5 y 200 caracteres.");

        } else {

            jtfMotive.setBackground(COLOR_VALIDO);

            jbnRegistrarM.setBackground(COLOR_BOTON);

            jbnRegistrarM.requestFocusInWindow();
            }
        }
    }//GEN-LAST:event_jtfMotiveKeyPressed

    private void jtfMotiveKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jtfMotiveKeyTyped
        if (Character.isISOControl(evt.getKeyChar())) {
        return;
    }

    if (jtfMotive.getText().length()
            - (jtfMotive.getSelectionEnd()
            - jtfMotive.getSelectionStart()) >= 200) {

        evt.consume();

    } else {

        jtfMotive.setBackground(COLOR_NORMAL);
        jbnRegistrarM.setBackground(Color.BLACK);
        }
    }//GEN-LAST:event_jtfMotiveKeyTyped

    private void jbnRegistrarMKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jbnRegistrarMKeyPressed
        if (evt.getKeyCode() == KeyEvent.VK_ENTER) {

        evt.consume();

        jbnRegistrarM.doClick();
        }
    }//GEN-LAST:event_jbnRegistrarMKeyPressed

   
    private void limpiarCampos() {

    modoEdicion = false;
    idMaterialEditar = -1;

    jtfName.setText("");
    jtfDescription.setText("");

    jtfPrice.setText("0.00");
    jtfInitial.setText("0");
    jtfMinimun.setText("0");

    jcbMessure.setSelectedIndex(-1);
    jcbSupplier.setSelectedIndex(-1);

    jtfInitial.setEditable(true);
    jcbMessure.setEnabled(true);

    jtfName.setBackground(COLOR_NORMAL);
    jtfPrice.setBackground(COLOR_NORMAL);
    jtfInitial.setBackground(COLOR_NORMAL);
    jtfMinimun.setBackground(COLOR_NORMAL);
    jtfDescription.setBackground(COLOR_NORMAL);

    jcbMessure.setBackground(COLOR_NORMAL);
    jcbSupplier.setBackground(COLOR_NORMAL);

    jbnRegistrar.setBackground(Color.BLACK);
    jbnRegistrar.setText("Registrar");

    jbnRegistrar1.setText("+ Proveedor");

    jLabel2.setText("Registra un nuevo material");
    jLabel6.setText("Existencia inicial:");

    jTabbedPane1.setTitleAt(0, "Registrar");
    jTabbedPane1.setEnabledAt(1, true);
    jTabbedPane1.setEnabledAt(2, true);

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
    
    
    private String obtenerEstado(Material material) {

    if (!material.isActivo()) {
        return "Inactivo";
    }

    if (material.getExistencia().compareTo(BigDecimal.ZERO) == 0) {
        return "Agotado";
    }

    if (material.getExistencia().compareTo(
            material.getExistenciaMinima()) <= 0) {

        return "Stock bajo";
    }

    return "Disponible";
    }
    
    private void cargarMateriales() {

    try {

        materiales = controlador.listarMateriales();

        DefaultTableModel modelo =
                (DefaultTableModel) jTable1.getModel();

        modelo.setRowCount(0);

        for (Material material : materiales) {

            modelo.addRow(new Object[] {

                material.getNombre(),
                material.getExistencia().toPlainString()
                        + " " + material.getUnidadMedida(),

                material.getExistenciaMinima().toPlainString(),
                obtenerEstado(material)

            });
        }

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(this,
                "Error al cargar materiales:\n"
                + e.getMessage());

        e.printStackTrace();
        }
    }
   
    private void configurarColoresTabla() {

    jTable1.getColumnModel()
            .getColumn(3)
            .setCellRenderer(rendererTabla(true));
    }
   
    private void seleccionarProveedor(int idProveedor)
        throws SQLException {

    for (int i = 0; i < proveedores.size(); i++) {

        if (proveedores.get(i).getIdProvedor() == idProveedor) {

            jcbSupplier.setSelectedIndex(i);
            return;
        }
    }

    // Si el proveedor original esta inactivo,
    // lo recuperamos para conservar la relacion existente.

    for (Proveedor proveedor : proveedorControlador.listarProveedores()) {

        if (proveedor.getIdProvedor() == idProveedor) {

            proveedores.add(proveedor);

            jcbSupplier.addItem(
                    proveedor.getIdProvedor() + " - "
                    + proveedor.getNombre() + " (Inactivo)"
            );

            jcbSupplier.setSelectedIndex(proveedores.size() - 1);

            return;
        }
    }

    jcbSupplier.setSelectedIndex(-1);
    }
    
    
    private void cargarComboMateriales() {

    try {

        ArrayList<Material> lista =
                controlador.listarMateriales();

        materialesMovimiento.clear();

        jcbMaterial.removeAllItems();

        for (Material material : lista) {

            if (material.isActivo()) {

                materialesMovimiento.add(material);

                jcbMaterial.addItem(
                        material.getIdMaterial() + " - "
                        + material.getNombre() + " ("
                        + material.getUnidadMedida() + ")"
                );
            }
        }

        jcbMaterial.setSelectedIndex(-1);

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(this,
                "Error al cargar materiales:\n"
                + e.getMessage());
        }
    }
    
    
    private void configurarMovimientos() {

    ButtonGroup grupoMovimiento = new ButtonGroup();

    grupoMovimiento.add(jrbEntrada);
    grupoMovimiento.add(jrbSalida);

    jrbEntrada.setSelected(true);

    jTable2.setDefaultEditor(Object.class, null);

    jTable2.getTableHeader().setReorderingAllowed(false);
    
    jrbEntrada.setForeground(new Color(0, 140, 70));
    jrbSalida.setForeground(new Color(190, 40, 40));

    jTable2.setSelectionMode(
            javax.swing.ListSelectionModel.SINGLE_SELECTION
        );
    }
    
    
    private void cargarMovimientos() {

    try {

        ArrayList<MovimientoMaterial> lista =
                controlador.listarMovimientos();

        DefaultTableModel modelo =
                (DefaultTableModel) jTable2.getModel();

        modelo.setRowCount(0);

        for (MovimientoMaterial movimiento : lista) {

            modelo.addRow(new Object[] {

                movimiento.getNombreMaterial(),
                movimiento.getTipo(),
                movimiento.getCantidad()

            });
        }

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(this,
                "Error al cargar movimientos:\n"
                + e.getMessage());

        e.printStackTrace();
        }
    }
    
   private void limpiarMovimiento() {

    jcbMaterial.setSelectedIndex(-1);

    jrbEntrada.setSelected(true);

    jtfAmount.setText("");
    jtfMotive.setText("");

    jcbMaterial.setBackground(COLOR_NORMAL);
    jtfAmount.setBackground(COLOR_NORMAL);
    jtfMotive.setBackground(COLOR_NORMAL);

    jbnRegistrarM.setBackground(Color.BLACK);

    jcbMaterial.requestFocusInWindow();
    }
    
   
   private void configurarColoresMovimientos() {

    jTable2.getColumnModel()
            .getColumn(1)
            .setCellRenderer(rendererTabla(true));
    }
   
   
   private void estiloEstado(Color color) {

    jbnDisable.setBackground(PIZARRA);
    jbnDisable.setForeground(color);

    jbnDisable.setBorder(
            new CompoundBorder(
                    new LineBorder(color, 1),
                    new EmptyBorder(5, 12, 5, 12)
            )
    );

    jbnDisable.repaint();
    
   }
   
   private void configurarSeleccion() {

    jbnDisable.setEnabled(false);
    jbnDisable.setText("Cambiar estado");

    jTable1.getSelectionModel()
            .addListSelectionListener(e -> {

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

        int indice = jTable1.convertRowIndexToModel(fila);

        Material material = materiales.get(indice);

        jbnDisable.setEnabled(true);

        if (material.isActivo()) {

            jbnDisable.setText("Desactivar");

            estiloEstado(ROJO);

        } else {

            jbnDisable.setText("Activar");

            estiloEstado(VERDE);
            }
        });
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
   
   private void configurarEstilos() {

    setTitle("Gestión de almacén");

    setClosable(true);
    setIconifiable(false);
    setMaximizable(false);

    // PANELES

    JPanel[] paneles = {
        jPanel1, jPanel2, jPanel3
    };

    for (JPanel panel : paneles) {
        panel.setBackground(CARBON);
    }

    // TITULOS

    JLabel[] titulos = {
        jLabel2, jLabel10, jLabel11, jLabel16
    };

    for (JLabel titulo : titulos) {

        titulo.setForeground(BLANCO);
        titulo.setFont(
                new Font("Segoe UI", Font.BOLD, 26)
        );
    }

    // ETIQUETAS

    JLabel[] etiquetas = {
        jLabel3, jLabel4, jLabel5,
        jLabel6, jLabel7, jLabel8,
        jLabel9, jLabel12, jLabel13,
        jLabel14, jLabel15
    };

    for (JLabel etiqueta : etiquetas) {

        etiqueta.setForeground(CIAN);
        etiqueta.setFont(
                new Font("Segoe UI", Font.BOLD, 16)
        );
    }

    jLabel7.setText("Existencia mínima:");
    jLabel9.setText("Descripción:");

    // CAMPOS DE TEXTO

    JTextField[] campos = {

        jtfName,
        jtfPrice,
        jtfInitial,
        jtfMinimun,
        jtfDescription,
        jtfAmount,
        jtfMotive

    };

    for (JTextField campo : campos) {
        estilizarCampo(campo);
    }

    // COMBOBOX

    estilizarCombo(jcbMessure);
    estilizarCombo(jcbSupplier);
    estilizarCombo(jcbMaterial);

    // BOTONES

    estilizarBoton(jbnRegistrar, CIAN, CARBON);
    estilizarBoton(jbnRegistrarM, CIAN, CARBON);

    estilizarBoton(jbnRegistrar1, PIZARRA, CIAN);
    estilizarBoton(jbnSearch, PIZARRA, CIAN);

    estilizarBoton(jbnUpdate, CIAN, CARBON);
    estilizarBoton(jbnDisable, PIZARRA, GRIS);

    jbnRegistrar.setIcon(
            EstiloUI.icono("almacen", 18)
    );

    jbnRegistrar.setIconTextGap(8);

    // BOTON PROVEEDOR / CANCELAR EDICION

    jbnRegistrar1.addPropertyChangeListener("text", e -> {

        Color color = jbnRegistrar1.getText()
                .startsWith("Cancelar") ? ROJO : CIAN;

        jbnRegistrar1.setForeground(color);
        jbnRegistrar1.setBorder(new LineBorder(color, 1));
    });

    // RADIO BUTTONS

    estilizarRadio(jrbEntrada, VERDE);
    estilizarRadio(jrbSalida, ROJO);

    // TABLAS

    estilizarTabla(jTable1, jScrollPane1);
    estilizarTabla(jTable2, jScrollPane2);

    configurarColoresTabla();
    configurarColoresMovimientos();

    jTable1.getColumnModel()
            .getColumn(2).setHeaderValue("Mínimo");

    jTable2.getColumnModel()
            .getColumn(0).setHeaderValue("Material");

    // PESTANAS Y ENCABEZADO

    configurarPestanas();
    configurarBarraSuperior();

    pack();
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
            new CompoundBorder(
                    new MatteBorder(0, 0, 1, 0, CIAN),
                    new EmptyBorder(0, 14, 0, 8)
            )
    );

    JLabel titulo = new JLabel(getTitle());

    titulo.setIcon(EstiloUI.icono("almacen", 20));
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

    cerrar.setBorder(new EmptyBorder(0, 0, 0, 0));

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

            g.setColor(seleccionado ? CARBON : PIZARRA);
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
    
    private void estilizarCombo(JComboBox<?> combo) {

    combo.setUI(new BasicComboBoxUI() {

        @Override
        public void paintCurrentValueBackground(
                Graphics g, Rectangle r, boolean focus) {

            g.setColor(combo.getBackground());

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
                    index < 0
                    ? combo.getBackground()
                    : selected ? SELECCION : PIZARRA
            );

            setForeground(
                    combo.isEnabled() ? BLANCO : APAGADO
            );

            setBorder(new EmptyBorder(4, 12, 4, 12));

            return this;
        }
    });

    Runnable actualizarBorde = () -> {

        Color color;

        if (combo.getBackground().equals(COLOR_ERROR)) {

            color = ROJO;

        } else if (
                combo.getBackground().equals(COLOR_VALIDO)) {

            color = VERDE;

        } else {

            color = combo.hasFocus() ? CIAN : BORDE;
        }

        combo.setBorder(new LineBorder(color, 1));
    };

    combo.addPropertyChangeListener(
            "background", e -> actualizarBorde.run()
    );

    combo.addFocusListener(new FocusAdapter() {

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
            new Font("Segoe UI", Font.BOLD, 15)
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
                            fondo.equals(CIAN) ? CIAN : texto
                    ),
                    new EmptyBorder(5, 12, 5, 12)
                )
        );
    }
   
    
    private void estilizarRadio(
        JRadioButton radio, Color color) {

    radio.setUI(new BasicRadioButtonUI());

    radio.setOpaque(false);
    radio.setForeground(color);

    radio.setFont(
            new Font("Segoe UI", Font.BOLD, 16)
    );

    radio.setIcon(new Icon() {

        @Override
        public int getIconWidth() {
            return 18;
        }

        @Override
        public int getIconHeight() {
            return 18;
        }

        @Override
        public void paintIcon(
                Component c, Graphics g, int x, int y) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(
                    radio.isEnabled() ? color : APAGADO
            );

            g2.drawOval(x + 2, y + 2, 13, 13);

            if (radio.isSelected()) {

                g2.fillOval(x + 5, y + 5, 8, 8);
            }

            g2.dispose();
        }
    });

    radio.setIconTextGap(7);

    radio.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );
    }
    
    
    private void estilizarTabla(
        JTable tabla, JScrollPane scroll) {

    tabla.setBackground(PIZARRA);
    tabla.setForeground(BLANCO);

    tabla.setFont(
            new Font("Segoe UI", Font.PLAIN, 15)
    );

    tabla.setRowHeight(36);

    tabla.setSelectionBackground(SELECCION);
    tabla.setSelectionForeground(BLANCO);

    tabla.setShowGrid(false);

    tabla.setIntercellSpacing(
            new Dimension(0, 0)
    );

    tabla.setFillsViewportHeight(true);

    tabla.getTableHeader()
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

    tabla.getTableHeader()
            .setDefaultRenderer(encabezado);

    tabla.getTableHeader().setPreferredSize(
            new Dimension(0, 38)
    );

    // FILAS

    for (int i = 0; i < tabla.getColumnCount(); i++) {

        tabla.getColumnModel()
                .getColumn(i)
                .setCellRenderer(rendererTabla(false));
    }

    // SCROLL

    scroll.setBorder(new LineBorder(BORDE, 1));

    scroll.getViewport().setBackground(PIZARRA);

    estilizarScroll(scroll.getVerticalScrollBar());
    estilizarScroll(scroll.getHorizontalScrollBar());
    }
    
    private DefaultTableCellRenderer rendererTabla(
        boolean estado) {

    return new DefaultTableCellRenderer() {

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
                    new Font(
                            "Segoe UI",
                            estado ? Font.BOLD : Font.PLAIN,
                            14
                    )
            );

            setBorder(new EmptyBorder(0, 12, 0, 12));

            setHorizontalAlignment(
                    columna == 0 ? LEFT : CENTER
            );

            if (estado) {

                switch (String.valueOf(value)) {

                    case "Disponible":
                    case "ENTRADA":

                        setForeground(VERDE);
                        break;

                    case "Stock bajo":

                        setForeground(AMARILLO);
                        break;

                    case "Agotado":
                    case "SALIDA":

                        setForeground(ROJO);
                        break;

                    case "Inactivo":

                        setForeground(APAGADO);
                        break;
                }
            }

            return this;
            }
        };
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
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JButton jbnDisable;
    private javax.swing.JButton jbnRegistrar;
    private javax.swing.JButton jbnRegistrar1;
    private javax.swing.JButton jbnRegistrarM;
    private javax.swing.JButton jbnSearch;
    private javax.swing.JButton jbnUpdate;
    private javax.swing.JComboBox<String> jcbMaterial;
    private javax.swing.JComboBox<String> jcbMessure;
    private javax.swing.JComboBox<String> jcbSupplier;
    private javax.swing.JRadioButton jrbEntrada;
    private javax.swing.JRadioButton jrbSalida;
    private javax.swing.JTextField jtfAmount;
    private javax.swing.JTextField jtfDescription;
    private javax.swing.JTextField jtfInitial;
    private javax.swing.JTextField jtfMinimun;
    private javax.swing.JTextField jtfMotive;
    private javax.swing.JTextField jtfName;
    private javax.swing.JTextField jtfPrice;
    // End of variables declaration//GEN-END:variables
}
