import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;

public class Canon extends JPanel {

    private Image imagen;
    private double angulo = 0;

    private boolean azul;

    //Constructor
    public Canon(String rutaImagen, boolean azul,int anguloInicial) {
        this.imagen = new ImageIcon(rutaImagen).getImage();
        this.azul = azul;
        this.angulo = Math.toRadians(anguloInicial);

        setOpaque(false);
        setSize(92, 86);
    }

    public void setAngulo(double angulo, int correccion) {
        this.angulo = Math.toRadians(angulo+correccion);
        repaint();
    }

    //Clase heredada y se sobre escribe, poliformismo,donde se reposiciona el punto de pibote para la rotacion de la imagen
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        int w = getWidth();
        int h = getHeight();

        //se declaran los puntos de pibote, donde uno es el getHeight, es decir en la parte inferior de la imagen
        int pivotX;
        int pivotY = h;

        //si es azul, se posiciona lazona del pibote en el lado dereco mientras que si es la izquierda se posiciona en la izquierda
        if (azul)
        {
            pivotX = w;
        } else {
            pivotX = 0;
        }

        AffineTransform old = g2.getTransform();
        //se rota segun el angulo del slider en funcion de los pibotes previamente asignados
        g2.rotate(angulo, pivotX, pivotY);

        //se dibuja la imagen para el nuevo frame
        g2.drawImage(imagen, 0, 0, w, h, this);

        g2.setTransform(old);
    }
}