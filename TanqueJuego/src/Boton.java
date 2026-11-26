import javax.swing.*;

public class Boton {
    private int x, y;
    private int ancho, alto;
    private String texto;
    private JButton boton;

    //Constructor.
    public Boton(int x, int y, int ancho, int alto, String texto)
    {
        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.texto = texto;

        boton = new JButton("");
    }

    //Funcion para creacion del boton.
    public JButton crearBoton()
    {
        //se crea el boton con los parametros obtenidos.
        boton.setBounds(x, y, ancho, alto);
        boton.setOpaque(false);
        boton.setContentAreaFilled(false);
        boton.setBorderPainted(false);
       //boton.setFocusPainted(false);
        return boton;
    }
}