package vista;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.*;
import static vista.EstiloUI.*;

import controlador.ReporteControlador;

import java.sql.SQLException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.DayOfWeek;
import java.time.temporal.TemporalAdjusters;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

public class VentanaReportes extends javax.swing.JInternalFrame {
    
    
    private final ReporteControlador controlador = new ReporteControlador();
    private static final Color APAGADO = Color.decode("#89929F");
    private static final Color SELECCION = Color.decode("#344953");
    private final JLabel lblImporte = new JLabel("$0.00");
    private final JLabel lblPedidos = new JLabel("0");
    private final JLabel lblProduccion = new JLabel("0");
    private final JLabel lblStockBajo = new JLabel("0");
    private final JLabel lblPeriodoImporte = new JLabel("Hoy");
    private final JLabel lblPeriodoPedidos = new JLabel("Hoy");
    private final JLabel lblPeriodoProduccion = new JLabel("Hoy");

    public VentanaReportes() {
        initComponents();
        configurarEstilos();
        cargarReportes();
    }
    
    
    private void configurarEstilos() {

    setTitle("Reportes y estadísticas");

    setClosable(true);
    setIconifiable(false);
    setMaximizable(false);

    setBackground(CARBON);

    if (getUI() instanceof BasicInternalFrameUI ui) {

        ui.setNorthPane(null);
    }

    setBorder(new LineBorder(CIAN, 1));


    JPanel principal = new JPanel(new BorderLayout());

    principal.setBackground(CARBON);

    principal.add(
            crearBarraSuperior(),
            BorderLayout.NORTH
    );

    principal.add(
            crearDashboard(),
            BorderLayout.CENTER
    );

    setContentPane(principal);

    // CONFIGURACION DE VENTANA

    setPreferredSize(new Dimension(900, 530));

    pack();

    revalidate();
    repaint();
    }
    
    private JPanel crearDashboard() {

    JPanel dashboard = new JPanel(new BorderLayout(0, 24));

    dashboard.setBackground(CARBON);

    dashboard.setBorder(
            new EmptyBorder(24, 25, 20, 25)
    );

    JPanel encabezado = new JPanel(new BorderLayout(20, 0));

    encabezado.setOpaque(false);

    JPanel textos = new JPanel();

    textos.setOpaque(false);

    textos.setLayout(
            new BoxLayout(textos, BoxLayout.Y_AXIS)
    );

    JLabel titulo = new JLabel("Resumen general");

    titulo.setForeground(BLANCO);

    titulo.setFont(
            new Font("Segoe UI", Font.BOLD, 28)
    );

    JLabel subtitulo = new JLabel(
            "Indicadores de rendimiento del negocio"
    );

    subtitulo.setForeground(APAGADO);

    subtitulo.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
    );

    textos.add(titulo);
    textos.add(Box.createVerticalStrut(4));
    textos.add(subtitulo);

    encabezado.add(textos, BorderLayout.CENTER);

    cargarPeriodos();

    estilizarCombo(jcbTime);

    jcbTime.setPreferredSize(
            new Dimension(220, 40)
    );

