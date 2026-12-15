package refugis;

import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class FinestraRefugisClimatics extends JFrame implements VistaRefugis{



    private JTextField campNom;
    private JButton botoAlta;
    private JPanel pantalles;
    private CardLayout cardLayout;



    public FinestraRefugisClimatics(){

        setTitle("Refugis Climàtics");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        //******pantalla de donar d'alta un refugi***********/

        JPanel panelAlta = new JPanel();

        campNom = new JTextField(20);
        botoAlta = new JButton("Alta");

        panelAlta.add(new JLabel("Nom:"));
        panelAlta.add(campNom);
        panelAlta.add(botoAlta);

        //*********pantalla per buscar refugis*********/

        JPanel panelCerca = new JPanel();

        panelCerca.add(new JLabel("Cerca de refugis"));


        //********organització de les pantalles********/

        cardLayout = new CardLayout();
        pantalles = new JPanel(cardLayout);

        pantalles.add(panelAlta, "Alta");
        pantalles.add(panelCerca, "Cerca");

        add(pantalles);


        //***********Menu superiorr************/

        JMenuBar barra = new JMenuBar();
        JMenu menu = new JMenu("Refugis");
        JMenuItem opcioAlta = new JMenuItem("Alta");
        JMenuItem opcioCerca = new JMenuItem("Cerca");



    //detecta quan el usuari li dona a la opció de "Alta" del menu i mostra la pantalla de "Alta" dels refugis
        opcioAlta.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { //metode quan usuari fa click (e = click usuari)
                cardLayout.show(pantalles, "Alta");
            }
        });

        opcioCerca.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(pantalles, "Cerca");
            }
        });

        menu.add(opcioAlta);
        menu.add(opcioCerca);
        barra.add(menu);

        setJMenuBar(barra);
    }
    







    @Override
    public String getNom() {
        return campNom.getText();
    }

    @Override
    public void addOyenteAlta(ActionListener listener) {
        botoAlta.addActionListener(listener);
    }
    
    
}
