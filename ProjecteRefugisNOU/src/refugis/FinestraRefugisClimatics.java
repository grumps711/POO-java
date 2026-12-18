package refugis;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.ArrayList;

import javax.swing.AbstractButton;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import refugis.objectes.RefugiClimatic;
import refugis.objectes.RefugiClimaticDistancia;

public class FinestraRefugisClimatics extends JFrame implements VistaRefugis{

    private JTextField campNom;
    private JTextField campMunicipi;
    private JTextField campCodiMunicipi;
    private JTextField campLat;
    private JTextField campLon;
    private JTextField campAigua;
    private JTextField campAdr;
    private JTextField campTipo;
    private JTextField campLatCerca;
    private JTextField campLonCerca;
    private JTextField campQuantitat;
    private JTextField campDNICerca;
    private JTextField campDataReservaCerca;
    private JTextField campDniEntrada;
    private JTextField campNomRefugiEntrant;
    private JCheckBox checkPrivat;
    private JTextField campPreu;
    private JLabel estatEntrada;
    private JButton botoCercar;
    private JButton botoAlta;
    private JButton botoNetejar;
    private JButton botoReservar;
    private JButton botoEntrada;
    private JPanel pantalles;
    private CardLayout cardLayout;
    private JList<RefugiClimaticDistancia> llistaResultats; //*fem servir llista (refugi - distancia) per mostrar resultats i poder triar */



