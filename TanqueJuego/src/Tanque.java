import javax.swing.*;
import java.awt.*;

public class Tanque extends JPanel {

    private Image imagen;
    private int x, y;
    private String ubicacionImagen;

    //Constructor.
    public Tanque(int x, int y, String ubicacionImagen)
    {
        this.x = x;
        this.y = y;
        this.ubicacionImagen = ubicacionImagen;

        imagen = new ImageIcon(ubicacionImagen).getImage();

        //Tamaño del panel.
        setBounds(x, y, 169, 75);
        setOpaque(false);
    }

    public void moverDerecha(int limite)
    {
        if (getX() + getWidth() < limite)
        {
            setLocation(getX() + 10, getY());
        }
    }

    public void moverIzquierda()
    {
        if (getX() + getWidth() > 0)
        {
            setLocation(getX() - 10, getY());
        }
    }

    //Poliformismo, para cambiar el componente grafico de la clase padre.
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(imagen, 0, 0, getWidth(), getHeight(), this);
    }
}