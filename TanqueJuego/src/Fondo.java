import javax.swing.*;
import java.awt.*;

public class Fondo extends JPanel {

    private Image imagen;

    //Constructor.
    public Fondo(String ubicacionImagen, int ancho, int alto)
    {
        imagen = new ImageIcon(ubicacionImagen).getImage();

        setBounds(0, 0, ancho, alto);
    }

    //se hereda la clase y se escribe en ella, poliformismo, para poder dibujar el fondo
    @Override
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);

        g.drawImage(imagen, 0, 0, getWidth(), getHeight(), this);
    }
}