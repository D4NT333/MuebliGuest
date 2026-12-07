package vista;

import java.awt.Color;
import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;

public final class EstiloUI {

    public static final Color CARBON = Color.decode("#1F232B");
    public static final Color PIZARRA = Color.decode("#2A2F38");
    public static final Color GRIS = Color.decode("#D9D9D9");
    public static final Color CIAN = Color.decode("#3EC1D3");
    public static final Color TURQUESA = Color.decode("#2D9C9C");
    public static final Color BLANCO = Color.decode("#F5F7FA");
    public static final Color VERDE = Color.decode("#27AE60");
    public static final Color AMARILLO = Color.decode("#F2C94C");
    public static final Color ROJO = Color.decode("#EB5757");
    public static final Color BORDE = Color.decode("#46505E");

    private EstiloUI() {
    }

    public static ImageIcon icono(String nombre, int tamano) {

        URL ruta = EstiloUI.class.getResource(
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
}