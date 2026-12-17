package refugis;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.UUID;

import refugis.objectes.RefugiClimatic;
import refugis.objectes.RefugiClimaticDistancia;
import refugis.objectes.Reserva;
import refugis.objectes.ServeiPrivat;
import refugis.objectes.ServeiPublic;

public class ControladorRefugis {
    
    private VistaRefugis vista;
    private ModelRefugis model;
    
    public ControladorRefugis(VistaRefugis vista, ModelRefugis model) {
        this.vista = vista;
        this.model = model;


        //******* cridem el metode de la interfaz. li passem un nou listener instanciat.
        //** estem cridant vista.addOyenteNetejar(oient) */
        vista.addOyenteNetejar(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {  //**si s'apreta botó (e) es fa metode netejar, implementat per ActionListener */
                vista.netejarFormulari();
            }
        });


        vista.addOyenteAlta(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {  //**si s'apreta botó (e) es fa metode altaRefugi, implementat per ActionListener */
                altaRefugi();
            }
        });


        vista.addOyenteCerca(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {    //**si s'apreta botó (e) es fa metode cercarRefugis, implementat per ActionListener */
                cercarRefugis();
            }
            
        });

        vista.addOyenteReservar(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {    //**si s'apreta botó (e) es fa metode reservarRefugi, implementat per ActionListener */
                reservarRefugi();
            }
        });

        vista.addOyenteEntrada(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {    //**si s'apreta botó (e) es fa metode reservarRefugi, implementat per ActionListener */
                novaEntradaPersona();
            }
        });

    }



    public void altaRefugi(){

        String nom = vista.getNom();
        String municipi = vista.getMunicipi();
        String codiMunicipi = vista.getCodiMunicipi();
        double latitud = vista.getLatitud();
        double longitud = vista.getLongitud();
        String aigua = vista.getAigua();
        String adreca = vista.getAdreca();
        String tipologia = vista.getTipologia();
        boolean privat = vista.esServeiPrivat();
        String indicador_refugi = codiMunicipi + "|" + nom + "_" + UUID.randomUUID(); //*assignmem un unic ID */
        RefugiClimatic refugi;
        
        //*** aqui creem el nou refugi si es public o si es privat */
        if(privat){
            double preuPerDia = vista.getPreuPerDia();
            refugi = new ServeiPrivat(nom, indicador_refugi, municipi, codiMunicipi, latitud, longitud, aigua, adreca, tipologia, preuPerDia);
            if(preuPerDia<0){System.out.println("El preu no pot ser negatiu");return;}
        }

        else{
            refugi = new ServeiPublic(nom, indicador_refugi, municipi, codiMunicipi, latitud, longitud, aigua, adreca, tipologia, "Manual");
        }


        boolean afegit = model.altaRefugiClimatic(refugi);  

        //** avisem si s'ha fet o no i netejem */
        if(afegit){
            System.out.println("Refugi donat d'alta correctament");
            vista.netejarFormulari();
        }
        else{
            System.out.println("El refugi ja existeix");
        }


    }


    public void cercarRefugis(){

        double latitud = vista.getLatitudCerca();
        double longitud = vista.getLongitudCerca();
        int quantitat = vista.getQuantitatCerca();
        if(quantitat<=0){System.out.println("La quantitat ha de ser superior a zero!");return;}
        ArrayList<RefugiClimaticDistancia> resultats; //utilitzem arraylist per llista temporal i ordenar amb .sort

        //*metode del gestor per trobar els resultats del map, tambe ordena, i limita quantitat
        resultats = model.buscarMesPropers(latitud, longitud, quantitat);

        //*metode per posar en un JList els resultats 
        vista.mostrarResultats(resultats);
    }



    public void reservarRefugi(){
        
        //*** recuperem de la vista tots els parámetres necessaris per crear una reserva! */
        String dni = vista.getDNI();
        if(dni.isEmpty()){System.out.println("Introdueix dni!");}

        LocalDate data = vista.getDataReserva();

        RefugiClimatic refugi = vista.getRefugiSeleccionat();
        if(refugi==null){System.out.println("Selecciona refugi!");}

        double preu = refugi.getPreuPerDia();

        Reserva reserva = new Reserva(dni, data, refugi, preu, false);

        //*** ara que ja tenim l'objecte Reserva fet l'enviem al gestor */
        model.ferReserva(reserva);

    }



    public void novaEntradaPersona(){

        //*** recuperem de la vista tots els parámetres necessaris! */

        String dniEntrada = vista.getDniEntrada();
        String idRefugiEntrada = vista.getIdRefugiEntrada();

        Reserva r = model.buscarNovaEntrada(dniEntrada, idRefugiEntrada);



        if(r.getDNI().equals(dniEntrada) && r.getRefugi().getNom().equals(idRefugiEntrada) && !r.isHaEntrat()){

            System.out.println("La persona pot passar!");
            System.out.println("DNI: " + r.getDNI() + " - Dia de reserva: " + r.getData() + " - Pel refugi: " + r.getRefugi() + " - Ha de pagar: " + r.getPreu());

            r.setHaEntrat(true);
        }

        else if(r.getDNI().equals(dniEntrada) && r.getRefugi().getNom().equals(idRefugiEntrada) && r.isHaEntrat()){
            System.out.println("Error, aquesta persona ja ha entrat!");
        }

        else{
            System.out.println("La persona no té reserva!");
        }

    }


    

}
