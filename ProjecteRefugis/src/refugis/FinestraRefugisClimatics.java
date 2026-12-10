package refugis;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;


//----------Vista: Es lo que el usuario ve y utiliza para pedir algo. (ventanas, botones, campos de texto.)

public class FinestraRefugisClimatics extends JFrame implements VistaRefugis {

    // ---------Botones de la ventana
    private JButton botonC;
    private JButton botonOk;

    // --------Campos donde el usuario introducira los datos
    private JTextField campoNom;
    private JTextField campoTipologia;
    private JTextField campoMunicipi;
    private JTextField campoAdreca;
    private JTextField campoAigua;

    private JPanel panelAlta;

    // Camps de la cerca
    private JTextField campoLatitud;
    private JTextField campoLongitud;
    private JTextField campoCodiMunicipi;
    private JTextField campoQuantitat;

    // Botons de la cerca
    private JButton botonCercar;
    private JButton botonNetejar;

    // Taula de resultats
    private JTable taulaResultats;

    // Panells de les diferents pantalles
    private JPanel panelPantalles;
    private CardLayout cardLayout;

    public FinestraRefugisClimatics() {
        super("App Refugis Climatics");
        this.init();
    }


    private void init() {

        setSize(850, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel(new BorderLayout());

        panelPrincipal.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        // Creem el formulari d'alta
        panelAlta = new JPanel(new BorderLayout());

        panelAlta.add(crearPanelInfo(), BorderLayout.NORTH);
        panelAlta.add(crearPanelBotones(), BorderLayout.SOUTH);

        // Creem les pantalles de l'aplicacio
        cardLayout = new CardLayout();
        panelPantalles = new JPanel(cardLayout);

        panelPantalles.add(crearPanelCerca(), "Cerca");
        panelPantalles.add(panelAlta, "Alta");

        panelPrincipal.add(panelPantalles, BorderLayout.CENTER);

        setContentPane(panelPrincipal);
        setJMenuBar(crearMenuBar());
    }


    private JPanel crearPanelInfo() {

        // ---------Panel que organiza les 5 files verticalment
        JPanel panelInfo = new JPanel(new GridLayout(5, 1, 0, 10));

        campoNom = new JTextField(20);
        campoTipologia = new JTextField(20);
        campoMunicipi = new JTextField(20);
        campoAdreca = new JTextField(20);
        campoAigua = new JTextField(20);

        // ---------Cada fila conte un JLabel i un JTextField
        panelInfo.add(crearFila("Nom del refugi:", campoNom));
        panelInfo.add(crearFila("Tipus del refugi:", campoTipologia));
        panelInfo.add(crearFila("Municipi:", campoMunicipi));
        panelInfo.add(crearFila("Adreça:", campoAdreca));
        panelInfo.add(crearFila("Aigua potable:", campoAigua));

        return panelInfo;
    }


    private JPanel crearPanelCerca() {

        JPanel panelCerca = new JPanel(new BorderLayout(10, 10));

        // Camps per introduir les dades
        JPanel panelCamps = new JPanel(new GridLayout(4, 2, 10, 10));

        campoLatitud = new JTextField();
        campoLongitud = new JTextField();
        campoCodiMunicipi = new JTextField();
        campoQuantitat = new JTextField("10");

        panelCamps.add(new JLabel("Latitud:"));
        panelCamps.add(campoLatitud);

        panelCamps.add(new JLabel("Longitud:"));
        panelCamps.add(campoLongitud);

        panelCamps.add(new JLabel("Codi municipi (opcional):"));
        panelCamps.add(campoCodiMunicipi);

        panelCamps.add(new JLabel("Nombre de refugis:"));
        panelCamps.add(campoQuantitat);

        // Botons de la cerca
        JPanel panelBotons = new JPanel(new FlowLayout());

        botonCercar = new JButton("Cercar");
        botonNetejar = new JButton("Netejar");

        panelBotons.add(botonCercar);
        panelBotons.add(botonNetejar);

        // Part superior de la finestra
        JPanel panelSuperior = new JPanel(new BorderLayout());

        panelSuperior.add(panelCamps, BorderLayout.CENTER);
        panelSuperior.add(panelBotons, BorderLayout.SOUTH);

        panelCerca.add(panelSuperior, BorderLayout.NORTH);

        // Taula on apareixeran els resultats
        String[] columnes = {"Nom", "Municipi", "Tipologia", "Distància (km)"};

        taulaResultats = new JTable(new Object[0][4], columnes);

        panelCerca.add(new JScrollPane(taulaResultats), BorderLayout.CENTER);

        return panelCerca;
    }


    // ---------Crea una fila amb FlowLayout: etiqueta seguida del camp de text
    private JPanel crearFila(String text, JTextField camp) {

        JPanel fila = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));

        fila.add(new JLabel(text));
        fila.add(camp);

        return fila;
    }


    private JPanel crearPanelBotones() {

        // ----------Distribuimos los botones a izquierda y derecha
        JPanel panelBotones = new JPanel(new BorderLayout());

        botonOk = new JButton("OK");
        botonC = new JButton("Clear");

        panelBotones.add(botonOk, BorderLayout.WEST);
        panelBotones.add(botonC, BorderLayout.EAST);

        return panelBotones;
    }

    
    private JMenuBar crearMenuBar() {

        JMenuBar menuBar = new JMenuBar();

        JMenu menuRefugis = new JMenu("Refugis");

        JMenuItem itemAlta = new JMenuItem("Alta");
        JMenuItem itemCerca = new JMenuItem("Cerca");

        // Mostrem el formulari d'alta
        itemAlta.addActionListener(e -> {
            cardLayout.show(panelPantalles, "Alta");
        });

        // Mostrem el formulari de cerca
        itemCerca.addActionListener(e -> {
            cardLayout.show(panelPantalles, "Cerca");
        });

        menuRefugis.add(itemAlta);
        menuRefugis.add(itemCerca);

        menuBar.add(menuRefugis);

        return menuBar;
    }


    @Override
    public void addOyenteResetear(ActionListener listener) {
        botonC.addActionListener(listener);
    }

    @Override
    public String getNom() {
        return campoNom.getText();
    }

    @Override
    public String getMunicipi() {
        return campoMunicipi.getText();
    }

    @Override
    public String getTipologia() {
        return campoTipologia.getText();
    }

    @Override
    public String getAdreca() {
        return campoAdreca.getText();
    }

    @Override
    public String getAiguaPotable() {
        return campoAigua.getText();
    }

    @Override
    public void resetearFormulario() {
        campoNom.setText("");
        campoTipologia.setText("");
        campoMunicipi.setText("");
        campoAdreca.setText("");
        campoAigua.setText("");
    }

    @Override
    public void addOyenteAlta(ActionListener listener) {
        botonOk.addActionListener(listener);
    }

    @Override
    public String getLatitudCerca() {
        return campoLatitud.getText();
    }

    @Override
    public String getLongitudCerca() {
        return campoLongitud.getText();
    }

    @Override
    public String getCodiMunicipiCerca() {
        return campoCodiMunicipi.getText();
    }

    @Override
    public String getQuantitatCerca() {
        return campoQuantitat.getText();
    }

    @Override
    public void addOyenteCerca(ActionListener listener) {
        botonCercar.addActionListener(listener);
    }

}
