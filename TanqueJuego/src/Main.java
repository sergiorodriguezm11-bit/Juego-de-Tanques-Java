import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.JButton;

//Juego principal, con la creacion de los objetos de cada clase.

public class Main {
    public static void main(String[] args) {

        //INICIO DE CODIGO
        //////////////////

        //CREACION DE LA VENTANA
        ////////////////////////

        //Creacion del frame
        JFrame ventana = new JFrame("TANK WARS");

        //Creacion de la ventana
        Fondo fondo = new Fondo("C:\\Users\\sergi\\IdeaProjects\\TanqueJuego\\TankImage\\trabajo_computacion_7.png", 806, 496);
        ventana.setContentPane(fondo);
        fondo.setLayout(null);

        //tamaño de la ventana
        ventana.setSize(1920, 1080);
        ventana.setLayout(null);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        //GAME MANAGER
        //////////////

        //Creacion del Game Manager, control del juego
        GameManager gm = new GameManager(fondo);
        System.out.println("Empieza jugador: " + gm.getTurno());

        /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        //CREACION DE LOS BOTONES
        /////////////////////////

        //Se crea el boton con la clase Boton, un nuevo objeto, con parametros que incluyas dentro del parentesis
        //Creacion del boton para los movimientos
        Boton arribaA = new Boton(168, 830, 40, 40, "Arriba A");
        JButton btnArribaA = arribaA.crearBoton();
        ventana.add(btnArribaA);

        Boton abajoA = new Boton(168, 903, 40, 40, "Abajo A");
        JButton btnAbajoA = abajoA.crearBoton();
        ventana.add(btnAbajoA);

        Boton arribaB = new Boton(1407, 830, 40, 40, "Arriba B");
        JButton btnArribaB = arribaB.crearBoton();
        ventana.add(btnArribaB);

        Boton abajoB = new Boton(1407, 903, 40, 40, "Abajo B");
        JButton btnAbajoB = abajoB.crearBoton();
        ventana.add(btnAbajoB);

        //Creacion del boton para disparar un proyectil
        Boton dispararProyectil = new Boton(745, 847, 140, 50, "Disparar");
        JButton btnDisparo = dispararProyectil.crearBoton();
        ventana.add(btnDisparo);

        /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        //CREACION DE LOS SLIDERS CON TEXTO DE GRADOS
        /////////////////////////////////////////////

        //control de grados
        Slider C = new Slider(1350, 800, 100, 20, 85, 5, 45,0,false);
        fondo.add(C.getSlider());

        //control de grados
        Slider D = new Slider(160, 800, 100, 20, 85, 5, 45,40,false);
        fondo.add(D.getSlider());

        //control de potencia de disparo
        Slider Fuerza = new Slider(737, 900, 160, 20, 10, 1, 5,28,true);
        fondo.add(Fuerza.getSlider());

        //vision de la ventana
        ventana.setVisible(true);

        /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        //CREACION DE LOS TANQUES
        ////////////////////////////

        //Se posiciona la imagen del tanque
        Tanque T1 = new Tanque(1400, 700, "C:\\Users\\sergi\\IdeaProjects\\TanqueJuego\\TankImage\\Tanque_1_Azul.png");
        fondo.add(T1);

        //se posiciona la imagen del segundo tanque
        Tanque T2 = new Tanque(30, 700, "C:\\Users\\sergi\\IdeaProjects\\TanqueJuego\\TankImage\\Tanque_1_Rojo.png");
        fondo.add(T2);

        //Movimiento de tanque, evento con el boton
        btnAbajoB.addActionListener(e -> {
            //se comprueba si es su turno para hacer la accion
            if (gm.getTurno() == 1) {
                //se declara el limite de la parte derecha
                T1.moverDerecha(1900);
            }
        });

        btnArribaB.addActionListener(e -> {
            if (gm.getTurno() == 1) {
                //no se declara ningun limite pq se intuye q sera 0 (borde de la pantalla)
                T1.moverIzquierda();
            }
        });

        btnArribaA.addActionListener(e -> {
            if (gm.getTurno() == 2) {
                T2.moverDerecha(1920);
            }
        });

        btnAbajoA.addActionListener(e -> {
            if (gm.getTurno() == 2) {
                T2.moverIzquierda();
            }
        });

        //IMPLEMENTACION DEL CAÑON MOVIL
        ////////////////////////////////

        //Se crea el cañon, con un offset para posicionarlo correctamente con el tanque
        Canon canonAzul = new Canon("C:\\Users\\sergi\\IdeaProjects\\TanqueJuego\\TankImage\\CanonAzul.png", true,45);
        canonAzul.setBounds(T1.getX() - 4, T1.getY() - 47, 92, 86);
        fondo.add(canonAzul);

        Canon canonRojo = new Canon("C:\\Users\\sergi\\IdeaProjects\\TanqueJuego\\TankImage\\CanonRojo.png", false,-45);
        canonRojo.setBounds(T2.getX() + 78, T2.getY() - 47, 92, 86);
        fondo.add(canonRojo);

        //Creacion de los slider de los grados para poder enviar la informacion a al cañon y este cambie dinamicamente
        C.getSlider().addChangeListener(e -> {
            canonAzul.setAngulo(C.getSlider().getValue(),0);
            //se dibuja la imagen en la nueva ubicacion
            canonAzul.repaint();
        });

        D.getSlider().addChangeListener(e -> {
            canonRojo.setAngulo(D.getSlider().getValue(),180);
            canonRojo.repaint();
        });

        //Clase de swing, se ejecuta el programa en segundo plano (como una corrutina) cada x tiempo, siendo el delay en mili segundos
        //se podria hacer con un bucle for con sleep y la ejecucion del programa, aun que esta es una manera mas optima
        Timer Lanzamiento = new Timer(10, e -> {

            canonAzul.setLocation(T1.getX() - 4, T1.getY() - 42);

            canonRojo.setLocation(T2.getX() + 78, T2.getY() - 42);

        });
        Lanzamiento.start();

        //CREACION DE ARRAY LIST PARA PODER CONTENER
        ///////////////////////////////////////////

        //Se crea un array para poder hacer de manera mas rapidas ejecuciones sobre todos los botones de la escena
        ArrayList<JButton> botones = new ArrayList<>();
        botones.add(btnArribaA);
        botones.add(btnAbajoA);
        botones.add(btnArribaB);
        botones.add(btnAbajoB);
        botones.add(btnDisparo);


        /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        //GENERACION DEL PROYECTIL EN ESCENA
        ////////////////////////////////////

        //evento de disparo
        btnDisparo.addActionListener(e -> {

            //se crea un objeto de la clase proyectil
            Proyectil p;

            //for each para poder poner desabilitar todos los botones
            for (JButton b : botones)
            {
                b.setEnabled(false);
            }

            //se hace un proyectil nuevo en funcion del turno, para diferenciar con cada jugador
            if (gm.getTurno() == 1) {
                p = new Proyectil(T1.getX() - 30, T1.getY() + 20, Fuerza.getSlider().getValue() * 10, C.getSlider().getValue(), false, "C:/Users/sergi/IdeaProjects/TanqueJuego/TankImage/Proyectil.png");

            } else {
                p = new Proyectil(T2.getX() + 160, T2.getY() + 20, Fuerza.getSlider().getValue() * 10, D.getSlider().getValue(), true, "C:/Users/sergi/IdeaProjects/TanqueJuego/TankImage/Proyectil.png");
            }
            //se añade a la escena el proyectil
            fondo.add(p);

            //Clase predefinida para hacer un trazado con un dibujo, mantiene una relacion con el tiempo
            //cuando hay una accion con el boton de disparar, se añade al fondo el proyectil, despues se inicia el trazado donde se hace una llamada a actualizarMov, donde calcula la trayectoria del proyectil
            Timer timer = new Timer(45, ev -> {
                p.actualizarMov(0.45);

                //Se elimina el proyectil si sale de los limites establecidos
                if (p.getY() > 750 || p.getX() < 0 || p.getX() > 1920)
                {
                    fondo.remove(p);
                    fondo.repaint();
                    gm.cambiarTurno();
                    gm.actualizarTexto();
                    for (JButton b : botones)
                    {
                        b.setEnabled(true);
                    }
                    //se termina el reloj
                    ((Timer) ev.getSource()).stop();
                }

                //Comprobacion si impacta con cualquiera de los dos tanques
                if (p.getBounds().intersects(T2.getBounds()) && gm.getTurno() == 1)
                {
                    fondo.remove(p);
                    fondo.remove(T2);
                    fondo.remove(canonRojo);
                    fondo.repaint();
                    gm.actualizarTextoGanar(true);
                    //se termina el reloj
                    ((Timer) ev.getSource()).stop();

                }

                if (p.getBounds().intersects(T1.getBounds()) && gm.getTurno() == 2)
                {
                    fondo.remove(p);
                    fondo.remove(T1);
                    fondo.remove(canonAzul);
                    fondo.repaint();
                    gm.actualizarTextoGanar(false);
                    //se termina el reloj
                    ((Timer) ev.getSource()).stop();
                }

            });
            //se inicializa el reloj dibuja la trayectoria del proyectil
            timer.start();

        });

        /////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

        //FIN DE CODIGO
        ///////////////
    }
}