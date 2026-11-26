import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class GameManager {

    private int turno;
    private JLabel texto;

    public GameManager(JPanel fondo) {
        Random r = new Random();
        turno = r.nextInt(2) + 1;

        texto = new JLabel();
        //posicionamiento y fuente/tamaño de la letra
        texto.setBounds(580, 0, 600, 300);
        texto.setFont(new Font("Arial", Font.BOLD, 40));

        fondo.add(texto);
        actualizarTexto();
    }

    //Funcion para cmabiar texto del turno
    public void actualizarTexto() {
        if (turno == 1) {
            texto.setText("TURNO JUGADOR AZUL");
        } else {
            texto.setText("TURNO JUGADOR ROJO");
        }
    }

    //Funcion para cmabiar texto al ganador
    public void actualizarTextoGanar(boolean Ganador) {
        if (Ganador) {
            texto.setText("GANA EL AZUL");
        } else {
            texto.setText("GANA EL ROJO");
        }
    }

    //se devuelve de quien es el turno, calculado en la funcion cambiarTurno()
    public int getTurno() {
        return turno;
    }

    //Funcion de logica de cambio de turno
    public void cambiarTurno()
    {
        if (turno == 1)
        {
            turno = 2;
        } else {
            turno = 1;
        }
    }

}