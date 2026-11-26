import javax.swing.*;
import java.awt.*;

public class Proyectil extends JPanel {

    private double x, y;
    private double vx, vy;
    boolean derecha;
    private final double gravedad = 9.807;

    private Image imagen;

    //Constructor
    public Proyectil(int xInicial, int yInicial, int velocidad, int angulo, boolean derecha, String ubicacionImagen) {

        this.x = xInicial;
        this.y = yInicial;

        //Grados a radianes para poder operar.
        double rad = Math.toRadians(angulo);

        //Se calcula la velocidad debido al angulo
        vx = velocidad * Math.cos(rad);
        vy = velocidad * Math.sin(rad);

        //Se invierte de lado (eje x), la ecuacion de tiro parabolico.
        if (!derecha)
        {
            vx *= -1;
        }

        imagen = new ImageIcon(ubicacionImagen).getImage();
        setOpaque(false);
        setBounds((int)x, (int)y, 20, 20);
    }

    //actualizar movimiento
    public void actualizarMov(double dt)
    {
        //Se aumenta la x e y en funcion de la velocidad, mientras se compensa por la gravedad
        x += vx * dt;
        y -= vy * dt;
        vy -= gravedad * dt;

        //Se coloca la imagen en la posicion correcta
        setLocation((int)x, (int)y);
    }

    //se hereda la clase y se escribe en ella, poliformismo, para poder dibujar el proyectil
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(imagen, 0, 0, getWidth(), getHeight(), this);
    }
}