    public FinestraRefugisClimatics(){

        setTitle("Refugis Climàtics");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        //******pantalla de donar d'alta un refugi***********simplificat amb un metode/
        JPanel panelAlta = crearPanelAlta();


        //*********pantalla per buscar refugis*********/
        JPanel panelCerca = crearPanelCerca();


        //*********pantalla per anotar una entrada*********/
        JPanel panelEntrada = crearPanelEntrada();


        //********organització de les pantalles********/
        cardLayout = new CardLayout();
        pantalles = new JPanel(cardLayout); //pantalles es el contenidor dels 2 panells principals

        pantalles.add(panelAlta, "Alta");
        pantalles.add(panelCerca, "Cerca"); 
        pantalles.add(panelEntrada, "Entrada");

        add(pantalles);


        //***********Menu superiorr************/
        JMenuBar barra = new JMenuBar();
        JMenu refugiMenu = new JMenu("Refugis");
        JMenu entradaMenu = new JMenu("Registre");
        JMenu sortidaMenu = new JMenu("Menu");
        JMenuItem novaEntrada = new JMenuItem("Nova entrada");
        JMenuItem opcioAlta = new JMenuItem("Alta");
        JMenuItem opcioCerca = new JMenuItem("Cerca");
        JMenuItem opcioSortir = new JMenuItem("Sortir");


        //metodes necessaris per mostrar  les pantalles de alta i de cerca!
      //detecta quan el usuari li dona a la opció de "Alta" del menu i mostra la pantalla de "Alta" dels refugis
        opcioAlta.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) { //metode quan usuari fa click (e = click usuari)
                cardLayout.show(pantalles, "Alta");
            }
        });

        opcioCerca.addActionListener(new ActionListener() {
            @Override
              public void actionPerformed(ActionEvent e) {
                cardLayout.show(pantalles, "Cerca"); //mostres el contenidor pantalles i dius el nom del panel "Cerca" que vols veure
            }
        });

        novaEntrada.addActionListener(new ActionListener() {
            @Override
              public void actionPerformed(ActionEvent e) {
                cardLayout.show(pantalles, "Entrada"); //mostres el contenidor pantalles i dius el nom del panel "Cerca" que vols veure
            }
        });

        opcioSortir.addActionListener(new ActionListener() {
            @Override
              public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        refugiMenu.add(opcioAlta);
        refugiMenu.add(opcioCerca);
        barra.add(refugiMenu);
        entradaMenu.add(novaEntrada);
        barra.add(entradaMenu);
        sortidaMenu.add(opcioSortir);
        barra.add(sortidaMenu);

        setJMenuBar(barra); //*per posar les opcions al menu superior */

    }
    


//******pantalla de donar d'alta un refugi***********/
    private JPanel crearPanelAlta(){

        JPanel panelAlta = new JPanel(new GridLayout(0,1)); //per defecte seria FlowLayout, per aixó especifiquem aqui GridLayout
        JPanel filaNom = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel filaPreu = new JPanel(new FlowLayout(FlowLayout.LEFT)); 
        JPanel filaMunicipi = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel filaCodiMunicipi = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel filaLat = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel filaLon = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel filaAigua = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel filaAdr = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel filaTipo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel filaBotons = new JPanel(new FlowLayout());
        JLabel labelNom = new JLabel("Nom:");
        JLabel labelPreu = new JLabel("Preu per persona i dia (€):");
        JLabel labelMunicipi = new JLabel("Municipi:");
        JLabel labelCodiMunicipi = new JLabel("Codi del municipi:");
        JLabel labelLat = new JLabel("Latitud:");
        JLabel labelLon = new JLabel("Longitud:");
        JLabel labelAigua = new JLabel("Aigua potable:");
        JLabel labelTipo = new JLabel("Tipologia:");
        JLabel labelAdr = new JLabel("Adreça:");
        campNom = new JTextField(20);
        campPreu = new JTextField(20);
        campMunicipi = new JTextField(20);
        campCodiMunicipi = new JTextField(20);
        campLat = new JTextField(20);
        campLon = new JTextField(20);
        campAigua = new JTextField(20);
        campTipo = new JTextField(20);
        campAdr = new JTextField(20);
        botoAlta = new JButton("Alta");
        botoNetejar = new JButton("Netejar");
        checkPrivat = new JCheckBox("Servei Privat");
        

        //******aquesta es la fila a on posem el nom****/
        filaNom.add(labelNom);
        filaNom.add(campNom);
        
        //*******aquesta es la fila on posem servei privat i el preu ********/
        filaPreu.add(checkPrivat);
        filaPreu.add(labelPreu);
        filaPreu.add(campPreu);
       
        //*******aquesta es la fila on posem el municipi ********/
        filaMunicipi.add(labelMunicipi);
        filaMunicipi.add(campMunicipi);
        filaCodiMunicipi.add(labelCodiMunicipi);
        filaCodiMunicipi.add(campCodiMunicipi);

        //*******aquestes son les files on posem les coordenades ********/
        filaLat.add(labelLat);
        filaLat.add(campLat);
        filaLon.add(labelLon);
        filaLon.add(campLon);

        //*******aquestes son les files on posem potabilitat, adreça i tipologia ********/
        filaAigua.add(labelAigua);
        filaAigua.add(campAigua);
        filaAdr.add(labelAdr);
        filaAdr.add(campAdr);
        filaTipo.add(labelTipo);
        filaTipo.add(campTipo);

        //****la fila dels botons****/
        filaBotons.add(botoAlta);
        filaBotons.add(botoNetejar);

        //******afegim doncs totes les files al panell ****/
        panelAlta.add(filaNom);
        panelAlta.add(filaPreu);
        panelAlta.add(filaMunicipi);
        panelAlta.add(filaCodiMunicipi);
        panelAlta.add(filaLat);
        panelAlta.add(filaLon);
        panelAlta.add(filaAigua);
        panelAlta.add(filaAdr);
        panelAlta.add(filaTipo);
        panelAlta.add(filaBotons);


        return panelAlta;
    }


    public JPanel crearPanelCerca(){

        JPanel panelCerca = new JPanel(new BorderLayout());
        JPanel filaCerca = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel filaReserva = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel labelLat = new JLabel("Latitud");
        JLabel labelLon = new JLabel("Longitud");
        JLabel labelQuantitat = new JLabel("Quantitat");
        JLabel labelDNI = new JLabel("DNI: ");
        JLabel labelData = new JLabel("Data en format AAAA-MM-DD: ");
        campLatCerca = new JTextField(10);
        campLonCerca = new JTextField(10);
        campQuantitat = new JTextField(10);
        campDNICerca = new JTextField(10);
        campDataReservaCerca = new JTextField(LocalDate.now().toString(),10);
        botoCercar = new JButton("Buscar");
        botoReservar = new JButton("Reservar");
        llistaResultats = new JList<>(); //creació de la llista
        JScrollPane scroll = new JScrollPane(llistaResultats); //creació finestra blanca per posar la JList

        //metode necessari!
        //aquest metode estableix com seleccionar els elements de la llista. single es per nomes un. 
        llistaResultats.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        filaCerca.add(labelLat);
        filaCerca.add(campLatCerca);
        filaCerca.add(labelLon);
        filaCerca.add(campLonCerca);
        filaCerca.add(labelQuantitat);
        filaCerca.add(campQuantitat);
        filaCerca.add(botoCercar);

        filaReserva.add(labelDNI);
        filaReserva.add(campDNICerca);
        filaReserva.add(labelData);
        filaReserva.add(campDataReservaCerca);
        filaReserva.add(botoReservar);
        
        panelCerca.add(filaCerca,BorderLayout.NORTH);
        panelCerca.add(scroll, BorderLayout.CENTER); //aqui poso la finestra on anira la JList
        panelCerca.add(filaReserva, BorderLayout.SOUTH);


        return panelCerca;
    }

    public JPanel crearPanelEntrada(){

        JPanel panelEntrada = new JPanel(new BorderLayout());
        JPanel filaDniEntrada = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel filaNomRefugi = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JPanel filaBotons = new JPanel(new FlowLayout());
        JLabel labelDniEntrada = new JLabel("DNI del nou entrant:");
        JLabel labelNomRefugi = new JLabel("Nom del refugi que estem:");
        estatEntrada = new JLabel("");
        campDniEntrada = new JTextField(20);
        campNomRefugiEntrant = new JTextField(20);
        botoEntrada = new JButton("Entrada");

        estatEntrada.setOpaque(true); //permet el color de fons a assignar!

        filaDniEntrada.add(labelDniEntrada);
        filaDniEntrada.add(campDniEntrada);
        filaNomRefugi.add(labelNomRefugi);
        filaNomRefugi.add(campNomRefugiEntrant);
        filaBotons.add(botoEntrada);
        filaBotons.add(estatEntrada);

        panelEntrada.add(filaDniEntrada, BorderLayout.NORTH);
        panelEntrada.add(filaNomRefugi, BorderLayout.CENTER);
        panelEntrada.add(filaBotons, BorderLayout.SOUTH);


        return panelEntrada;

    }


    @Override
    public String getNom() {
        return campNom.getText();
    }

    @Override
    public String getMunicipi() {
        return campMunicipi.getText();
    }

    @Override
    public String getCodiMunicipi() {
       return campCodiMunicipi.getText();
    }

    @Override
    public String getAigua() {
        return campAigua.getText();
    }

    @Override
    public String getAdreca() {
        return campAdr.getText();
    }

    @Override
    public String getTipologia() {
        return campTipo.getText();
    }

    @Override
    public boolean esServeiPrivat() {
        return checkPrivat.isSelected();
    }

    @Override
    public String getDNI() {
        return campDNICerca.getText();
    }


    @Override
    public String getDniEntrada() {
        return campDniEntrada.getText();
    }

    @Override
    public String getIdRefugiEntrada() {
        return campNomRefugiEntrant.getText();
    }



    //******* aqui s'ha hagut de fer una conversió perque el getText() sempre retorna un String / amb Parse

    @Override
    public double getLatitud() {
       return Double.parseDouble(campLat.getText());
    }

    @Override
    public double getLongitud() {
        return Double.parseDouble(campLon.getText());
    }

    @Override
    public double getLatitudCerca() {
        return Double.parseDouble(campLatCerca.getText());
    }

    @Override
    public double getLongitudCerca() {
        return Double.parseDouble(campLonCerca.getText());
    }

    @Override
    public int getQuantitatCerca() {
        return Integer.parseInt(campQuantitat.getText());
    }

    @Override
    public double getPreuPerDia() {
        return Double.parseDouble(campPreu.getText());
    }

    @Override
    public LocalDate getDataReserva() {
       return LocalDate.parse(campDataReservaCerca.getText());
    }


  //******aquests metodes permeten que el controlador pugui escoltar els botons, NOMÉS escolten, la acció es fa en el controlador**/
    @Override
    public void addOyenteAlta(ActionListener listener) {
        botoAlta.addActionListener(listener);
    }

    @Override
    public void addOyenteNetejar(ActionListener listener) {
        botoNetejar.addActionListener(listener);
    }

    @Override
    public void addOyenteCerca(ActionListener listener) {
        botoCercar.addActionListener(listener);
    }
    
    @Override
    public void addOyenteReservar(ActionListener listener) {
       botoReservar.addActionListener(listener);
    }

    @Override
    public void addOyenteEntrada(ActionListener listener) {
        botoEntrada.addActionListener(listener);
    }


    @Override
    public void netejarFormulari() {
        campNom.setText("");
        campAdr.setText("");
        campAigua.setText("");
        campCodiMunicipi.setText("");
        campMunicipi.setText("");
        campPreu.setText("");
        campLat.setText("");
        campLon.setText("");
        campTipo.setText("");
        checkPrivat.setSelected(false);
    }



    @Override
    public void mostrarResultats(ArrayList<RefugiClimaticDistancia> resultats) {
       
        RefugiClimaticDistancia[] refugis = new RefugiClimaticDistancia[resultats.size()]; //creem un nou array per ficarhi els refugis-distancia

        //el metode .setListData de la JList no accepta ArrayLists! pero si Arrays - Arraylist em va bé per ordenar

        for (int i = 0; i < resultats.size(); i++) {

            refugis[i] = resultats.get(i);  //copiar cada objecte de resultats dins de refugis

        }

        llistaResultats.setListData(refugis); //copiar lo del array refugis a la JList per mostrarla

    }





    @Override
    public RefugiClimatic getRefugiSeleccionat() {
        
        RefugiClimaticDistancia seleccionat = llistaResultats.getSelectedValue();  //**dins el JList el que estigui seleccionat el guarda a seleccionat */

        if(seleccionat == null){ return null;}


        return seleccionat.getRefugi(); // retornem el refugi seleccionat!
    }



    //* mostrem el text dins del label i posem el color! */
    @Override
    public void mostrarEntradaCorrecta() {
        estatEntrada.setText("La persona pot passar!");
        estatEntrada.setBackground(Color.GREEN);
    }

    @Override
    public void mostrarEntradaRepetida() {
        estatEntrada.setText("Aquesta persona ja ha entrat!");
        estatEntrada.setBackground(Color.YELLOW);
    }

    @Override
    public void mostrarEntradaDenegada(String string) {
        estatEntrada.setText(string);
        estatEntrada.setBackground(Color.RED);
    }

    
  

}