    JPanel filtro = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 0, 4)
    );

    filtro.setOpaque(false);

    filtro.add(jcbTime);

    encabezado.add(filtro, BorderLayout.EAST);

    dashboard.add(encabezado, BorderLayout.NORTH);

    JPanel tarjetas = new JPanel(
            new GridLayout(2, 2, 22, 22)
    );

    tarjetas.setOpaque(false);

    tarjetas.add(
            crearTarjeta(
                    "Importe de pedidos",
                    lblImporte,
                    lblPeriodoImporte,
                    "reportes",
                    CIAN
            )
    );

    tarjetas.add(
            crearTarjeta(
                    "Pedidos registrados",
                    lblPedidos,
                    lblPeriodoPedidos,
                    "pedidos",
                    CIAN
            )
    );

    tarjetas.add(
            crearTarjeta(
                    "Pedidos en producción",
                    lblProduccion,
                    lblPeriodoProduccion,
                    "produccion",
                    TURQUESA
            )
    );

    tarjetas.add(
            crearTarjeta(
                    "Materiales en stock bajo",
                    lblStockBajo,
                    new JLabel("Inventario actual"),
                    "almacen",
                    AMARILLO
            )
    );

    dashboard.add(tarjetas, BorderLayout.CENTER);

    JPanel pie = new JPanel(new BorderLayout());

    pie.setOpaque(false);

    pie.setBorder(
            new CompoundBorder(
                    new MatteBorder(1, 0, 0, 0, BORDE),
                    new EmptyBorder(12, 0, 0, 0)
            )
    );

    JLabel informacion = new JLabel(
            "Resumen de operaciones"
    );

    informacion.setForeground(APAGADO);

    informacion.setFont(
            new Font("Segoe UI", Font.PLAIN, 12)
    );

    JLabel marca = new JLabel("MuebliGest");

    marca.setForeground(CIAN);

    marca.setFont(
            new Font("Segoe UI", Font.BOLD, 12)
    );

    pie.add(informacion, BorderLayout.WEST);
    pie.add(marca, BorderLayout.EAST);

    dashboard.add(pie, BorderLayout.SOUTH);

    return dashboard;
    }
    
    private JPanel crearTarjeta(
        String nombre,
        JLabel valor,
        JLabel periodo,
        String nombreIcono,
        Color acento) {

    JPanel tarjeta = new JPanel(new BorderLayout());

    tarjeta.setBackground(PIZARRA);

    tarjeta.setBorder(
            new LineBorder(BORDE, 1, true)
    );

    JPanel linea = new JPanel();

    linea.setBackground(acento);

    linea.setPreferredSize(
            new Dimension(0, 3)
    );

    tarjeta.add(linea, BorderLayout.NORTH);

    JPanel contenido = new JPanel(
            new BorderLayout(0, 10)
    );

    contenido.setOpaque(false);

    contenido.setBorder(
            new EmptyBorder(18, 20, 18, 20)
    );

    JPanel encabezado = new JPanel(new BorderLayout());

    encabezado.setOpaque(false);

    JLabel titulo = new JLabel(nombre);

    titulo.setForeground(GRIS);

    titulo.setFont(
            new Font("Segoe UI", Font.BOLD, 16)
    );

    JLabel icono = new JLabel(
            EstiloUI.icono(nombreIcono, 26)
    );

    encabezado.add(titulo, BorderLayout.CENTER);

    encabezado.add(icono, BorderLayout.EAST);

    contenido.add(encabezado, BorderLayout.NORTH);

    valor.setForeground(acento);

    valor.setFont(
            new Font("Segoe UI", Font.BOLD, 34)
    );

    contenido.add(valor, BorderLayout.CENTER);



    periodo.setForeground(APAGADO);

    periodo.setFont(
            new Font("Segoe UI", Font.PLAIN, 13)
    );

    contenido.add(periodo, BorderLayout.SOUTH);

    tarjeta.add(contenido, BorderLayout.CENTER);

    tarjeta.addMouseListener(new MouseAdapter() {

        @Override
        public void mouseEntered(MouseEvent e) {

            tarjeta.setBorder(
                    new LineBorder(acento, 1, true)
            );
        }

        @Override
        public void mouseExited(MouseEvent e) {

            tarjeta.setBorder(
                    new LineBorder(BORDE, 1, true)
            );
        }
    });

    return tarjeta;
    }
    
    private void cargarPeriodos() {

    jcbTime.removeAllItems();

    jcbTime.addItem("Hoy");
    jcbTime.addItem("Esta semana");
    jcbTime.addItem("Este mes");

    jcbTime.setSelectedIndex(0);

    jcbTime.addActionListener(e -> {

        String periodo = String.valueOf(
                jcbTime.getSelectedItem()
        );

        lblPeriodoImporte.setText(periodo);

        lblPeriodoPedidos.setText(periodo);

        lblPeriodoProduccion.setText(periodo);
        });
    }
    
    
    private void estilizarCombo(JComboBox<?> combo) {

    combo.setUI(new BasicComboBoxUI() {

        @Override
        public void paintCurrentValueBackground(
                Graphics g, Rectangle r,
                boolean focus) {

            g.setColor(PIZARRA);

            g.fillRect(
                    r.x, r.y, r.width, r.height
            );
        }

        @Override
        public void paintCurrentValue(
                Graphics g, Rectangle r,
                boolean focus) {

            Component componente =
                    comboBox.getRenderer()
                    .getListCellRendererComponent(
                            listBox,
                            comboBox.getSelectedItem(),
                            -1,
                            false,
                            false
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

    combo.setOpaque(true);

    combo.setFont(
            new Font("Segoe UI", Font.PLAIN, 16)
    );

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

            setForeground(
                    combo.isEnabled() ? BLANCO : APAGADO
            );

            setBorder(
                    new EmptyBorder(6, 12, 6, 12)
            );

            return this;
            }
        });
    }
    
    
    private JPanel crearBarraSuperior() {

    JPanel barra = new JPanel(new BorderLayout());

    barra.setBackground(PIZARRA);

    barra.setPreferredSize(
            new Dimension(0, 42)
    );

    barra.setBorder(
            new CompoundBorder(
                    new MatteBorder(0, 0, 1, 0, CIAN),
                    new EmptyBorder(0, 14, 0, 8)
            )
    );


    JLabel titulo = new JLabel(getTitle());

    titulo.setIcon(
            EstiloUI.icono("reportes", 20)
    );

    titulo.setForeground(BLANCO);

    titulo.setIconTextGap(10);

    titulo.setFont(
            new Font("Segoe UI", Font.BOLD, 15)
    );

    barra.add(titulo, BorderLayout.WEST);

    JButton cerrar = new JButton(
            EstiloUI.icono("cerrar", 16)
    );

    cerrar.setUI(new BasicButtonUI());

    if (cerrar.getIcon() == null) {

        cerrar.setText("×");
    }

    cerrar.setBackground(PIZARRA);

    cerrar.setForeground(ROJO);

    cerrar.setOpaque(true);

    cerrar.setContentAreaFilled(true);

    cerrar.setFocusPainted(false);

    cerrar.setBorder(
            new EmptyBorder(0, 0, 0, 0)
    );

    cerrar.setPreferredSize(
            new Dimension(36, 30)
    );

    cerrar.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
    );

    cerrar.setToolTipText("Cerrar ventana");

    cerrar.addActionListener(e -> {

        doDefaultCloseAction();
    });

    cerrar.addMouseListener(new MouseAdapter() {

        @Override
        public void mouseEntered(MouseEvent e) {

            cerrar.setBackground(
                    Color.decode("#492B33")
            );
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

    return barra;
    }

    
    
    private void cargarReportes() {

    LocalDate hoy = LocalDate.now();

    LocalDateTime inicio;
    LocalDateTime fin;

    String periodo = String.valueOf(
            jcbTime.getSelectedItem()
    );

    switch (periodo) {

        case "Esta semana":

            inicio = hoy.with(
                    TemporalAdjusters.previousOrSame(
                            DayOfWeek.MONDAY
                    )
            ).atStartOfDay();

            break;

        case "Este mes":

            inicio = hoy.withDayOfMonth(1)
                    .atStartOfDay();

            break;

        case "Hoy":
        default:

            inicio = hoy.atStartOfDay();

            break;
    }

    fin = LocalDateTime.now();

    try {

        // CONSULTAR BASE DE DATOS

        BigDecimal importe =
                controlador.obtenerImporte(inicio, fin);

        int pedidos =
                controlador.obtenerPedidosRegistrados(
                        inicio, fin
                );

        int produccion =
                controlador.obtenerPedidosProduccion(
                        inicio, fin
                );

        int stockBajo =
                controlador.obtenerStockBajo();

        // FORMATO DE MONEDA MEXICANA

        NumberFormat moneda =
                NumberFormat.getCurrencyInstance(
                        Locale.forLanguageTag("es-MX")
                );

        // ACTUALIZAR INDICADORES

        lblImporte.setText(moneda.format(importe));

        lblPedidos.setText(String.valueOf(pedidos));

        lblProduccion.setText(String.valueOf(produccion));

        lblStockBajo.setText(String.valueOf(stockBajo));

        // ACTUALIZAR PERIODOS

        lblPeriodoImporte.setText(periodo);

        lblPeriodoPedidos.setText(periodo);

        lblPeriodoProduccion.setText(periodo);

        // COLOR DINAMICO DEL INVENTARIO

        lblStockBajo.setForeground(
                stockBajo > 0 ? AMARILLO : VERDE
        );

    } catch (SQLException e) {

        lblImporte.setText("--");
        lblPedidos.setText("--");
        lblProduccion.setText("--");
        lblStockBajo.setText("--");

        JOptionPane.showMessageDialog(
                this,
                "No se pudieron cargar los reportes:\n"
                + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        jcbTime = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Resumen general");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 113, Short.MAX_VALUE)
        );

        jPanel3.setBackground(new java.awt.Color(153, 153, 153));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("Importe de pedidos");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(0, 0, 0));
        jLabel12.setText("Hoy");

        jLabel18.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(0, 0, 0));
        jLabel18.setText("$12,300");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addComponent(jLabel12)
                    .addComponent(jLabel18))
                .addContainerGap(189, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel18)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 11, Short.MAX_VALUE)
                .addComponent(jLabel12)
                .addContainerGap())
        );

        jPanel6.setBackground(new java.awt.Color(153, 153, 153));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(0, 0, 0));
        jLabel11.setText("Materiales en stock bajo");

        jLabel15.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(0, 0, 0));
        jLabel15.setText("Inventario actual");

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(0, 0, 0));
        jLabel16.setText("4");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel11)
                    .addComponent(jLabel15)
                    .addComponent(jLabel16))
                .addContainerGap(114, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel16)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel15)
                .addContainerGap())
        );

        jPanel7.setBackground(new java.awt.Color(153, 153, 153));

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 402, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 117, Short.MAX_VALUE)
        );

        jPanel8.setBackground(new java.awt.Color(153, 153, 153));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(0, 0, 0));
        jLabel10.setText("Pedidos registrados");

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(0, 0, 0));
        jLabel13.setText("Hoy");

        jLabel17.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(0, 0, 0));
        jLabel17.setText("3");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel10)
                    .addComponent(jLabel13)
                    .addComponent(jLabel17))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel10)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel17)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 11, Short.MAX_VALUE)
                .addComponent(jLabel13)
                .addContainerGap())
        );

        jcbTime.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("Pedidos en produccion");

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(0, 0, 0));
        jLabel14.setText("Hoy");

        jLabel19.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(0, 0, 0));
        jLabel19.setText("4");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9)
                            .addComponent(jLabel14)
                            .addComponent(jLabel19))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 72, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jcbTime, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(23, 23, 23))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(475, Short.MAX_VALUE)))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jcbTime))
                .addGap(34, 34, 34)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(136, 136, 136)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(43, 43, 43)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel19)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel14))
                            .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 75, Short.MAX_VALUE))))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel1Layout.createSequentialGroup()
                    .addGap(262, 262, 262)
                    .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(75, Short.MAX_VALUE)))
        );

        jTabbedPane1.addTab("Resumen ", jPanel1);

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


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JComboBox<String> jcbTime;
    // End of variables declaration//GEN-END:variables
}
