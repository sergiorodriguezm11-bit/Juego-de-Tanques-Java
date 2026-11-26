import javax.swing.*;

public class Slider {

    //variables
    private int x, y;
    private int ancho, alto;
    private int max, min, inicio, diferencia;
    private JSlider slider;
    private JLabel texto;

    //Constructor.
    public Slider(int x, int y, int ancho, int alto, int max, int min, int inicio, int diferencia, boolean fuerza)
    {

        this.x = x;
        this.y = y;
        this.ancho = ancho;
        this.alto = alto;
        this.max = max;
        this.min = min;
        this.inicio = inicio;
        this.diferencia = diferencia;

        //Creacion del slider.
        slider = new JSlider(min, max, inicio);
        slider.setBounds(x, y, ancho, alto);
        slider.setOpaque(false);

        //creacion del texto.
        if(!fuerza)
        {
            texto = new JLabel((inicio) + "º");
        }else {

            texto = new JLabel((inicio) + " m/s");
        }
        texto.setBounds(x+ancho/4+diferencia, y+alto, ancho, alto);



        //Cambio del numero de grados.
        slider.addChangeListener(e -> {
            if(!fuerza)
            {
                texto.setText((slider.getValue() - 90) + "º");

            }else {

                texto.setText((slider.getValue()) + " m/s");
            }

        });
    }

    //Obtencion del slider y texto.
    public JSlider getSlider() {
        return slider;
    }

    public JLabel getTexto() {
        return texto;
    }
}