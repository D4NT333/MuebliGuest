package vista;

import usuario.Usuario;

import java.awt.*;
import java.awt.event.*;
import java.net.URL;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.*;

import static vista.EstiloUI.*;


public class VentanaInicio extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaInicio.class.getName());
    
    private Point puntoArrastre;

    private static final Color SELECCION = Color.decode("#344953");

    private static final Color APAGADO = Color.decode("#89929F");
    
    private VentanaMenu menu;
    Usuario [] obj = new Usuario[10];
    
    public VentanaInicio() {
        obj[0] = new Usuario("Pedro","12345");
        obj[1] = new Usuario("Marco","12345");
        obj[2] = new Usuario("Andres","12345");
        obj[3] = new Usuario("Matias","678910");
        obj[4] = new Usuario("Juan","678910");
        setUndecorated(true);

    initComponents();

    configurarEstilos();

    setSize(460, 650);

    setResizable(false);

    setLocationRelativeTo(null);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jpfContrasena = new javax.swing.JPasswordField();
        jtfUsuario = new javax.swing.JTextField();
        jbnIngresar = new javax.swing.JButton();
        jbnSalir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));
        jPanel1.setForeground(new java.awt.Color(0, 0, 0));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Usuario:");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Contrasena:");

        jpfContrasena.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N

        jtfUsuario.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N

        jbnIngresar.setBackground(new java.awt.Color(0, 0, 0));
        jbnIngresar.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jbnIngresar.setForeground(new java.awt.Color(255, 255, 255));
        jbnIngresar.setText("Ingresar");
        jbnIngresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnIngresarActionPerformed(evt);
            }
        });

        jbnSalir.setBackground(new java.awt.Color(0, 0, 0));
        jbnSalir.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jbnSalir.setForeground(new java.awt.Color(255, 255, 255));
        jbnSalir.setText("Salir");
        jbnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbnSalirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jbnIngresar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 610, Short.MAX_VALUE)
                        .addComponent(jbnSalir))
                    .addComponent(jpfContrasena)
                    .addComponent(jtfUsuario)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1))
                .addContainerGap(63, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(81, 81, 81)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jtfUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jpfContrasena, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(67, 67, 67)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jbnIngresar)
                    .addComponent(jbnSalir))
                .addContainerGap(92, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jbnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnSalirActionPerformed
        System.exit(0);
    }//GEN-LAST:event_jbnSalirActionPerformed

    private void jbnIngresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbnIngresarActionPerformed
          String nombre = jtfUsuario.getText().trim();
    String contrasena = new String(jpfContrasena.getPassword());

    boolean encontrado = false;

    for (int i = 0; i < obj.length; i++) {

        if (obj[i] != null) {

            if (obj[i].getNombre().equals(nombre)
                    && obj[i].getContrasena().equals(contrasena)) {

                encontrado = true;
                break;
            }
        }
    }

    if (encontrado) {

        if (menu == null) {
            menu = new VentanaMenu();
        }

        menu.setVisible(true);
        this.setVisible(false);

        jtfUsuario.setText("");
        jpfContrasena.setText("");

    } else {

        javax.swing.JOptionPane.showMessageDialog(this,
                "Usuario o contraseña incorrectos.");
    }
       
    }//GEN-LAST:event_jbnIngresarActionPerformed

    
    
    private void configurarEstilos() {

    setTitle("MuebliGest - Inicio de sesión");

    getContentPane().setBackground(CARBON);

    jPanel1.setBackground(CARBON);

    // ETIQUETAS

    jLabel1.setText("Usuario:");
    jLabel2.setText("Contraseña:");

    JLabel[] etiquetas = {
        jLabel1, jLabel2
    };

    for (JLabel etiqueta : etiquetas) {

        etiqueta.setForeground(CIAN);

        etiqueta.setFont(
                new Font("Segoe UI", Font.BOLD, 15)
        );
    }

    // CAMPOS

    estilizarCampo(jtfUsuario);
    estilizarCampo(jpfContrasena);

    jpfContrasena.setEchoChar('●');

    // BOTONES

    jbnIngresar.setText("Iniciar sesión");

    estilizarBoton(jbnIngresar, CIAN, CARBON);
    estilizarBoton(jbnSalir, PIZARRA, ROJO);

    // DISTRIBUCION

    construirFormulario();

    // ENTER PARA INICIAR SESION

    getRootPane().setDefaultButton(jbnIngresar);

    jtfUsuario.addActionListener(e -> {

        jpfContrasena.requestFocusInWindow();
    });

    // FOCO INICIAL

    SwingUtilities.invokeLater(() -> {

        jtfUsuario.requestFocusInWindow();
    });

    revalidate();
    repaint();
    }
    
    
    private void construirFormulario() {

    JPanel principal = new JPanel(new BorderLayout());

    principal.setBackground(CARBON);
    principal.setBorder(new LineBorder(CIAN, 1));

    // ENCABEZADO SUPERIOR

    principal.add(
            crearBarraSuperior(),
            BorderLayout.NORTH
    );

    // FORMULARIO

    jPanel1.removeAll();

    jPanel1.setLayout(new GridBagLayout());

    jPanel1.setBackground(CARBON);

    jPanel1.setBorder(
            new EmptyBorder(20, 38, 20, 38)
    );

    GridBagConstraints gbc = new GridBagConstraints();

    gbc.gridx = 0;
    gbc.gridy = 0;
    gbc.weightx = 1;
    gbc.fill = GridBagConstraints.HORIZONTAL;

    gbc.insets = new Insets(5, 0, 5, 0);

    // LOGO

    JLabel logo = new JLabel();

    logo.setHorizontalAlignment(
            SwingConstants.CENTER
    );

    logo.setIcon(cargarLogo(85));

    jPanel1.add(logo, gbc);

    // NOMBRE DE LA MARCA

    gbc.gridy++;

    JLabel marca = new JLabel(
            "<html><span style='color:#F5F7FA'>Muebli</span>"
            + "<span style='color:#3EC1D3'>Gest</span></html>",
            SwingConstants.CENTER
    );

    marca.setFont(
            new Font("Segoe UI", Font.BOLD, 32)
    );

    jPanel1.add(marca, gbc);

    // SUBTITULO

    gbc.gridy++;

    JLabel subtitulo = new JLabel(
            "Sistema integral de gestión",
            SwingConstants.CENTER
    );

    subtitulo.setForeground(GRIS);

    subtitulo.setFont(
            new Font("Segoe UI", Font.PLAIN, 14)
    );

    jPanel1.add(subtitulo, gbc);

    // SEPARADOR

    gbc.gridy++;
    gbc.insets = new Insets(15, 0, 15, 0);

    JPanel separador = new JPanel();

    separador.setBackground(BORDE);
    separador.setPreferredSize(new Dimension(0, 1));

    jPanel1.add(separador, gbc);

    // BIENVENIDA

    gbc.gridy++;
    gbc.insets = new Insets(3, 0, 3, 0);

    JLabel bienvenida = new JLabel(
            "Bienvenido",
            SwingConstants.CENTER
    );

    bienvenida.setForeground(BLANCO);

    bienvenida.setFont(
            new Font("Segoe UI", Font.BOLD, 23)
    );

    jPanel1.add(bienvenida, gbc);

    gbc.gridy++;

    JLabel mensaje = new JLabel(
            "Ingresa tus credenciales para continuar",
            SwingConstants.CENTER
    );

    mensaje.setForeground(GRIS);

    mensaje.setFont(
            new Font("Segoe UI", Font.PLAIN, 13)
    );

    jPanel1.add(mensaje, gbc);

    // USUARIO

    gbc.gridy++;
    gbc.insets = new Insets(18, 0, 5, 0);

    jPanel1.add(jLabel1, gbc);

    gbc.gridy++;
    gbc.insets = new Insets(0, 0, 5, 0);

    jtfUsuario.setPreferredSize(
            new Dimension(0, 42)
    );

    jPanel1.add(jtfUsuario, gbc);

    // CONTRASENA

    gbc.gridy++;
    gbc.insets = new Insets(12, 0, 5, 0);

    jPanel1.add(jLabel2, gbc);

    gbc.gridy++;
    gbc.insets = new Insets(0, 0, 5, 0);

    JPanel panelPassword =
            crearPanelContrasena();

    jPanel1.add(panelPassword, gbc);

    // BOTON INGRESAR

    gbc.gridy++;
    gbc.insets = new Insets(22, 0, 8, 0);

    jbnIngresar.setPreferredSize(
            new Dimension(0, 44)
    );

    jPanel1.add(jbnIngresar, gbc);

    // BOTON SALIR

    gbc.gridy++;
    gbc.insets = new Insets(0, 0, 8, 0);

    jbnSalir.setPreferredSize(
            new Dimension(0, 36)
    );

    jPanel1.add(jbnSalir, gbc);

    // VERSION

    gbc.gridy++;
    gbc.insets = new Insets(12, 0, 0, 0);

    JLabel version = new JLabel(
            "MuebliGest v1.0",
            SwingConstants.CENTER
    );

    version.setForeground(APAGADO);

    version.setFont(
            new Font("Segoe UI", Font.PLAIN, 12)
    );

    jPanel1.add(version, gbc);

    principal.add(jPanel1, BorderLayout.CENTER);

    setContentPane(principal);
    }
    
    
    private ImageIcon cargarLogo(int tamano) {

    URL ruta = getClass().getResource(
            "/recursos/MuebliGuestLogo.png"
    );

    if (ruta == null) {

        System.err.println(
                "No se encontro el logo de MuebliGest"
        );

        return null;
    }

    Image imagen = new ImageIcon(ruta)
            .getImage();

    setIconImage(imagen);

    return new ImageIcon(
            imagen.getScaledInstance(
                    tamano,
                    tamano,
                    Image.SCALE_SMOOTH
            )
        );
    }
    
    
    private JPanel crearBarraSuperior() {

    JPanel barra = new JPanel(new BorderLayout());

    barra.setBackground(PIZARRA);

    barra.setPreferredSize(
            new Dimension(0, 40)
    );

    barra.setBorder(
            new CompoundBorder(
                    new MatteBorder(0, 0, 1, 0, CIAN),
                    new EmptyBorder(0, 12, 0, 5)
            )
    );

    JLabel titulo = new JLabel("MuebliGest");

    titulo.setIcon(cargarLogo(20));

    titulo.setIconTextGap(8);

    titulo.setForeground(BLANCO);

    titulo.setFont(
            new Font("Segoe UI", Font.BOLD, 14)
    );

    barra.add(titulo, BorderLayout.WEST);

    // MINIMIZAR

    JButton minimizar = new JButton();

    minimizar.setIcon(
            EstiloUI.icono("minimizar", 16)
    );

    if (minimizar.getIcon() == null) {

        minimizar.setText("−");
    }

    configurarBotonBarra(minimizar, GRIS);

    minimizar.setToolTipText("Minimizar");

    minimizar.addActionListener(e -> {

        setState(JFrame.ICONIFIED);
    });

    // CERRAR

    JButton cerrar = new JButton();

    cerrar.setIcon(
            EstiloUI.icono("cerrar", 16)
    );

    if (cerrar.getIcon() == null) {

        cerrar.setText("×");
    }

    configurarBotonBarra(cerrar, ROJO);

    cerrar.setToolTipText("Cerrar");

    cerrar.addActionListener(e -> {

        jbnSalir.doClick();
    });

    // CONTENEDOR DE BOTONES

    JPanel acciones = new JPanel(
            new FlowLayout(FlowLayout.RIGHT, 0, 4)
    );

    acciones.setOpaque(false);

    acciones.add(minimizar);
    acciones.add(cerrar);

    barra.add(acciones, BorderLayout.EAST);

    // ARRASTRAR VENTANA

    MouseAdapter arrastre = new MouseAdapter() {

        @Override
        public void mousePressed(MouseEvent e) {

            puntoArrastre = e.getLocationOnScreen();
        }

        @Override
        public void mouseDragged(MouseEvent e) {

            if (puntoArrastre == null) {
                return;
            }

            Point actual = e.getLocationOnScreen();

            setLocation(
                    getX() + actual.x - puntoArrastre.x,
                    getY() + actual.y - puntoArrastre.y
            );

            puntoArrastre = actual;
        }
    };

    barra.addMouseListener(arrastre);
    barra.addMouseMotionListener(arrastre);

    titulo.addMouseListener(arrastre);
    titulo.addMouseMotionListener(arrastre);

    return barra;
    
    }
    
    
    private void configurarBotonBarra(
        JButton boton, Color color) {

    estilizarBoton(boton, PIZARRA, color);

    boton.setBorder(new EmptyBorder(0, 0, 0, 0));

    boton.setPreferredSize(
            new Dimension(32, 28)
        );
    }
    
    
    private void estilizarCampo(JTextField campo) {

    campo.setBackground(PIZARRA);
    campo.setForeground(BLANCO);

    campo.setCaretColor(CIAN);

    campo.setSelectionColor(SELECCION);
    campo.setSelectedTextColor(BLANCO);

    campo.setFont(
            new Font("Segoe UI", Font.PLAIN, 16)
    );

    campo.setBorder(
            new CompoundBorder(
                    new LineBorder(BORDE, 1),
                    new EmptyBorder(8, 12, 8, 12)
            )
    );

    campo.addFocusListener(new FocusAdapter() {

        @Override
        public void focusGained(FocusEvent e) {

            campo.setBorder(
                    new CompoundBorder(
                            new LineBorder(CIAN, 1),
                            new EmptyBorder(8, 12, 8, 12)
                    )
            );
        }

        @Override
        public void focusLost(FocusEvent e) {

            campo.setBorder(
                    new CompoundBorder(
                            new LineBorder(BORDE, 1),
                            new EmptyBorder(8, 12, 8, 12)
                    )
                );
            }
        });
    }
    
    private JPanel crearPanelContrasena() {

    JPanel panel = new JPanel(new BorderLayout(5, 0));

    panel.setOpaque(false);

    jpfContrasena.setPreferredSize(
            new Dimension(0, 42)
    );

    char caracterOriginal =
            jpfContrasena.getEchoChar();

    JToggleButton mostrar = new JToggleButton();

    mostrar.setUI(new BasicToggleButtonUI());

    mostrar.setBackground(PIZARRA);
    mostrar.setForeground(CIAN);

    mostrar.setOpaque(true);
    mostrar.setContentAreaFilled(true);

    mostrar.setBorder(new LineBorder(BORDE, 1));

    mostrar.setPreferredSize(
            new Dimension(45, 42)
    );

    mostrar.setFocusPainted(false);

    mostrar.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
    );

    // DIBUJAR ICONO DE OJO

    mostrar.setIcon(new Icon() {

        @Override
        public int getIconWidth() {
            return 20;
        }

        @Override
        public int getIconHeight() {
            return 20;
        }

        @Override
        public void paintIcon(
                Component c, Graphics g, int x, int y) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.translate(x, y);

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(CIAN);

            g2.setStroke(new BasicStroke(1.5f));

            g2.drawOval(1, 4, 18, 12);
            g2.drawOval(7, 7, 6, 6);

            if (mostrar.isSelected()) {

                g2.drawLine(1, 19, 19, 1);
            }

            g2.dispose();
        }
    });

    mostrar.setToolTipText("Mostrar contraseña");

    mostrar.addActionListener(e -> {

        jpfContrasena.setEchoChar(
                mostrar.isSelected()
                ? (char) 0
                : caracterOriginal
        );

        mostrar.setToolTipText(
                mostrar.isSelected()
                ? "Ocultar contraseña"
                : "Mostrar contraseña"
        );

        mostrar.repaint();
    });

    panel.add(jpfContrasena, BorderLayout.CENTER);
    panel.add(mostrar, BorderLayout.EAST);

    return panel;
    }
    
    private void estilizarBoton(
        JButton boton, Color fondo, Color texto) {

    boton.setUI(new BasicButtonUI() {

        @Override
        public void update(Graphics g, JComponent c) {

            Color base = c.isEnabled()
                    ? fondo : PIZARRA;

            if (c.isEnabled()
                    && boton.getModel().isRollover()) {

                if (texto.equals(ROJO)) {

                    base = Color.decode("#492B33");

                } else {

                    base = fondo.equals(CIAN)
                            ? TURQUESA : SELECCION;
                }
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
                    b.isEnabled() ? texto : APAGADO
            );

            g.drawString(
                    textoBoton,
                    r.x,
                    r.y + g.getFontMetrics().getAscent()
            );
        }
    });

    boton.setBackground(fondo);
    boton.setForeground(texto);

    boton.setFont(
            new Font("Segoe UI", Font.BOLD, 15)
    );

    boton.setOpaque(true);
    boton.setContentAreaFilled(true);
    boton.setFocusPainted(true);
    boton.setRolloverEnabled(true);

    boton.setBorder(
            new CompoundBorder(
                    new LineBorder(
                            fondo.equals(CIAN)
                            ? CIAN : texto, 1
                    ),
                    new EmptyBorder(6, 12, 6, 12)
            )
    );

    boton.setCursor(
            Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
    );
    }
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new VentanaInicio().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton jbnIngresar;
    private javax.swing.JButton jbnSalir;
    private javax.swing.JPasswordField jpfContrasena;
    private javax.swing.JTextField jtfUsuario;
    // End of variables declaration//GEN-END:variables
}
