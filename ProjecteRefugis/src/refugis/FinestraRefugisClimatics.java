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
import javax.swing.JCheckBox;


public class FinestraRefugisClimatics extends JFrame implements VistaRefugis {

    private JButton botonC;
    private JButton botonOk;
    private JTextField campoNom;
    private JTextField campoTipologia;
    private JTextField campoMunicipi;
    private JTextField campoAdreca;
    private JTextField campoAigua;
    private JPanel panelAlta;
    private JTextField campoLatitud;
    private JTextField campoLongitud;
    private JTextField campoCodiMunicipi;
    private JTextField campoQuantitat;
    private JButton botonCercar;
    private JButton botonNetejar;
    private JTable taulaResultats;
    private JPanel panelPantalles;
    private CardLayout cardLayout;
    private JTextField campoCodiAlta;
    private JTextField campoLatitudAlta;
    private JTextField campoLongitudAlta;
    private JCheckBox checkPrivat;
    private JTextField campoFontDades;
    private JTextField campoPreu;
    private JTextField campoDataInici;
    private JTextField campoDataFi;

    public FinestraRefugisClimatics() {
        super("App Refugis Climatics");
        this.init();
    }


    private void init() {

        setSize(850, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel(new BorderLayout());

        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        panelAlta = new JPanel(new BorderLayout());

        panelAlta.add(crearPanelInfo(), BorderLayout.NORTH);
        panelAlta.add(crearPanelBotones(), BorderLayout.SOUTH);

        cardLayout = new CardLayout();
        panelPantalles = new JPanel(cardLayout);

        panelPantalles.add(crearPanelCerca(), "Cerca");
        panelPantalles.add(panelAlta, "Alta");
        panelPrincipal.add(panelPantalles, BorderLayout.CENTER);

        setContentPane(panelPrincipal);
        setJMenuBar(crearMenuBar());
    }


    private JPanel crearPanelInfo() {

        JPanel panelInfo = new JPanel(new GridLayout(0, 1, 0, 10));

        campoNom = new JTextField(20);
        campoTipologia = new JTextField(20);
        campoMunicipi = new JTextField(20);
        campoAdreca = new JTextField(20);
        campoAigua = new JTextField(20);

        panelInfo.add(crearFila("Nom del refugi:", campoNom));
        panelInfo.add(crearFila("Tipus del refugi:", campoTipologia));
        panelInfo.add(crearFila("Municipi:", campoMunicipi));
        panelInfo.add(crearFila("Adreça:", campoAdreca));
        panelInfo.add(crearFila("Aigua potable:", campoAigua));

        campoCodiAlta = new JTextField(20);
        campoLatitudAlta = new JTextField(20);
        campoLongitudAlta = new JTextField(20);

        panelInfo.add(crearFila("Codi municipi:", campoCodiAlta));
        panelInfo.add(crearFila("Latitud:", campoLatitudAlta));
        panelInfo.add(crearFila("Longitud:", campoLongitudAlta));

        checkPrivat = new JCheckBox("Servei privat");
        campoFontDades = new JTextField(20);
        campoPreu = new JTextField(20);
        campoDataInici = new JTextField(20);
        campoDataFi = new JTextField(20);

        panelInfo.add(checkPrivat);
        panelInfo.add(crearFila("Font de dades (Public):", campoFontDades));
        panelInfo.add(crearFila("Preu per dia (Privat):", campoPreu));
        panelInfo.add(crearFila("Data inici AAAA-MM-DD (Privat):", campoDataInici));
        panelInfo.add(crearFila("Data fi AAAA-MM-DD (Privat):", campoDataFi));

        return panelInfo;
    }


    private JPanel crearPanelCerca() {

        JPanel panelCerca = new JPanel(new BorderLayout(10, 10));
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


        JPanel panelBotons = new JPanel(new FlowLayout());

        botonCercar = new JButton("Cercar");
        botonNetejar = new JButton("Netejar");

        panelBotons.add(botonCercar);
        panelBotons.add(botonNetejar);

        JPanel panelSuperior = new JPanel(new BorderLayout());

        panelSuperior.add(panelCamps, BorderLayout.CENTER);
        panelSuperior.add(panelBotons, BorderLayout.SOUTH);
        panelCerca.add(panelSuperior, BorderLayout.NORTH);

        String[] columnes = {"Nom", "Municipi", "Tipologia", "Distància (km)"};

        taulaResultats = new JTable(new Object[0][4], columnes);
        panelCerca.add(new JScrollPane(taulaResultats), BorderLayout.CENTER);

        return panelCerca;
    }

    private JPanel crearFila(String text, JTextField camp) {

        JPanel fila = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));

        fila.add(new JLabel(text));
        fila.add(camp);

        return fila;
    }


    private JPanel crearPanelBotones() {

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

        itemAlta.addActionListener(e -> {
            cardLayout.show(panelPantalles, "Alta");
        });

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
        campoCodiAlta.setText("");
        campoLatitudAlta.setText("");
        campoLongitudAlta.setText("");
        checkPrivat.setSelected(false);
        campoFontDades.setText("");
        campoPreu.setText("");
        campoDataInici.setText("");
        campoDataFi.setText("");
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

    @Override
    public String getCodiMunicipiAlta() {
        return campoCodiAlta.getText();
    }

    @Override
    public String getLatitudAlta() {
        return campoLatitudAlta.getText();
    }

    @Override
    public String getLongitudAlta() {
        return campoLongitudAlta.getText();
    }

    @Override
    public boolean esServeiPrivat() {
        return checkPrivat.isSelected();
    }

    @Override
    public String getFontDades() {
        return campoFontDades.getText();
    }

    @Override
    public String getPreuPerDia() {
        return campoPreu.getText();
    }

    @Override
    public String getDataInici() {
        return campoDataInici.getText();
    }

    @Override
    public String getDataFi() {
        return campoDataFi.getText();
    }

}
