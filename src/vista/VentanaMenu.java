package vista;

import java.awt.*;
import java.awt.event.*;
import java.net.URL;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;

public class VentanaMenu extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaMenu.class.getName());

    
    private static final Color CARBON = Color.decode("#1F232B");
    private static final Color PIZARRA = Color.decode("#2A2F38");
    private static final Color GRIS = Color.decode("#D9D9D9");
    private static final Color CIAN = Color.decode("#3EC1D3");
    private static final Color TURQUESA = Color.decode("#2D9C9C");
    private static final Color BLANCO = Color.decode("#F5F7FA");
    private static final Color VERDE = Color.decode("#27AE60");
    private static final Color AMARILLO = Color.decode("#F2C94C");
    private static final Color ROJO = Color.decode("#EB5757");
    private Point puntoArrastre;
   
    public VentanaMenu() {
       setUndecorated(true);

    initComponents();

    configurarVentana();
    configurarMenu();
    crearEncabezado();
    crearFondo();

    setSize(1200, 800);
    setLocationRelativeTo(null);
    setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jDesktopPane1 = new javax.swing.JDesktopPane();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenuItem1 = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        jMenuItem6 = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        jMenuItem2 = new javax.swing.JMenuItem();
        jMenu3 = new javax.swing.JMenu();
        jMenuItem4 = new javax.swing.JMenuItem();
        jMenu6 = new javax.swing.JMenu();
        jMenuItem5 = new javax.swing.JMenuItem();
        jMenu5 = new javax.swing.JMenu();
        jMenuItem3 = new javax.swing.JMenuItem();
        jMenu4 = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout jDesktopPane1Layout = new javax.swing.GroupLayout(jDesktopPane1);
        jDesktopPane1.setLayout(jDesktopPane1Layout);
        jDesktopPane1Layout.setHorizontalGroup(
            jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1422, Short.MAX_VALUE)
        );
        jDesktopPane1Layout.setVerticalGroup(
            jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 900, Short.MAX_VALUE)
        );

        jMenu1.setText("Pedidos");

        jMenuItem1.setText("Registrar");
        jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem1ActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItem1);
        jMenu1.add(jSeparator1);

        jMenuItem6.setText("Mostrar");
        jMenuItem6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem6ActionPerformed(evt);
            }
        });
        jMenu1.add(jMenuItem6);

        jMenuBar1.add(jMenu1);

        jMenu2.setText("Muebles");

        jMenuItem2.setText("jMenuItem2");
        jMenuItem2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem2ActionPerformed(evt);
            }
        });
        jMenu2.add(jMenuItem2);

        jMenuBar1.add(jMenu2);

        jMenu3.setText("Produccion");

        jMenuItem4.setText("jMenuItem4");
        jMenuItem4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem4ActionPerformed(evt);
            }
        });
        jMenu3.add(jMenuItem4);

        jMenuBar1.add(jMenu3);

        jMenu6.setText("Almacen");

        jMenuItem5.setText("jMenuItem5");
        jMenuItem5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem5ActionPerformed(evt);
            }
        });
        jMenu6.add(jMenuItem5);

        jMenuBar1.add(jMenu6);

        jMenu5.setText("Proveedor");

        jMenuItem3.setText("jMenuItem3");
        jMenuItem3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem3ActionPerformed(evt);
            }
        });
        jMenu5.add(jMenuItem3);

        jMenuBar1.add(jMenu5);

        jMenu4.setText("Reportes");
        jMenuBar1.add(jMenu4);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jDesktopPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jDesktopPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        abrirVentana(new VentanaRegistroPedido());
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem2ActionPerformed
        abrirVentana(new VentanaRegistroMueble());
    }//GEN-LAST:event_jMenuItem2ActionPerformed

    private void jMenuItem3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem3ActionPerformed
         abrirVentana(new VentanaRegistroProveedor());
    }//GEN-LAST:event_jMenuItem3ActionPerformed

    private void jMenuItem4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem4ActionPerformed
        abrirVentana(new VentanaProduccion());
    }//GEN-LAST:event_jMenuItem4ActionPerformed

    private void jMenuItem5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem5ActionPerformed
        abrirVentana(new VentanaInventario());
    }//GEN-LAST:event_jMenuItem5ActionPerformed

    private void jMenuItem6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem6ActionPerformed
        abrirVentana(new VentanaConsultaPedido());
    }//GEN-LAST:event_jMenuItem6ActionPerformed

    private ImageIcon cargarIcono(String nombre, int tamano) {

    URL ruta = getClass().getResource(
            "/recursos/iconos/" + nombre + ".png"
    );

    if (ruta == null) {

        System.err.println("Icono no encontrado: " + nombre);
        return null;
    }

    Image imagen = new ImageIcon(ruta)
            .getImage()
            .getScaledInstance(
                    tamano,
                    tamano,
                    Image.SCALE_SMOOTH
            );

    return new ImageIcon(imagen);
    }
    
    
    private void configurarVentana() {

    setTitle("MuebliGest");

    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    URL ruta = getClass().getResource("/recursos/logo.png");

    if (ruta != null) {

        setIconImage(new ImageIcon(ruta).getImage());
    }

    jDesktopPane1.setBackground(CARBON);
    jDesktopPane1.setOpaque(true);
    jDesktopPane1.setBorder(null);
    jDesktopPane1.setLayout(null);
    }
  
    
    private void configurarMenu() {

    jMenuBar1.setBackground(PIZARRA);
    jMenuBar1.setOpaque(true);

    jMenuBar1.setBorder(
            new MatteBorder(0, 0, 1, 0, CIAN)
    );

    // Iconos

    jMenu1.setIcon(cargarIcono("pedidos", 20));
    jMenu2.setIcon(cargarIcono("muebles", 20));
    jMenu3.setIcon(cargarIcono("produccion", 20));
    jMenu6.setIcon(cargarIcono("almacen", 20));
    jMenu5.setIcon(cargarIcono("proveedores", 20));
    jMenu4.setIcon(cargarIcono("reportes", 20));

    // Nombres

    jMenu3.setText("Producción");
    jMenu6.setText("Almacén");
    jMenu5.setText("Proveedores");

    jMenuItem1.setText("Registrar pedido");
    jMenuItem6.setText("Consultar pedidos");
    jMenuItem2.setText("Gestionar muebles");
    jMenuItem3.setText("Gestionar proveedores");
    jMenuItem4.setText("Control de producción");
    jMenuItem5.setText("Gestionar inventario");

    // Reportes, que todavía no tiene MenuItem.

    JMenuItem reportes = new JMenuItem("Resumen general");

    reportes.addActionListener(e -> {
        abrirVentana(new VentanaReportes());
    });

    jMenu4.add(reportes);

    // Estilos generales

    JMenu[] menus = {
        jMenu1, jMenu2, jMenu3,
        jMenu6, jMenu5, jMenu4
    };

    for (JMenu menu : menus) {

        menu.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        menu.setForeground(BLANCO);
        menu.setBackground(PIZARRA);
        menu.setOpaque(true);

        menu.setIconTextGap(8);

        menu.setBorder(new EmptyBorder(12, 15, 12, 15));

        menu.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        menu.getPopupMenu().setBackground(PIZARRA);

        menu.getPopupMenu().setBorder(
                BorderFactory.createLineBorder(CIAN)
        );

        for (int i = 0; i < menu.getItemCount(); i++) {

            JMenuItem item = menu.getItem(i);

            if (item != null) {

                item.setBackground(PIZARRA);
                item.setForeground(BLANCO);
                item.setOpaque(true);

                item.setFont(
                        new Font("Segoe UI", Font.PLAIN, 15)
                );

                item.setBorder(
                        new EmptyBorder(10, 15, 10, 15)
                    );
                }
            }
        }
    }
    
    private JButton crearBotonVentana(
        String icono, String descripcion, Color hover) {

    JButton boton = new JButton(cargarIcono(icono, 18));

    boton.setPreferredSize(new Dimension(42, 32));

    boton.setBackground(PIZARRA);
    boton.setForeground(BLANCO);
    boton.setOpaque(true);

    boton.setBorderPainted(false);
    boton.setFocusPainted(false);

    boton.setToolTipText(descripcion);

    boton.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
    );

    // Alternativa si no encuentra el PNG.

    if (boton.getIcon() == null) {

        switch (icono) {
            case "minimizar":
                boton.setText("−");
                break;
            case "maximizar":
                boton.setText("□");
                break;
            case "cerrar":
                boton.setText("×");
                break;
        }
    }

    boton.addMouseListener(new MouseAdapter() {

        @Override
        public void mouseEntered(MouseEvent e) {
            boton.setBackground(hover);
        }

        @Override
        public void mouseExited(MouseEvent e) {
            boton.setBackground(PIZARRA);
        }
    });

    return boton;
    }
    
    
    private void crearEncabezado() {

    JPanel encabezado = new JPanel(new BorderLayout());

    encabezado.setBackground(PIZARRA);
    encabezado.setBorder(new EmptyBorder(12, 18, 12, 12));

    // LOGOTIPO

    JLabel logo = new JLabel();

    URL ruta = getClass().getResource("/recursos/MuebliGuestLogo.png");

    if (ruta != null) {

        Image imagen = new ImageIcon(ruta)
                .getImage()
                .getScaledInstance(48, 48, Image.SCALE_SMOOTH);

        logo.setIcon(new ImageIcon(imagen));
    }

    // NOMBRE

    JLabel nombre = new JLabel(
            "<html>Muebli<font color='#3EC1D3'>Gest</font></html>"
    );

    nombre.setFont(new Font("Segoe UI", Font.BOLD, 24));
    nombre.setForeground(BLANCO);

    JLabel subtitulo = new JLabel("Sistema integral de gestión");

    subtitulo.setForeground(GRIS);
    subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 13));

    JPanel textos = new JPanel();

    textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
    textos.setOpaque(false);

    textos.add(nombre);
    textos.add(subtitulo);

    JPanel marca = new JPanel(
            new FlowLayout(FlowLayout.LEFT, 12, 0)
    );

    marca.setOpaque(false);

    marca.add(logo);
    marca.add(textos);

    encabezado.add(marca, BorderLayout.WEST);

    // BOTONES DE VENTANA

    JButton minimizar = crearBotonVentana(
            "minimizar", "Minimizar", CARBON
    );

    JButton maximizar = crearBotonVentana(
            "maximizar", "Maximizar", CARBON
    );

    JButton cerrar = crearBotonVentana(
            "cerrar", "Cerrar", ROJO.darker()
    );

    minimizar.addActionListener(e -> {

        setExtendedState(getExtendedState() | JFrame.ICONIFIED);
    });

    maximizar.addActionListener(e -> {

        if ((getExtendedState() & JFrame.MAXIMIZED_BOTH)
                == JFrame.MAXIMIZED_BOTH) {

            setExtendedState(JFrame.NORMAL);

        } else {

            setExtendedState(JFrame.MAXIMIZED_BOTH);
        }
    });

    addWindowStateListener(e -> {

        boolean maximizada =
                (e.getNewState() & JFrame.MAXIMIZED_BOTH)
                == JFrame.MAXIMIZED_BOTH;

        ImageIcon icono = cargarIcono(
                maximizada ? "restaurar" : "maximizar", 18
        );

        maximizar.setIcon(icono);

        maximizar.setText(icono == null
                ? (maximizada ? "❐" : "□") : "");

        maximizar.setToolTipText(
                maximizada ? "Restaurar" : "Maximizar"
        );
    });

    cerrar.addActionListener(e -> cerrarAplicacion());

    JPanel acciones = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 4, 0)
    );

    acciones.setOpaque(false);

    acciones.add(minimizar);
    acciones.add(maximizar);
    acciones.add(cerrar);

    encabezado.add(acciones, BorderLayout.EAST);

    // PERMITIR ARRASTRAR

    permitirArrastre(encabezado);
    permitirArrastre(marca);
    permitirArrastre(logo);
    permitirArrastre(textos);
    permitirArrastre(nombre);
    permitirArrastre(subtitulo);

    // REORGANIZAR LA VENTANA

    setJMenuBar(null);

    JPanel superior = new JPanel(new BorderLayout());

    superior.add(encabezado, BorderLayout.NORTH);
    superior.add(jMenuBar1, BorderLayout.SOUTH);

    JPanel principal = new JPanel(new BorderLayout());

    principal.setBackground(CARBON);

    principal.add(superior, BorderLayout.NORTH);
    principal.add(jDesktopPane1, BorderLayout.CENTER);

    setContentPane(principal);
    }
    
    
    private void crearFondo() {

    JLabel fondo = new JLabel();

    fondo.setHorizontalAlignment(SwingConstants.CENTER);
    fondo.setVerticalAlignment(SwingConstants.CENTER);

    fondo.setHorizontalTextPosition(SwingConstants.CENTER);
    fondo.setVerticalTextPosition(SwingConstants.BOTTOM);

    fondo.setIcon(cargarIcono("muebles", 80));
    fondo.setIconTextGap(20);

    fondo.setText(
        "<html><div style='text-align:center;'>"
        + "<span style='font-size:32pt;color:#F5F7FA;'>"
        + "<b>Muebli<span style='color:#3EC1D3;'>Gest</span></b>"
        + "</span><br><br>"
        + "<span style='font-size:15pt;color:#D9D9D9;'>"
        + "Sistema de gestión de muebles"
        + "</span><br><br>"
        + "<span style='font-size:11pt;color:#D9D9D9;'>"
        + "Selecciona un módulo para comenzar."
        + "</span></div></html>"
    );

    fondo.setBounds(
            0, 0,
            jDesktopPane1.getWidth(),
            jDesktopPane1.getHeight()
    );

    jDesktopPane1.add(fondo, Integer.valueOf(-1000));

    jDesktopPane1.addComponentListener(new ComponentAdapter() {

        @Override
        public void componentResized(ComponentEvent e) {

            fondo.setBounds(
                    0, 0,
                    jDesktopPane1.getWidth(),
                    jDesktopPane1.getHeight()
                );
            }
        });
    }
    
    
    private void permitirArrastre(Component componente) {

    componente.addMouseListener(new MouseAdapter() {

        @Override
        public void mousePressed(MouseEvent e) {

            puntoArrastre = new Point(
                    e.getXOnScreen() - getX(),
                    e.getYOnScreen() - getY()
            );
        }
    });

    componente.addMouseMotionListener(new MouseMotionAdapter() {

        @Override
        public void mouseDragged(MouseEvent e) {

            if (puntoArrastre != null
                    && (getExtendedState() & JFrame.MAXIMIZED_BOTH)
                    != JFrame.MAXIMIZED_BOTH) {

                setLocation(
                        e.getXOnScreen() - puntoArrastre.x,
                        e.getYOnScreen() - puntoArrastre.y
                    );
                }
            }
        });
    }
    
    
    
    private void cerrarAplicacion() {

    int respuesta = JOptionPane.showConfirmDialog(
            this,
            "¿Desea salir de MuebliGest?",
            "Cerrar aplicación",
            JOptionPane.YES_NO_OPTION
    );

    if (respuesta == JOptionPane.YES_OPTION) {
        dispose();
        System.exit(0);
        }
    }
    
    private void abrirVentana(JInternalFrame ventana) {

    for (JInternalFrame existente :
            jDesktopPane1.getAllFrames()) {

        if (existente.getClass() == ventana.getClass()) {

            ventana.dispose();

            if (!existente.isVisible()) {

                JOptionPane.showMessageDialog(this,
                        "El módulo tiene otra operación abierta.");

                return;
            }

            existente.toFront();

            try {
                existente.setSelected(true);
            } catch (java.beans.PropertyVetoException e) {
                System.err.println(e.getMessage());
            }

            return;
        }
    }

    ventana.setClosable(true);

    ventana.setDefaultCloseOperation(
            JInternalFrame.DISPOSE_ON_CLOSE
    );

    jDesktopPane1.add(ventana);

    int x = (jDesktopPane1.getWidth()
            - ventana.getWidth()) / 2;

    int y = (jDesktopPane1.getHeight()
            - ventana.getHeight()) / 2;

    ventana.setLocation(Math.max(0, x), Math.max(0, y));

    ventana.setVisible(true);
    ventana.toFront();

    try {
        ventana.setSelected(true);
    } catch (java.beans.PropertyVetoException e) {
        System.err.println(e.getMessage());
        }
    }
    
    
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> new VentanaMenu().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JDesktopPane jDesktopPane1;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenu jMenu5;
    private javax.swing.JMenu jMenu6;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JMenuItem jMenuItem3;
    private javax.swing.JMenuItem jMenuItem4;
    private javax.swing.JMenuItem jMenuItem5;
    private javax.swing.JMenuItem jMenuItem6;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    // End of variables declaration//GEN-END:variables
}
