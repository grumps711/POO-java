package refugis;

import java.io.IOException;

import javax.swing.SwingUtilities;

public class App {

    public static void main(String[] args) throws IOException {

        GestorRefugis model = new GestorRefugis();
        
        model.llegir();
        
        SwingUtilities.invokeLater(new Runnable(){   //*amb aquesta linia li diem al Swing que executi el codi de a continuació

            @Override
            public void run() {
                

                VistaRefugis vista = new FinestraRefugisClimatics();   //* Creació de la vista (polimorfisme)

                new ControladorRefugis(vista, model);

                vista.setVisible(true); //metode de JFrame 

            }
        });
    }
}
